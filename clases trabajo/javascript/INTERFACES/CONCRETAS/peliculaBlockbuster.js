import Multimedia from '../abstractas/Multimedia.js';
export default class PeliculaBlockbuster extends Multimedia {
  constructor(id='',titulo='',genero='',duracionMin=0,clasificacion='',formato='',bitrate=0,anioEstreno=0){
    super(id,titulo,genero,duracionMin,clasificacion,formato,bitrate);
    this.anioEstreno=anioEstreno;
  }
  reproducir(){ console.log(`Reproduciendo película: ${this.titulo}`); }
  valorar(estrellas){ console.log(`Película '${this.titulo}' valorada: ${estrellas}★`); }
}
