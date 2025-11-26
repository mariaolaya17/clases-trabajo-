package abstractas

import "fmt"

type UsuarioBase struct {
    UserId, Nombre, Plan string
}

func NewUsuario(userId,nombre,plan string) *UsuarioBase { return &UsuarioBase{UserId:userId, Nombre:nombre, Plan:plan} }

func (u *UsuarioBase) Login() { fmt.Println("Usuario logged in:", u.Nombre) }
func (u *UsuarioBase) Logout() { fmt.Println("Usuario logged out:", u.Nombre) }
func (u *UsuarioBase) Finalizar() { fmt.Println("Usuario session closed:", u.Nombre) }
