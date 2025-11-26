package interfaces

type Descargable interface{ Descargar() }
type Favorito interface{ AgregarAFavoritos() }
type Compartible interface{ Compartir(plataforma string) }
type Valoracion interface{ Valorar(estrellas float64) }
type Recomendable interface{ Recomendar() string }
