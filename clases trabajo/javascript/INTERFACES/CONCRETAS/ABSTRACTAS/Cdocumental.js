import Multimedia from './Multimedia.js';
export default class CDocumental extends Multimedia {
  constructor(id='',titulo='',genero='',duracionMin=0,clasificacion='',formato='',bitrate=0,tema='',productor=''){
    super(id,titulo,genero,duracionMin,clasificacion,formato,bitrate);
    this.tema=tema; this.productor=productor;
  }
  reproducir(){ console.log(`Reproduciendo documental: ${this.titulo}`); }
  mostrarInfo(){ console.log(`Documental: ${this.titulo} - Tema: ${this.tema}`); }
}
