package java;

import java.INTERFACES.CONCRETAS.serieNetflix;

public class Main {
    public static <DocumentalAnimal> void main(String[] args) {

        serieNetflix s = new serieNetflix();
        s.reproducir();
        s.descargar();

        DocumentalAnimal d = new DocumentalAnimal(
                "Tigres del Amazonas", "Naturaleza", 55, "G", "Felinos", "NatGeo"
        );
        ((Object) d).narrar();
        ((serieNetflix) d).mostrarInfo();
    }
}
