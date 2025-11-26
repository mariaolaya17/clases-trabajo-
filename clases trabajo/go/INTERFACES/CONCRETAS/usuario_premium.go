package concretas

import (
    "fmt"
    "streaming/abstractas"
)

type UsuarioPremium struct {
    *abstractas.UsuarioBase
    PagoId string
}

func NewUsuarioPremium(userId,nombre,plan,pagoId string) *UsuarioPremium {
    return &UsuarioPremium{UsuarioBase: abstractas.NewUsuario(userId,nombre,plan), PagoId: pagoId}
}

func (u *UsuarioPremium) Recomendar() string { return "Recomendación básica para " + u.Nombre }
func (u *UsuarioPremium) Login() { fmt.Println("Usuario premium", u.Nombre, "logged in.") }
