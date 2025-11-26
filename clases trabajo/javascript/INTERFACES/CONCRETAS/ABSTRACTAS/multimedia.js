import Contenido from './contenido.js';
export default class Multimedia extends Contenido {
  constructor(id='',titulo='',genero='',duracionMin=0,clasificacion='',formato='',bitrate=0){
    super(id,titulo,genero,duracionMin,clasificacion);
    this.formato=formato; this.bitrate=bitrate;
  }
  mostrarInfo(){ console.log(`Multimedia: ${this.titulo} (${this.formato})`); }
}
