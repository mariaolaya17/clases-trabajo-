using Concretas;

class Program
{
    static void Main(string[] args)
    {
        var serie = new SerieNetflix("Dark", "Misterio", 45, "+16", 3);
        serie.Reproducir();
        serie.Descargar();

        var doc = new DocumentalAnimal("Tigres", "Naturaleza", 55, "G", "Felinos", "NatGeo");
        doc.Narrar();
        doc.MostrarInfo();
    }
}
