package java.INTERFACES.CONCRETAS;

import java.INTERFACES.Valoracion;

public class documentalAnimal extends CDocumental implements Compartible, Valoracion {
    private String titulo;
    private String tema;
    public documentalAnimal() { super(); }
    public documentalAnimal(String id,String titulo,String genero,int duracionMin,String clasificacion,String formato,int bitrate,String tema,String productor) {
        super();
    }

    @Override public void compartir(String plataforma) { System.out.println("Compartiendo " + titulo + " en " + plataforma); }
    @Override public void valorar(double estrellas) { System.out.println("Documental '"+titulo+"' valorado: "+estrellas+"★"); }
    @Override public void mostrarInfo() { System.out.println("Documental Animal: "+titulo+" - Tema: "+tema); }
    @Override
    public void reproducir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'reproducir'");
    }
}
