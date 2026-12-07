Gem::Specification.new do |s|
  s.name = "b4n1-audit"
  s.version = "0.3.3"
  s.summary = "Security and code-quality scanner with a bundled binary"
  s.description = "Thin Ruby wrapper around the b4n1-audit binary (7 platforms bundled)."
  s.authors = ["Bani Montoya"]
  s.email = "banimontoya@gmail.com"
  s.files = Dir["lib/**/*", "bin/*"]
  s.require_paths = ["lib"]
  s.license = "BUSL-1.1"
  s.homepage = "https://github.com/B4N1-com/b4n1-audit"
end
