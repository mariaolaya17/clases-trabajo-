using Streaming.Abstractas;
using Streaming.Interfaces;
namespace Streaming.Concretas {
    public class DocumentalAnimal : CDocumental, ICompartible, IValoracion {
        public DocumentalAnimal() : base() {}
        public DocumentalAnimal(string id,string titulo,string genero,int duracionMin,string clasificacion,string formato,int bitrate,string tema,string productor)
            : base(id,titulo,genero,duracionMin,clasificacion,formato,bitrate,tema,productor) {}
        public void Compartir(string plataforma) => System.Console.WriteLine($"Compartiendo {Titulo} en {plataforma}");
        public void Valorar(double estrellas) => System.Console.WriteLine($"Documental '{Titulo}' valorado: {estrellas}★");
    }
}
