import Multimedia from './Multimedia.js';
export default class CSerie extends Multimedia {
  constructor(id='',titulo='',genero='',duracionMin=0,clasificacion='',formato='',bitrate=0,temporadas=0){
    super(id,titulo,genero,duracionMin,clasificacion,formato,bitrate);
    this.temporadas=temporadas;
  }
  reproducir(){ console.log(`Reproduciendo serie: ${this.titulo}`); }
}
