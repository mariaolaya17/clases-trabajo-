using Streaming.Abstractas;
using Streaming.Interfaces;
using System.Collections.Generic;
namespace Streaming.Concretas {
    public class ListaReproduccion : ICompartible, IValoracion {
        public string Nombre { get; set; }
        public List<Contenido> Items { get; set; } = new List<Contenido>();
        public void Compartir(string plataforma) => System.Console.WriteLine($"Lista '{Nombre}' compartida en {plataforma}");
        public void Valorar(double estrellas) => System.Console.WriteLine($"Lista '{Nombre}' valorada: {estrellas}★");
    }
}
