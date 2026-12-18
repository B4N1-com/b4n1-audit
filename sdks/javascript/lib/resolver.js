/**
 * resolver.js — contrato del resolver de audit.
 *
 * La implementacion real vive en ../src/binary.js (es la referencia del
 * ecosistema); este modulo solo expone el nombre y la forma que el resto de
 * SDKs usa, para que la suite los ejercite con el mismo driver. No reimplementa
 * nada.
 */
'use strict';

const binary = require('../src/binary.js');

module.exports = {
  // async: el llamante escribe (.resolve||.resolveAsync)().then(...) igual en
  // todos los crates; aqui el trabajo real es sincrono
  resolve: async () => binary.binaryPath(),
  binaryPath: binary.binaryPath,
  platformKey: binary.platformKey,
  assetName: binary.assetName,
  ResolveError: binary.ResolveError,
  BIN_ENV: binary.BIN_ENV,
  version: () => binary.VERSION,
};
