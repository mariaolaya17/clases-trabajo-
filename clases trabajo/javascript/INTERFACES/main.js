import { SerieNetflix } from "./concretas/SerieNetflix.js";
import { DocumentalAnimal } from "./concretas/DocumentalAnimal.js";

const serie = new SerieNetflix("Dark", "Misterio", 45, "+16", 3);
serie.reproducir();
serie.descargar();

const doc = new DocumentalAnimal(
  "Tigres",
  "Naturaleza",
  55,
  "G",
  "Felinos",
  "NatGeo"
);

doc.narrar();
doc.mostrarInfo();
