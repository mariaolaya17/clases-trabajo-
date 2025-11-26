namespace Streaming.Abstractas {
    public abstract class CDocumental : Multimedia {
        public string Tema { get; set; }
        public string Productor { get; set; }
        protected CDocumental() : base() {}
        protected CDocumental(string id,string titulo,string genero,int duracionMin,string clasificacion,string formato,int bitrate,string tema,string productor)
            : base(id,titulo,genero,duracionMin,clasificacion,formato,bitrate) { Tema = tema; Productor = productor; }
        public override void Reproducir() => System.Console.WriteLine($"Reproduciendo documental: {Titulo}");
    }
}
