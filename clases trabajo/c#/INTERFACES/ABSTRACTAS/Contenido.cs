using System;
namespace Streaming.Abstractas {
    public abstract class Contenido {
        public string Id { get; set; }
        public string Titulo { get; set; }
        public string Genero { get; set; }
        public int DuracionMin { get; set; }
        public string Clasificacion { get; set; }

        protected Contenido() {}
        protected Contenido(string id,string titulo,string genero,int duracionMin,string clasificacion) {
            Id = id; Titulo = titulo; Genero = genero; DuracionMin = duracionMin; Clasificacion = clasificacion;
        }

        public abstract void Reproducir();
        public abstract void MostrarInfo();

        public virtual void Finalizar() => Console.WriteLine($"Contenido '{Titulo}' finalizado.");
    }
}
