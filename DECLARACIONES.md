# Declaraciones: Rol C

Conceptos ajenos al curso que se consultaron con IA durante el desarrollo. Se completa en cada commit, con lo que ese commit agrega.

| Concepto | Dónde se usa | Por qué hacía falta | Qué se consultó |
|---|---|---|---|
| Puntaje entero en milésimas (aritmética de punto fijo) | `AlertRanking.Alert.score` (`long`) | Que puntajes iguales sean exactamente iguales y el desempate por id funcione | Por qué guardar 1.6 como 1600 evita errores de redondeo al comparar |
| Multiconjunto | Invariante de `AlertHeap` y comprobación de S07 | Expresar que extraer del heap no pierde ni duplica alertas | Diferencia entre conjunto y multiconjunto, y cómo comprobar que se conserva |
| Clave compuesta empaquetada en un `long` (desplazamiento de bits y máscara) | `AccountStats.pairKey`, `pairSource` y `pairDestination` | Usar el par ordenado (origen, destino) como una sola clave del `ChainedHashMap`, que tiene claves `long` | Cómo juntar dos `int` en un `long` y separarlos, y por qué hace falta la máscara `0xFFFFFFFFL` (extensión de signo) |
| Similitud de Jaccard en el puntaje | `FraudEngine.publishAlerts` (reglas `sim` y `sketch`) | Priorizar cuentas cuyas contrapartes casi coinciden con las de otra, no solo por actividad | Qué mide J = \|A ∩ B\| / \|A ∪ B\|, por qué J(∅, ∅) = 0 y cómo sumarlo a la actividad en milésimas enteras |
| Instantánea del estado (`snapshot`) y número de revisión | `FraudEngine.snapshot`, `revision`, `appendBatch` y `expire` | Demostrar que una operación rechazada o un lote revertido no cambian nada (I5) | Cómo comparar el estado observable antes y después de una operación, y cuándo debe cambiar la revisión |
| Precisión y recall (verdaderos y falsos positivos) | `Evaluator.evaluate` y `Metrics` | Medir qué tan buenas son las alertas: precisión = VP / alertas publicadas; recall = VP / cuentas fraudulentas | Qué mide cada métrica, qué es un falso positivo y por qué se reporta NA cuando el denominador es 0 |
| Separación de etiquetas (sin fuga de información) | `Evaluator.loadLabels`: las etiquetas solo se leen después de publicar | Que el motor no use la respuesta correcta para elegir sus alertas, porque eso inflaría la precisión | Qué es una fuga de información (*data leakage*) y cómo comprobar que no existe: invertir las etiquetas no debe cambiar las alertas |
