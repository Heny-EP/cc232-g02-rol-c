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

## Registro de cambios

Cada fila corresponde a un commit. El SHA de un commit solo se conoce después de hacerlo, así que se anota en el commit siguiente.

| Fecha y hora | SHA | Archivos | Qué cambió | Pruebas ejecutadas | Resultado |
|---|---|---|---|---|---|
| 2026-12-14 18:46 | `ad9a4cc` | estructura del repositorio | README, CONTRIBUTIONS, DECLARACIONES, fichas de evidencia e investigación, `run.sh`, `test.sh` | `bash test.sh` | Sin código todavía (esperado) |

## Colaboraciones

| Aporte | Quién lo escribió | Quién lo revisó |
|---|---|---|

## Código de compañeros que se usa

Copias sin cambios, tomadas del repositorio global.

| Archivo | Integrante y rol | Commit de origen en el global | Para qué se usa |
|---|---|---|---|

## Código adaptado del curso

| Archivo | Origen en el repositorio del curso | Cambios principales |
|---|---|---|
| `src/c_ranking/AlertRanking.java` | BinaryHeap de `semana07_heap/Semana07_Heap0.java` (`bubbleUp`) y `Semana07_Heap1.java` (`trickleDown`, `remove`, `heapify`); comparador con desempate de `semana13_integracion/Semana13_Integracion1.java` | Elementos `Alert` (cuenta y puntaje en milésimas); orden total: mayor puntaje primero y, si empatan, menor id; contadores de comparaciones e intercambios; dos formas de construir (heapify y altas sucesivas); `extractTop` para el top-k |

## Enlace con la integración

| Campo | Valor |
|---|---|
| Repositorio global | https://github.com/Marco-H-B/CC232-Proyecto-Final |
| SHA del global que contiene este aporte | |
