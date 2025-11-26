import UsuarioBase from '../abstractas/UsuarioBase.js';
export default class UsuarioPremium extends UsuarioBase {
  constructor(userId='',nombre='',plan='',pagoId=''){ super(userId,nombre,plan); this.pagoId=pagoId; }
  recomendar(){ return `Recomendación básica para ${this.nombre}`; }
  login(){ console.log(`Usuario premium ${this.nombre} logged in.`); }
  logout(){ console.log(`Usuario premium ${this.nombre} logged out.`); }
}
