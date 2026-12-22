// Package b4n1audit is the Go wrapper of the b4n1-audit engine.
//
// The published package carries no binary (§10m, 2026-12-14): the engine
// travels as an asset of the GitHub release tag v<SDK_VERSION>. Resolution
// order, identical in all seven wrappers:
//
//  1. B4N1_AUDIT_BIN — the offline door; a missing file is a typed error and
//     it never falls back to another path.
//  2. Verified cache <cache>/b4n1/b4n1-audit/<version>/<platform>/<asset>.
//  3. Download <base>/v<version>/<asset> + SHA256SUMS from the SAME tag,
//     verify SHA-256 BEFORE executing, then cache.
package b4n1audit

import (
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"io"
	"net/http"
	"os"
	"os/exec"
	"path/filepath"
	"runtime"
	"strings"
	"time"
)

// SDK_VERSION is the released version; the engine is fetched from tag v<version>.
const SDK_VERSION = "0.3.6"

const (
	binEnv      = "B4N1_AUDIT_BIN"
	cacheEnv    = "B4N1_AUDIT_CACHE_DIR"
	baseEnv     = "B4N1_AUDIT_RELEASE_BASE_URL"
	crate       = "b4n1-audit"
	defaultBase = "https://github.com/B4N1-com/b4n1-audit/releases/download"
)

var published = []string{
	"linux-amd64", "linux-arm64", "linux-ia32", "macos-x64",
	"macos-arm64", "windows-amd64", "windows-ia32",
}

// platformKey returns the published platform for this build, or "" when the
// platform has no asset.
func platformKey() string {
	var arch string
	switch runtime.GOARCH {
	case "amd64":
		arch = "amd64"
	case "arm64":
		arch = "arm64"
	case "386":
		arch = "ia32"
	default:
		return ""
	}
	switch runtime.GOOS {
	case "linux":
		return "linux-" + arch
	case "darwin":
		if arch == "arm64" {
			return "macos-arm64"
		}
		return "macos-x64"
	case "windows":
		return "windows-" + arch
	}
	return ""
}

func assetName(plat string) string {
	if strings.HasPrefix(plat, "windows-") {
		return crate + "-" + plat + ".exe"
	}
	return crate + "-" + plat
}

// cacheRoot is env > OS cache dir (never inside the package).
func cacheRoot() (string, error) {
	if override := strings.TrimSpace(os.Getenv(cacheEnv)); override != "" {
		return override, nil
	}
	return os.UserCacheDir()
}

func sha256Of(path string) (string, error) {
	fh, err := os.Open(path)
	if err != nil {
		return "", err
	}
	defer fh.Close()
	h := sha256.New()
	if _, err := io.Copy(h, fh); err != nil {
		return "", err
	}
	return hex.EncodeToString(h.Sum(nil)), nil
}

// parseSums reads sha256sum format into map[name]hex (odd lines are ignored).
func parseSums(text string) map[string]string {
	out := map[string]string{}
	for _, line := range strings.Split(text, "\n") {
		fields := strings.Fields(line)
		if len(fields) != 2 {
			continue
		}
		out[strings.TrimPrefix(fields[1], "*")] = strings.ToLower(fields[0])
	}
	return out
}

func instructions(plat, asset string) string {
	root, _ := cacheRoot()
	shown := plat
	if shown == "" {
		shown = "<plataforma no publicada>"
	}
	return fmt.Sprintf(
		"descarga el fichero %s y SHA256SUMS desde v%s (%s/v%s/), colócalos en %s "+
			"o define %s con la ruta al binario",
		asset, SDK_VERSION, defaultBase, SDK_VERSION,
		filepath.Join(root, "b4n1", crate, SDK_VERSION, shown), binEnv)
}

var httpClient = &http.Client{Timeout: 120 * time.Second} // GitHub redirects

func download(url, dest string) error {
	resp, err := httpClient.Get(url)
	if err != nil {
		return err
	}
	defer resp.Body.Close()
	if resp.StatusCode != http.StatusOK {
		return fmt.Errorf("HTTP %d en %s", resp.StatusCode, url)
	}
	out, err := os.Create(dest)
	if err != nil {
		return err
	}
	if _, err := io.Copy(out, resp.Body); err != nil {
		out.Close()
		os.Remove(dest)
		return err
	}
	return out.Close()
}

// BinaryPath returns the executable engine path, downloading it if needed.
func BinaryPath() (string, error) {
	if env := strings.TrimSpace(os.Getenv(binEnv)); env != "" {
		if info, err := os.Stat(env); err == nil && info.Mode().IsRegular() {
			return env, nil
		}
		return "", fmt.Errorf(
			"audit-binary-not-found: %s=%s no existe (la variable es la puerta offline y no cae a otra ruta)",
			binEnv, env)
	}

	plat := platformKey()
	if plat == "" {
		return "", fmt.Errorf(
			"audit-unsupported-platform: %s/%s no está publicada; plataformas del release: %s",
			runtime.GOOS, runtime.GOARCH, strings.Join(published, ", "))
	}

	asset := assetName(plat)
	root, err := cacheRoot()
	if err != nil {
		return "", fmt.Errorf("audit-download-failed: sin directorio de caché: %v. %s",
			err, instructions(plat, asset))
	}
	dir := filepath.Join(root, "b4n1", crate, SDK_VERSION, plat)
	binary := filepath.Join(dir, asset)
	sumsFile := filepath.Join(dir, "SHA256SUMS")

	if data, err := os.ReadFile(sumsFile); err == nil {
		if _, err := os.Stat(binary); err == nil {
			if expected, ok := parseSums(string(data))[asset]; ok {
				if got, err := sha256Of(binary); err == nil && got == expected {
					return binary, nil
				}
			}
			os.Remove(binary) // caché corrupto: se descarta y se rebaja
		}
	}

	base := strings.TrimRight(strings.TrimSpace(os.Getenv(baseEnv)), "/")
	if base == "" {
		base = defaultBase
	}
	tag := base + "/v" + SDK_VERSION
	if err := os.MkdirAll(dir, 0o755); err != nil {
		return "", fmt.Errorf("audit-download-failed: no se pudo crear el caché %s: %v. %s",
			dir, err, instructions(plat, asset))
	}

	tmpBin := filepath.Join(dir, "."+asset+".part")
	tmpSums := filepath.Join(dir, ".SHA256SUMS.part")
	if err := download(tag+"/SHA256SUMS", tmpSums); err != nil {
		os.Remove(tmpBin)
		os.Remove(tmpSums)
		return "", fmt.Errorf(
			"audit-download-failed: no se pudo descargar %s desde %s "+
				"(sin red o el release aún no existe): %v. %s",
			asset, tag, err, instructions(plat, asset))
	}
	if err := download(tag+"/"+asset, tmpBin); err != nil {
		os.Remove(tmpBin)
		os.Remove(tmpSums)
		return "", fmt.Errorf(
			"audit-download-failed: no se pudo descargar %s desde %s "+
				"(sin red o el release aún no existe): %v. %s",
			asset, tag, err, instructions(plat, asset))
	}

	sumsData, err := os.ReadFile(tmpSums)
	if err != nil {
		os.Remove(tmpBin)
		os.Remove(tmpSums)
		return "", fmt.Errorf("audit-download-failed: SHA256SUMS ilegible: %v. %s",
			err, instructions(plat, asset))
	}
	expected, ok := parseSums(string(sumsData))[asset]
	if !ok {
		os.Remove(tmpBin)
		os.Remove(tmpSums)
		return "", fmt.Errorf("audit-checksum-missing: SHA256SUMS de v%s no lista %s. %s",
			SDK_VERSION, asset, instructions(plat, asset))
	}
	got, err := sha256Of(tmpBin)
	if err != nil {
		os.Remove(tmpBin)
		os.Remove(tmpSums)
		return "", fmt.Errorf("audit-download-failed: no se pudo leer %s: %v", tmpBin, err)
	}
	if got != expected {
		os.Remove(tmpBin)
		os.Remove(tmpSums)
		return "", fmt.Errorf(
			"audit-checksum-mismatch: %s esperado %s y recibido %s; NO se ejecuta "+
				"(descárgalo otra vez del release oficial)", asset, expected, got)
	}

	if err := os.Chmod(tmpBin, 0o755); err != nil {
		return "", fmt.Errorf("audit-download-failed: chmod %s: %v", tmpBin, err)
	}
	if err := os.Rename(tmpSums, sumsFile); err != nil {
		return "", fmt.Errorf("audit-download-failed: instalar SHA256SUMS: %v", err)
	}
	if err := os.Rename(tmpBin, binary); err != nil {
		return "", fmt.Errorf("audit-download-failed: instalar %s: %v", binary, err)
	}
	return binary, nil
}

// Run invokes the engine and returns its stdout. A non-zero exit is an error
// (never a silent empty result).
func Run(args ...string) (string, error) {
	bin, err := BinaryPath()
	if err != nil {
		return "", err
	}
	cmd := exec.Command(bin, args...)
	var stderr strings.Builder
	cmd.Stderr = &stderr
	out, err := cmd.Output()
	if err != nil {
		return "", fmt.Errorf("b4n1-audit failed: %v: %s",
			err, strings.TrimSpace(stderr.String()))
	}
	return string(out), nil
}

// Client is a thin handle over the engine.
type Client struct{}

func NewClient() *Client { return &Client{} }

func (c *Client) Help() (string, error)            { return Run("--help") }
func (c *Client) Scan(path string) (string, error) { return Run("scan", path) }
func (c *Client) JSON(path string) (string, error) { return Run("json", path) }
