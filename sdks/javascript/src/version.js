"use strict";
/**
 * version — versión del SDK, en UN solo sitio (BUMP_FILES la actualiza).
 *
 * El motor descargado se pide al tag `v<VERSION>`: si esta constante y el
 * paquete publicado divergen, el primer uso pide un release que no existe.
 */
const VERSION = "0.3.5";

module.exports = { VERSION };
