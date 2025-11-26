
package abstractas

import "fmt"

type Contenido struct {
    Id, Titulo, Genero, Clasificacion string
    DuracionMin int
}

func NewContenidoParams(id,titulo,genero string,duracion int,clasificacion string) *Contenido {
    return &Contenido{Id:id, Titulo:titulo, Genero:genero, DuracionMin:duracion, Clasificacion:clasificacion}
}

func (c *Contenido) Reproducir() { fmt.Println("Reproduciendo:", c.Titulo) }
func (c *Contenido) MostrarInfo() { fmt.Println("Contenido:", c.Titulo) }
func (c *Contenido) Finalizar() { fmt.Println("Contenido finalizado:", c.Titulo) }
