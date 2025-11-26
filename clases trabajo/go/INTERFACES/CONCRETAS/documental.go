package concretas

import (
    "fmt"
    "streaming/abstractas"
)

type DocumentalAnimal struct {
    *abstractas.CDocumental
}

func NewDocumentalParams(id,titulo,genero string,duracion int,clasificacion,formato,tema,productor string, bitrate int) *DocumentalAnimal {
    return &DocumentalAnimal{CDocumental: abstractas.NewCDocumentalParams(id,titulo,genero,duracion,clasificacion,formato,tema,productor,bitrate)}
}

func (d *DocumentalAnimal) Compartir(plataforma string) { fmt.Println("Compartiendo", d.Titulo, "en", plataforma) }
func (d *DocumentalAnimal) Valorar(estrellas float64) { fmt.Printf("Documental '%s' valorado: %.1f★\n", d.Titulo, estrellas) }
