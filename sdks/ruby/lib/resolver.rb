# frozen_string_literal: true

# resolver.rb — contrato del resolver de audit.
#
# La implementacion real vive en b4n1audit.rb (es la referencia del ecosistema);
# este modulo expone el nombre y la forma que el resto de SDKs usa, para que la
# suite los ejercite con el mismo driver. No reimplementa nada.
require_relative "b4n1audit"

module B4n1AuditResolver
  def self.binary_path
    B4n1Audit.binary_path
  end
end
