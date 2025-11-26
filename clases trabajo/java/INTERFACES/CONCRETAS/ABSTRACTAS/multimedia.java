package java.INTERFACES.CONCRETAS.ABSTRACTAS;

public abstract class multimedia extends contenido {
    protected String formato;
    protected int bitrate;
    private String titulo;

    public multimedia() { super(); }
    public multimedia(String id, String titulo, String genero, int duracionMin, String clasificacion, String formato, int bitrate) {
        super();
        this.formato = formato; this.bitrate = bitrate;
    }

    public String getFormato() { return formato; } public void setFormato(String formato) { this.formato = formato; }
    public int getBitrate() { return bitrate; } public void setBitrate(int bitrate) { this.bitrate = bitrate; }

    @Override public void mostrarInfo() { System.out.println("Multimedia: "+titulo+" ("+formato+")"); }
}
