#!/bin/bash
# ── Compile & Run ──────────────────────────────────────────
SRC="src/main/java"
OUT="target/classes"

mkdir -p $OUT

echo "Compilation..."
# Ensure javac reads source files as UTF-8 (accents/emoji)
find $SRC -name "*.java" | xargs javac -encoding UTF-8 -d $OUT

if [ $? -eq 0 ]; then
  echo "Compilation réussie."
  echo "Lancement de l'interface..."
  java -cp $OUT com.atelier.prototype.ui.MainUI
else
  echo "Erreur de compilation."
fi
