package concretas

import (
    "fmt"
    "streaming/abstractas"
)

type PeliculaBlockbuster struct {
    abstractas.Contenido
    AnioEstreno int
}

func NewPeliculaParams(id,titulo,genero string,duracion int,clasificacion string,anio int) *PeliculaBlockbuster {
    return &PeliculaBlockbuster{Contenido:*abstractas.NewContenidoParams(id,titulo,genero,duracion,clasificacion), AnioEstreno: anio}
}

func (p *PeliculaBlockbuster) Reproducir() { fmt.Println("Reproduciendo película:", p.Titulo) }
func (p *PeliculaBlockbuster) Valorar(estrellas float64) { fmt.Printf("Película '%s' valorada: %.1f★\n", p.Titulo, estrellas) }
