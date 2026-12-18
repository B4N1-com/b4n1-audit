Gem::Specification.new do |s|
  s.name = "b4n1-audit"
  s.version = "0.3.4"
  s.summary = "Security and code-quality scanner (engine downloaded on first use)"
  s.description = "Thin Ruby wrapper around the b4n1-audit engine. The package carries no binary: it downloads the verified engine for your platform from the GitHub release on first use, then runs from a local cache."
  s.authors = ["Bani Montoya"]
  s.email = "banimontoya@gmail.com"
  s.files = Dir["lib/**/*"]
  s.require_paths = ["lib"]
  s.license = "BUSL-1.1"
  s.homepage = "https://github.com/B4N1-com/b4n1-audit"
end
