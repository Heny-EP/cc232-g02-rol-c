#!/usr/bin/env bash
# CC-232 G02 Rol C - Compila src/ y ejecuta el programa principal.
# Uso: bash run.sh [opciones]
set -euo pipefail
cd "$(dirname "$0")"
files=$(find src -name '*.java' | sort)
if [[ -z "$files" ]]; then
  echo "Todavía no hay archivos .java en src/."
  exit 1
fi
rm -rf out
mkdir -p out
javac --release 17 -encoding UTF-8 -d out $files
if [[ ! -f out/Main.class ]]; then
  echo "Compilación correcta. Todavía no hay programa principal (Main) que ejecutar."
  exit 0
fi
java -cp out Main "$@"
