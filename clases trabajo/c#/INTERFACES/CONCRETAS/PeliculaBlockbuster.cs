using Streaming.Abstractas;
using Streaming.Interfaces;
namespace Streaming.Concretas {
    public class PeliculaBlockbuster : Multimedia, IValoracion {
        public int AnioEstreno { get; set; }
        public PeliculaBlockbuster() : base() {}
        public PeliculaBlockbuster(string id,string titulo,string genero,int duracionMin,string clasificacion,string formato,int bitrate,int anio) 
            : base(id,titulo,genero,duracionMin,clasificacion,formato,bitrate) { AnioEstreno = anio; }
        public override void Reproducir() => System.Console.WriteLine($"Reproduciendo película: {Titulo}");
        public void Valorar(double estrellas) => System.Console.WriteLine($"Película '{Titulo}' valorada: {estrellas}★");
    }
}
