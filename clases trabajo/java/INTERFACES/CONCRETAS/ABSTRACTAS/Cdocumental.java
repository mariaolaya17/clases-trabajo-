package java.INTERFACES.CONCRETAS.ABSTRACTAS;

public abstract class Cdocumental extends multimedia {
    protected String tema;
    protected String productor;
    private String titulo;

    public Cdocumental() { super(); }
    public Cdocumental(String id,String titulo,String genero,int duracionMin,String clasificacion,String formato,int bitrate,String tema,String productor) {
        super(id,titulo,genero,duracionMin,clasificacion,formato,bitrate);
        this.tema = tema; this.productor = productor;
    }

    public String getTema() { return tema; } public void setTema(String tema) { this.tema = tema; }
    public String getProductor() { return productor; } public void setProductor(String productor) { this.productor = productor; }

    @Override public void reproducir() { System.out.println("Reproduciendo documental: "+titulo); }
}
