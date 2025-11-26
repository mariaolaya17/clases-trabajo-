import CDocumental from '../abstractas/CDocumental.js';
export default class DocumentalAnimal extends CDocumental {
  constructor(id='',titulo='',genero='',duracionMin=0,clasificacion='',formato='',bitrate=0,tema='',productor=''){
    super(id,titulo,genero,duracionMin,clasificacion,formato,bitrate,tema,productor);
  }
  compartir(plataforma){ console.log(`Compartiendo ${this.titulo} en ${plataforma}`); }
  valorar(estrellas){ console.log(`Documental '${this.titulo}' valorado: ${estrellas}★`); }
}
