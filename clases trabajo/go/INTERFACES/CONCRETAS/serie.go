package concretas

import (
    "fmt"
    "streaming/abstractas"
)

type SerieNetflix struct {
    *abstractas.CSerie
}

func NewSerieParams(id,titulo,genero string,duracion int,clasificacion,formato string,bitrate,temporadas int) *SerieNetflix {
    return &SerieNetflix{CSerie: abstractas.NewCSerieParams(id,titulo,genero,duracion,clasificacion,formato,bitrate,temporadas)}
}

func (s *SerieNetflix) Descargar() { fmt.Println("Descargando episodio de", s.Titulo) }
func (s *SerieNetflix) AgregarAFavoritos() { fmt.Printf("'%s' agregado a favoritos.\n", s.Titulo) }
