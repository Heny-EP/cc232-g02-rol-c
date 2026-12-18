# CC-232 G02 · Rol C: ranking, evaluación e integración

Repositorio personal del **Rol C** del proyecto G02, *Detección de fraude financiero sintético*.

- **Integrante:** Enrique Alejandro Paul Flores
- **Repositorio global del grupo:** https://github.com/Marco-H-B/CC232-Proyecto-Final

## Alcance del rol

Semanas 5, 7, 10 y 13, la extensión CS166-C y la integración. El Rol C puntúa las cuentas, publica las alertas más sospechosas y evalúa el resultado.

## Requisitos

- Java 17 o superior (`javac -version`). Se compila con `--release 17`.
- Bash (Linux, macOS o Git Bash en Windows).

## Compilar y probar

```bash
bash test.sh                 # compila src/ y tests/ y ejecuta las pruebas
bash test.sh --case S07      # una sola prueba: S05, S07, S10, S13, CS166C o BORDES
```

## Ejecutar

```bash
bash run.sh                  # compila src/, procesa data/demo y deja la salida en results/demo/
bash run.sh --input DIR --output DIR --k 5 --rule act    # otra entrada u otras opciones (ver src/c_ranking/Main.java)
```

## Estructura

```text
src/c_ranking/        código del Rol C
src/comun/            copia sin cambios del Rol A (repositorio global)
src/a_ledger/         copia sin cambios del Rol A (repositorio global)
src/b_grafo/          copia sin cambios del Rol B (repositorio global)
tests/                pruebas
data/demo/            datos de demostración (copia sin cambios del repositorio global)
docs/evidencia/C.md   ficha de evidencia (13 semanas)
docs/research/C.md    investigación CS166 del Rol C
experiments/          configuración de las corridas
results/              resultados
```

## Registro y declaraciones

- [CONTRIBUTIONS.md](CONTRIBUTIONS.md): tareas, cambios, pruebas, SHA, colaboraciones, código de compañeros que se usa, código adaptado del curso y enlace a la integración.
- [DECLARACIONES.md](DECLARACIONES.md): conceptos ajenos al curso que se consultaron.
