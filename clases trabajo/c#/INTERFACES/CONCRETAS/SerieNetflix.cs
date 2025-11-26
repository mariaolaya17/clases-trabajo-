using Streaming.Abstractas;
using Streaming.Interfaces;
namespace Streaming.Concretas {
    public class SerieNetflix : CSerie, IDescargable, IFavorito {
        public SerieNetflix() : base() {}
        public SerieNetflix(string id,string titulo,string genero,int duracionMin,string clasificacion,string formato,int bitrate,int temporadas)
            : base(id,titulo,genero,duracionMin,clasificacion,formato,bitrate,temporadas) {}
        public void Descargar() => System.Console.WriteLine($"Descargando episodio de {Titulo}");
        public void AgregarAFavoritos() => System.Console.WriteLine($"'{Titulo}' agregado a favoritos.");
    }
}
