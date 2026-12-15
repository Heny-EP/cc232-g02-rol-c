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

## Registro de cambios

Cada fila corresponde a un commit. El SHA de un commit solo se conoce después de hacerlo, así que se anota en el commit siguiente.

| Fecha y hora | SHA | Archivos | Qué cambió | Pruebas ejecutadas | Resultado |
|---|---|---|---|---|---|
| 2026-12-14 18:46 | `ad9a4cc` | estructura del repositorio | README, CONTRIBUTIONS, DECLARACIONES, fichas de evidencia e investigación, `run.sh`, `test.sh` | `bash test.sh` | Sin código todavía (esperado) |
| 2026-12-14 22:13 | `8818be4` | `src/c_ranking/AlertRanking.java` | Heap top-k de alertas (S07), código adaptado del curso, 2 conceptos declarados | `bash test.sh` y comprobación a mano de S07 (9 casos) | Compila; S07 correcto |

## Colaboraciones

| Aporte | Quién lo escribió | Quién lo revisó |
|---|---|---|

## Código de compañeros que se usa

Copias sin cambios, tomadas del repositorio global.

| Archivo | Integrante y rol | Commit de origen en el global | Qué es |
|---|---|---|---|
| `src/comun/Transfer.java` | Marco Antonio Huamani Bonifacio (Rol A) | `f0cda70` | Transferencia: id, tick, origen, destino y monto en céntimos |
| `src/comun/IntList.java` | Marco Antonio Huamani Bonifacio (Rol A) | `f0cda70` | Arreglo dinámico de enteros |
| `src/a_ledger/ChainedHashMap.java` | Marco Antonio Huamani Bonifacio (Rol A) | `9f2219e` | Tabla hash con encadenamiento separado y rehashing (claves `long`, valores `int`) |
| `src/a_ledger/ExactNeighborhoods.java` | Marco Antonio Huamani Bonifacio (Rol A) | `9f2219e` | Vecindarios exactos y Jaccard exacto |
| `src/b_grafo/BalancedAccounts.java` | Steven Alexander Villanueva Navarro (Rol B) | `1f629f1` | Árbol AVL de ids de cuenta |
| `src/b_grafo/NeighborhoodSimilarity.java` | Steven Alexander Villanueva Navarro (Rol B) | `12e6d9d` | Similitud de vecindarios (Jaccard) |
| `src/b_grafo/OddSketch.java` | Steven Alexander Villanueva Navarro (Rol B) | `c1ecf93` | Odd Sketch para estimar Jaccard |

## Código adaptado del curso

| Archivo | Origen en el repositorio del curso | Cambios principales |
|---|---|---|
| `src/c_ranking/AlertRanking.java` | BinaryHeap de `semana07_heap/Semana07_Heap0.java` (`bubbleUp`) y `Semana07_Heap1.java` (`trickleDown`, `remove`, `heapify`); comparador con desempate de `semana13_integracion/Semana13_Integracion1.java` | Elementos `Alert` (cuenta y puntaje en milésimas); orden total: mayor puntaje primero y, si empatan, menor id; contadores de comparaciones e intercambios; dos formas de construir (heapify y altas sucesivas); `extractTop` para el top-k |

## Enlace con la integración

| Campo | Valor |
|---|---|
| Repositorio global | https://github.com/Marco-H-B/CC232-Proyecto-Final |
| SHA del global que contiene este aporte | |
