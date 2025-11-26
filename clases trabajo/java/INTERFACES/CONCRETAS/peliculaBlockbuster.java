package java.INTERFACES.CONCRETAS;

import java.INTERFACES.Valoracion;

import javax.print.attribute.standard.Media;

public class peliculaBlockbuster extends Media implements Valoracion {
    private String titulo;

    protected peliculaBlockbuster(int value) {
        super(value);
        //TODO Auto-generated constructor stub
    }

    private static int anioEstreno;

    public peliculaBlockbuster() { super(getAnioEstreno()); }
    public peliculaBlockbuster(String id,String titulo,String genero,int duracionMin,String clasificacion,String formato,int bitrate,int anioEstreno) {
        super(duracionMin);
        try {
            peliculaBlockbuster.anioEstreno = anioEstreno;
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static int getAnioEstreno() { return anioEstreno; } public void setAnioEstreno(int a) { peliculaBlockbuster.anioEstreno = a; }

    @Override public void reproducir() { System.out.println("Reproduciendo película: "+titulo); }
    @Override public void mostrarInfo() { System.out.println("Película: "+titulo+" ("+anioEstreno+")"); }

    @Override public void valorar(double estrellas) { System.out.println("Película '"+titulo+"' valorada: "+estrellas+"★"); }
}
