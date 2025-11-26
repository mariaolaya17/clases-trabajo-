package java.INTERFACES.CONCRETAS.ABSTRACTAS;

public abstract class contenido {
    protected String id;
    protected String titulo;
    protected String genero;
    protected int duracionMin;
    protected String clasificacion;

    public contenido() {}
    public contenido(String id, String titulo, String genero, int duracionMin, String clasificacion) {
        this.id = id; this.titulo = titulo; this.genero = genero; this.duracionMin = duracionMin; this.clasificacion = clasificacion;
    }

    public String getId() { return id; } public void setId(String id) { this.id = id; }
    public String getTitulo() { return titulo; } public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getGenero() { return genero; } public void setGenero(String genero) { this.genero = genero; }
    public int getDuracionMin() { return duracionMin; } public void setDuracionMin(int duracionMin) { this.duracionMin = duracionMin; }
    public String getClasificacion() { return clasificacion; } public void setClasificacion(String clasificacion) { this.clasificacion = clasificacion; }

    public abstract void reproducir();
    public abstract void mostrarInfo();

    public void finalizar() { System.out.println("Contenido '"+titulo+"' finalizado."); }
}
