package concretas

import (
    "fmt"
    "streaming/abstractas"
)

type ListaReproduccion struct {
    Nombre string
    Items  []*abstractas.Contenido
}

func NewLista(nombre string) *ListaReproduccion { return &ListaReproduccion{Nombre: nombre, Items: []*abstractas.Contenido{}} }

func (l *ListaReproduccion) Compartir(plataforma string) { fmt.Println("Lista '", l.Nombre, "' compartida en", plataforma) }
func (l *ListaReproduccion) Valorar(estrellas float64) { fmt.Printf("Lista '%s' valorada: %.1f★\n", l.Nombre, estrellas) }
