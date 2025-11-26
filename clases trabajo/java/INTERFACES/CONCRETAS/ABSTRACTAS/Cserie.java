package java.INTERFACES.CONCRETAS.ABSTRACTAS;

public abstract class Cserie extends multimedia {
    protected int temporadas;
    private String titulo;

    public Cserie() { super(); }
    public Cserie(String id,String titulo,String genero,int duracionMin,String clasificacion,String formato,int bitrate,int temporadas) {
        super(id,titulo,genero,duracionMin,clasificacion,formato,bitrate);
        this.temporadas = temporadas;
    }

    public int getTemporadas() { return temporadas; } public void setTemporadas(int temporadas) { this.temporadas = temporadas; }

    @Override public void reproducir() { System.out.println("Reproduciendo serie: "+titulo); }
}
