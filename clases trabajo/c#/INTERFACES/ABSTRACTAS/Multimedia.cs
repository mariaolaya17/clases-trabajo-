namespace Streaming.Abstractas {
    public abstract class Multimedia : Contenido {
        public string Formato { get; set; }
        public int Bitrate { get; set; }
        protected Multimedia() : base() {}
        protected Multimedia(string id,string titulo,string genero,int duracionMin,string clasificacion,string formato,int bitrate)
            : base(id,titulo,genero,duracionMin,clasificacion) {
            Formato = formato; Bitrate = bitrate;
        }
        public override void MostrarInfo() => System.Console.WriteLine($"Multimedia: {Titulo} ({Formato})");
    }
}
