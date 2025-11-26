export default class Contenido {
  constructor(id='',titulo='',genero='',duracionMin=0,clasificacion='') {
    this.id=id; this.titulo=titulo; this.genero=genero; this.duracionMin=duracionMin; this.clasificacion=clasificacion;
  }
  reproducir(){ throw new Error('Implementar reproducir'); }
  mostrarInfo(){ console.log(`Contenido: ${this.titulo}`); }
  finalizar(){ console.log(`Contenido '${this.titulo}' finalizado.`); }
}
