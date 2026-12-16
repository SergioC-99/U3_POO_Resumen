#!/bin/bash
# Compila y ejecuta todos los ejemplos (necesita Java 17+ y javac en el PATH).
set -e
cd "$(dirname "$0")"
OUT=$(mktemp -d)
for d in 01_Clase 02_Atributos 03_Metodos 04_Objetos 05_Constructores 06_this_Getters_Setters \
         07_Referencias 09_toString 10_Static 11_Numeros_Aleatorios \
         12_Revision_de_tus_proyectos/Nave_corregida 12_Revision_de_tus_proyectos/Pocion_con_Principal; do
  echo "=============== $d ==============="
  javac -encoding UTF-8 -d "$OUT/$d" "$d"/*.java
  java -cp "$OUT/$d" Principal
done
echo "=============== 08_Modificadores_Acceso ==============="
javac -encoding UTF-8 -d "$OUT/08" 08_Modificadores_Acceso/banco/*.java 08_Modificadores_Acceso/tienda/*.java
java -cp "$OUT/08" tienda.Cajero
