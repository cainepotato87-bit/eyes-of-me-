#!/usr/bin/env bash
# Uso: ./commit_bloco.sh <inicio> <fim> "Aprendizado: ..."
# Exemplo: ./commit_bloco.sh 1 10 "Aprendizado: sequências, if/else e laços."
set -e
if [ $# -lt 3 ]; then
  echo 'Uso: ./commit_bloco.sh <inicio> <fim> "Aprendizado: ..."'
  exit 1
fi
ini=$(printf "%03d" "$1")
fim=$(printf "%03d" "$2")
pasta="bloco_${ini}_a_${fim}"
[ -d "$pasta" ] || { echo "Pasta $pasta não existe"; exit 1; }
git add "$pasta"
git commit -m "feat: questoes $1 a $2" -m "$3"
