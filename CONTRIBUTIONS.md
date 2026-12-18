# Contribuciones: Rol C

## Datos del aporte

| Campo | Valor |
|---|---|
| Integrante | Enrique Alejandro Paul Flores |
| Rol | C: ranking, evaluación e integración |
| Semanas | 5, 7, 10 y 13, más CS166-C |
| Repositorio personal | https://github.com/Heny-EP/cc232-g02-rol-c |
| Repositorio global | https://github.com/Marco-H-B/CC232-Proyecto-Final |

## Tareas

| Tarea | Archivos | Pruebas | Estado |
|---|---|---|---|
| Heap y top-k de alertas (S07) | `src/c_ranking/AlertRanking.java` | Compila (`bash test.sh`). Comprobación a mano de S07: top-3 con empates = 40, 10, 20 (heapify y altas sucesivas); heapify 2026 comparaciones frente a 8194 | Implementada |
| Incorporar desde el global las clases del bloque 1 (roles A y B) | `src/comun/`, `src/a_ledger/`, `src/b_grafo/` (7 archivos) | Copias idénticas al global; `bash test.sh` compila 8 archivos | Hecha |
| Map de frecuencias y Set de contrapartes (S10) | `src/c_ranking/AccountStats.java` | Compila (`bash test.sh`). Comprobación a mano de S10 con `updateCounts` (16 casos): frecuencia 1->2 = 3 y la inversa 2->1 = 1; N(1) = {2, 3} en hash y en AVL; al expirar, el conteo que llega a 0 sale del Map; resultado igual al recálculo | Implementada |
| Incorporar desde el global las clases del bloque 2 (roles A y B) y `CsvIO` | `src/a_ledger/`, `src/b_grafo/`, `src/comun/` (7 archivos) | Copias idénticas al global; `bash test.sh` compila 16 archivos | Hecha |
| Bajas en el BST del corte de auditoría (S05) | `deactivateAccount` y `splice` dentro de `src/a_ledger/AccountOrder.java` (archivo del Rol A, según el plan del grupo) | Comprobación a mano de S05 (8 casos): cuenta ausente, hoja, nodo con un hijo (`splice`), raíz con dos hijos (sucesor 55), inorder = [20, 30, 55, 60, 70], vaciar el árbol, un solo nodo. Con `FraudEngine` (3 casos más): la cuenta sale del corte al expirar su única transferencia y el corte coincide con el recálculo | Integrada en el archivo del Rol A |
| Motor integrado y publicación de alertas (S13) | `src/c_ranking/FraudEngine.java` | Compila (`bash test.sh`). Pruebas S13 del modelo (11 casos): tras alta, reenvío y expiración, vistas y alertas = recálculo; cada alerta cita cuentas y transferencias vigentes; expirar hacia atrás se rechaza sin mutar; un lote con conflicto se revierte y el estado queda idéntico. Las pruebas S07 y S10 originales, que usan el motor, también pasan (23 casos) | Implementada |
| Evaluación de las alertas con etiquetas separadas | `src/c_ranking/Evaluator.java` | Compila (`bash test.sh`). Comprobación a mano (12 casos): con `data/demo`, regla `sim` y k = 5 da 3 VP y 2 FP, precisión = recall = 0.6; invertir las etiquetas no cambia las alertas; sin alertas o sin positivos la métrica es NA; un `labels.csv` inválido se rechaza (cabecera, etiqueta, cuenta desconocida o repetida, campos) | Implementada |
| Incorporar desde el global el bloque 3 del Rol A y los datos de demostración | `src/a_ledger/Generator.java`, `src/a_ledger/IbmImporter.java`, `data/demo/` | Copias idénticas al global; `bash test.sh` compila 20 archivos | Hecha |
| Consola del flujo completo y campañas experimentales | `src/c_ranking/Main.java`, `Benchmark.java`, `Summarize.java`; `run.sh` con `data/demo` por defecto | `bash run.sh`: 26 filas aceptadas, 1 reenvío, 4 rechazadas, 1 conflicto con su lote revertido; 5 alertas; precisión 0.6; verificación contra recálculo OK; salida en `results/demo/`, igual a la del modelo. `Main generate` + `run` sobre 64 cuentas: verificación OK. Entrada inexistente o k negativo: código de salida 2 | Implementada |
| Pruebas del Rol C | `tests/TestsC.java`; `tests/Tests.java` (ejecutor con los casos del Rol C) | `bash test.sh`: 62 aserciones correctas, 0 fallidas (S05: 11, S07: 9, S10: 14, S13: 11, CS166C: 7, BORDES: 10). `bash test.sh --case S07` corre un solo caso; un caso inexistente sale con código 2 | Implementada |
| Fichas de investigación CS166-C y de evidencia | `docs/research/C.md`, `docs/evidencia/C.md` | Trazas comprobadas ejecutando el código (S05, S07, S10, demo con ACT y SIM). Campaña `cs166` corrida con el código de este repositorio: la fila citada (256 cuentas, semilla 201) y el resumen coinciden con `results/summary/cs166.md` del global | Hecha |

## Registro de cambios

Cada fila corresponde a un commit. El SHA de un commit solo se conoce después de hacerlo, así que se anota en el commit siguiente.

| Fecha y hora | SHA | Archivos | Qué cambió | Pruebas ejecutadas | Resultado |
|---|---|---|---|---|---|
| 2026-12-14 18:46 | `ad9a4cc` | estructura del repositorio | README, CONTRIBUTIONS, DECLARACIONES, fichas de evidencia e investigación, `run.sh`, `test.sh` | `bash test.sh` | Sin código todavía (esperado) |
| 2026-12-14 22:13 | `8818be4` | `src/c_ranking/AlertRanking.java` | Heap top-k de alertas (S07), código adaptado del curso, 2 conceptos declarados | `bash test.sh` y comprobación a mano de S07 (9 casos) | Compila; S07 correcto |
| 2026-12-14 22:59 | `766d5f9` | 7 archivos en `src/comun/`, `src/a_ledger/`, `src/b_grafo/` | Copia sin cambios del bloque 1 desde el global | `bash test.sh` y comparación con el global | Compila 8 archivos; copias idénticas |
| 2026-12-14 23:12 | `6ac4311` | `src/c_ranking/AccountStats.java` | Map de frecuencias y Set de contrapartes (S10), código adaptado del curso, 1 concepto declarado | `bash test.sh` y comprobación a mano de S10 (16 casos) | Compila 9 archivos; S10 correcto |
| 2026-12-15 21:35 | `6104fcb` | 7 archivos en `src/a_ledger/`, `src/b_grafo/`, `src/comun/` | Copia sin cambios del bloque 2 y `CsvIO` desde el global; tarea S05 | `bash test.sh`, comparación con el global y comprobación a mano de S05 (8 casos) | Compila 16 archivos; copias idénticas; S05 correcto |
| 2026-12-16 19:08 | `655f5f8` | `src/c_ranking/FraudEngine.java` | Motor integrado (S13), código adaptado del curso, 2 conceptos declarados; usos de las clases de los compañeros | `bash test.sh`; pruebas S13 y S05 del modelo (22 casos) y S07 y S10 originales (23 casos) | Compila 17 archivos; todo correcto |
| 2026-12-17 19:52 | `e02cf7b` | `src/c_ranking/Evaluator.java` | Evaluación con precisión y recall, con las etiquetas separadas del motor | `bash test.sh` y comprobación a mano con `data/demo` (12 casos) | Compila 18 archivos; precisión 0.6 en demo |
| 2026-12-17 20:05 | `b593bbd` | `DECLARACIONES.md` | 2 conceptos de `Evaluator`: precisión y recall, separación de etiquetas | — | — |
| 2026-12-17 20:05 | `12bdb23` | `src/a_ledger/Generator.java`, `IbmImporter.java`, `data/demo/` | Copia sin cambios del bloque 3 y de los datos de demostración desde el global | `bash test.sh` y comparación con el global | Compila 20 archivos; copias idénticas |
| 2026-12-17 20:31 | `39dc803` | `src/c_ranking/Main.java`, `Benchmark.java`, `Summarize.java`, `run.sh`, `results/demo/` | Consola, campañas experimentales y resúmenes; `run.sh` con `data/demo` por defecto; 3 conceptos declarados | `bash run.sh`, `Main generate` + `run`, argumentos inválidos | 5 alertas, precisión 0.6, verificación OK; salida igual a la del modelo |
| 2026-12-17 21:33 | `96ffa25` | `tests/TestsC.java`, `tests/Tests.java`, `tests/Check.java` | Pruebas del Rol C y su ejecutor | `bash test.sh` | 62 aserciones correctas, 0 fallidas |
| 2026-12-17 22:52 | `a4b2245` | `docs/research/C.md`, `docs/evidencia/C.md` | Fichas de investigación CS166-C y de evidencia | Trazas y campaña `cs166` ejecutadas con el código de este repositorio | Coinciden con lo citado y con el resumen del global |

## Colaboraciones

| Aporte | Quién lo escribió | Quién lo revisó |
|---|---|---|

## Código de compañeros que se usa

Copias sin cambios, tomadas del repositorio global.

| Archivo | Integrante y rol | Commit de origen en el global | Qué es | Dónde lo usa el Rol C |
|---|---|---|---|---|
| `src/comun/Transfer.java` | Marco Antonio Huamani Bonifacio (Rol A) | `f0cda70` | Transferencia: id, tick, origen, destino y monto en céntimos | `AccountStats.updateCounts` y `FraudEngine.apply` reciben la transferencia que entra o sale |
| `src/comun/IntList.java` | Marco Antonio Huamani Bonifacio (Rol A) | `f0cda70` | Arreglo dinámico de enteros | `AccountStats.counterparts` devuelve las contrapartes; `FraudEngine` arma con ella los vecindarios y el corte |
| `src/a_ledger/ChainedHashMap.java` | Marco Antonio Huamani Bonifacio (Rol A) | `9f2219e` | Tabla hash con encadenamiento separado y rehashing (claves `long`, valores `int`) | Es el Map de `AccountStats` (`pairCount`, `neighbors[i]`) y el índice cuenta → posición de `FraudEngine`, que también usa `Evaluator` |
| `src/a_ledger/ExactNeighborhoods.java` | Marco Antonio Huamani Bonifacio (Rol A) | `9f2219e` | Vecindarios exactos y Jaccard exacto | `FraudEngine.verifyAgainstRecompute`: vecindarios exactos sin Map, para comparar |
| `src/b_grafo/BalancedAccounts.java` | Steven Alexander Villanueva Navarro (Rol B) | `1f629f1` | Árbol AVL de ids de cuenta | `AccountStats.orderedCounterparts` (Set ordenado) y auditoría con AVL en `publishAlerts` |
| `src/b_grafo/NeighborhoodSimilarity.java` | Steven Alexander Villanueva Navarro (Rol B) | `12e6d9d` | Similitud de vecindarios (Jaccard) | `FraudEngine.publishAlerts`: mejor pareja por Jaccard de cada cuenta (reglas `sim` y `sketch`) |
| `src/b_grafo/OddSketch.java` | Steven Alexander Villanueva Navarro (Rol B) | `c1ecf93` | Odd Sketch para estimar Jaccard | Regla `sketch` de `publishAlerts`: estimación de Jaccard |
| `src/comun/CsvIO.java` | Marco Antonio Huamani Bonifacio (Rol A) | `f0cda70` | Lectura y escritura de archivos, formato decimal y huella SHA-256 | `publishAlerts` da formato al Jaccard en los motivos; `Evaluator` lee `labels.csv` y da formato a las métricas |
| `src/a_ledger/AccountOrder.java` | Marco Antonio Huamani Bonifacio (Rol A) | `6c2bff8` | BST del corte de auditoría por id de cuenta (S04 del Rol A) | Corte de auditoría de `FraudEngine` (`addAccount`, `deactivateAccount`). Contiene la parte S05 del Rol C: `deactivateAccount` y `splice`; atribución registrada en el CONTRIBUTIONS del global |
| `src/a_ledger/TransferIds.java` | Marco Antonio Huamani Bonifacio (Rol A) | `a084422` | Deduplicación de ids de transferencia (reenvío o conflicto) | `FraudEngine.apply` registra el id y distingue alta, reenvío o conflicto |
| `src/a_ledger/TransferLedger.java` | Marco Antonio Huamani Bonifacio (Rol A) | `c371c75` | Registro de transferencias válidas (fuente de verdad) | Fuente de verdad de `FraudEngine`; `undo` retira la última y la verificación recalcula desde aquí |
| `src/a_ledger/TransferWindow.java` | Marco Antonio Huamani Bonifacio (Rol A) | `b8b3e6e` | Ventana de transferencias vigentes (lista doblemente enlazada) | Ventana de transferencias vigentes de `FraudEngine` (alta, expiración y reversión) |
| `src/b_grafo/AccountGraph.java` | Steven Alexander Villanueva Navarro (Rol B) | `ac09690` | Grafo de cuentas: BFS, DFS de tres colores y componentes | `publishAlerts` arma el grafo de la ventana: componentes, ciclo y alcance a 2 saltos (BFS) |
| `src/b_grafo/TransferBatch.java` | Steven Alexander Villanueva Navarro (Rol B) | `16a0e0c` | Lote con cola FIFO y reversión LIFO | `FraudEngine.appendBatch` usa su cola FIFO y `replayBatch`; `FraudEngine` implementa `BatchTarget` |
| `src/a_ledger/Generator.java` | Marco Antonio Huamani Bonifacio (Rol A) | `8573188` | Generador sintético de transferencias con semilla | `Main generate` crea datos sintéticos; `Benchmark` genera la entrada de cada corrida de las campañas |
| `src/a_ledger/IbmImporter.java` | Marco Antonio Huamani Bonifacio (Rol A) | `ec46d55` | Importador de datasets externos de IBM | `Main import-ibm` convierte el archivo de IBM para la campaña externa |
| `data/demo/` (`accounts.csv`, `tx.csv`, `labels.csv`) | Marco Antonio Huamani Bonifacio (Rol A) | `7c4a922` | Datos de demostración: 12 cuentas, transferencias (con filas inválidas a propósito) y etiquetas | Entrada por defecto de `bash run.sh`; comprobación a mano de `Evaluator` (precisión 0.6) |
| `tests/Check.java` | Marco Antonio Huamani Bonifacio (Rol A), archivo común | `f42c831` | Utilidades de aserción de las pruebas (`begin`, `equal`, `isTrue`, `sameAlerts`) | Todas las aserciones de `TestsC` y el resumen final de `Tests` |

## Código adaptado del curso

| Archivo | Origen en el repositorio del curso | Cambios principales |
|---|---|---|
| `src/c_ranking/AlertRanking.java` | BinaryHeap de `semana07_heap/Semana07_Heap0.java` (`bubbleUp`) y `Semana07_Heap1.java` (`trickleDown`, `remove`, `heapify`); comparador con desempate de `semana13_integracion/Semana13_Integracion1.java` | Elementos `Alert` (cuenta y puntaje en milésimas); orden total: mayor puntaje primero y, si empatan, menor id; contadores de comparaciones e intercambios; dos formas de construir (heapify y altas sucesivas); `extractTop` para el top-k |
| `src/c_ranking/AccountStats.java` | Map para contar frecuencias de `semana10_map_set/Semana10_MapSet0.java` (`get` y luego `put` con el conteo + 1); Set sin duplicados y elección entre tabla hash y árbol balanceado de `Semana10_MapSet1.java` | Clave del par (origen, destino) en un solo `long`; el conteo suma +1 al entrar una transferencia y −1 al salir, y la clave sale del Map al llegar a 0; el Set de contrapartes N(i) son las claves de `neighbors[i]`; variante ordenada con el AVL del Rol B; `diff` para comparar con un recálculo. Usa el `ChainedHashMap` del Rol A en lugar de `HashMap`/`HashSet`/`TreeSet` de Java |
| `src/c_ranking/FraudEngine.java` | Sistema integrador de `semana13_integracion/Semana13_Integracion1.java` (`ServiceSystem`: varias estructuras coordinadas) y `Lectura13.md` (selección por operación dominante, fuente de verdad, invariantes coordinados y oráculo independiente) | Coordina las estructuras de los tres roles; fuente de verdad = `TransferLedger` + `TransferIds`; vistas incrementales (ventana, `AccountStats`, corte de auditoría) con +1/−1; vistas por consulta (grafo, componentes, ciclo, similitud y top-k); `verifyAgainstRecompute` compara con un recálculo completo; `snapshot` comprueba que una operación inválida no muta nada; cada alerta lleva motivos y evidencias |

## Enlace con la integración

Repositorio global: https://github.com/Marco-H-B/CC232-Proyecto-Final

Cada aporte se sube primero a este repositorio y después se copia sin cambios al global.

| Aporte | Commit en este repositorio | Commit en el global |
|---|---|---|
| `src/c_ranking/AlertRanking.java` (S07) | `8818be4` | `ac7d069` |
| `src/c_ranking/AccountStats.java` (S10) | `6ac4311` | `1d74f89` |
| Registro de ambos en el CONTRIBUTIONS del global | — | `8315581` |
| `src/c_ranking/FraudEngine.java` (S13) | `655f5f8` | `c08c14b` |
| Registro de `FraudEngine` en el CONTRIBUTIONS del global | — | `88ef6a9` |
| `src/c_ranking/Evaluator.java` | `e02cf7b` | `4b5ec5e` |
| `src/c_ranking/Main.java`, `Benchmark.java`, `Summarize.java` | `39dc803` | `7f2a217` |
| `tests/TestsC.java` y el ejecutor común `tests/Tests.java` (completo, con los casos de A, B y C) | `96ffa25` | `d377f5a` |
| `docs/research/C.md` y `docs/evidencia/C.md` | `a4b2245` | `31fadec` |
| Registro de `Evaluator`, `Main`, pruebas y fichas en el CONTRIBUTIONS del global | — | `a553d7f` |

En el global, `bash test.sh` da 198 aserciones correctas y 0 fallidas, y `bash run.sh` publica 5 alertas con precisión 0.6 y verificación OK.
