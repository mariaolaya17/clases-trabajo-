import CSerie from '../abstractas/CSerie.js';
export default class SerieNetflix extends CSerie {
  constructor(id='',titulo='',genero='',duracionMin=0,clasificacion='',formato='',bitrate=0,temporadas=0){
    super(id,titulo,genero,duracionMin,clasificacion,formato,bitrate,temporadas);
  }
  descargar(){ console.log(`Descargando episodio de ${this.titulo}`); }
  agregarAFavoritos(){ console.log(`'${this.titulo}' agregado a favoritos.`); }
}
