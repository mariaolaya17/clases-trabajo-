package abstractas

import "fmt"

type CSerie struct {
    Multimedia
    Temporadas int
}

func NewCSerieParams(id,titulo,genero string,duracion int,clasificacion,formato string,bitrate,temporadas int) *CSerie {
    return &CSerie{Multimedia: Multimedia{Contenido: *NewContenidoParams(id,titulo,genero,duracion,clasificacion), Formato: formato, Bitrate: bitrate}, Temporadas: temporadas}
}

func (s *CSerie) Reproducir() { fmt.Println("Reproduciendo serie:", s.Titulo) }
