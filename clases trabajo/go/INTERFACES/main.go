package main

import (
    "streaming_go/concretas"
)

func main() {

    serie := concretas.NewSerieNetflix("Dark", "Misterio", 45, "+16", 3)
    serie.Reproducir()

    doc := concretas.NewDocumentalAnimal("Tigres", "Naturaleza", 55, "G", "Felinos", "NatGeo")
    doc.Narrar()
}
