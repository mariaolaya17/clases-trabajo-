namespace Streaming.Abstractas {
    public abstract class CSerie : Multimedia {
        public int Temporadas { get; set; }
        protected CSerie() : base() {}
        protected CSerie(string id,string titulo,string genero,int duracionMin,string clasificacion,string formato,int bitrate,int temporadas)
            : base(id,titulo,genero,duracionMin,clasificacion,formato,bitrate) { Temporadas = temporadas; }
        public override void Reproducir() => System.Console.WriteLine($"Reproduciendo serie: {Titulo}");
    }
}
