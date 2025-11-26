export default class ListaReproduccion {
  constructor(nombre=''){ this.nombre=nombre; this.items=[]; }
  addItem(c){ this.items.push(c); }
  compartir(plataforma){ console.log(`Lista '${this.nombre}' compartida en ${plataforma}`); }
  valorar(estrellas){ console.log(`Lista '${this.nombre}' valorada: ${estrellas}★`); }
}
