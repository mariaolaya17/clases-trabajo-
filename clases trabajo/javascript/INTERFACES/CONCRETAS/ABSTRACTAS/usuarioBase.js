export default class UsuarioBase {
  constructor(userId='',nombre='',plan=''){ this.userId=userId; this.nombre=nombre; this.plan=plan; }
  login(){ console.log('Usuario logged in:', this.nombre); }
  logout(){ console.log('Usuario logged out:', this.nombre); }
  finalizar(){ console.log(`Usuario '${this.nombre}' session closed.`); }
}
