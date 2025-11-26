package abstractas

import "fmt"

type CDocumental struct {
    Multimedia
    Tema, Productor string
}

func NewCDocumentalParams(id,titulo,genero string,duracion int,clasificacion,formato,tema,productor string, bitrate int) *CDocumental {
    return &CDocumental{Multimedia: Multimedia{Contenido: *NewContenidoParams(id,titulo,genero,duracion,clasificacion), Formato: formato, Bitrate: bitrate}, Tema: tema, Productor: productor}
}

func (d *CDocumental) Reproducir() { fmt.Println("Reproduciendo documental:", d.Titulo) }
func (d *CDocumental) MostrarInfo() { fmt.Println("Documental:", d.Titulo, "- Tema:", d.Tema) }
