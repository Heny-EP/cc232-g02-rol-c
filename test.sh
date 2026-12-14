#!/usr/bin/env bash
# CC-232 G02 Rol C - Compila src/ y tests/ y ejecuta las pruebas del Rol C.
# Uso: bash test.sh               todas (S05, S07, S10, S13, CS166C, BORDES)
#      bash test.sh --case S07    una sola
set -euo pipefail
cd "$(dirname "$0")"
files=$(find src tests -name '*.java' | sort)
if [[ -z "$files" ]]; then
  echo "Todavía no hay archivos .java en src/ ni tests/."
  exit 1
fi
rm -rf out
mkdir -p out
javac --release 17 -encoding UTF-8 -d out $files
if [[ ! -f out/Tests.class ]]; then
  echo "Compilación correcta ($(echo "$files" | wc -l) archivos). Todavía no hay pruebas: falta tests/Tests.java."
  exit 0
fi
java -cp out Tests "$@"
