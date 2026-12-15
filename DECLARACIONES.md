# Declaraciones: Rol C

Conceptos ajenos al curso que se consultaron con IA durante el desarrollo. Se completa en cada commit, con lo que ese commit agrega.

| Concepto | Dónde se usa | Por qué hacía falta | Qué se consultó |
|---|---|---|---|
| Puntaje entero en milésimas (aritmética de punto fijo) | `AlertRanking.Alert.score` (`long`) | Que puntajes iguales sean exactamente iguales y el desempate por id funcione | Por qué guardar 1.6 como 1600 evita errores de redondeo al comparar |
| Multiconjunto | Invariante de `AlertHeap` y comprobación de S07 | Expresar que extraer del heap no pierde ni duplica alertas | Diferencia entre conjunto y multiconjunto, y cómo comprobar que se conserva |
| Clave compuesta empaquetada en un `long` (desplazamiento de bits y máscara) | `AccountStats.pairKey`, `pairSource` y `pairDestination` | Usar el par ordenado (origen, destino) como una sola clave del `ChainedHashMap`, que tiene claves `long` | Cómo juntar dos `int` en un `long` y separarlos, y por qué hace falta la máscara `0xFFFFFFFFL` (extensión de signo) |
