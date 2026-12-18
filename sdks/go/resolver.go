package b4n1audit

// resolver.go — contrato del resolver de audit.
//
// La implementacion real vive en main.go (es la referencia del ecosistema);
// Resolve es el nombre que el resto de SDKs expone, para que la suite los
// ejercite con el mismo driver. No reimplementa nada.
func Resolve() (string, error) {
	return BinaryPath()
}
