package java.INTERFACES.CONCRETAS;

import java.INTERFACES.Valoracion;
import java.util.ArrayList;
import java.util.List;

public class listaReproduccion implements Compartible, Valoracion {
    private String nombre;
    private List<Contenido> items;

    public listaReproduccion() { this.items = new ArrayList<>(); }
    public listaReproduccion(String nombre) { this.nombre = nombre; this.items = new ArrayList<>(); }

    public String getNombre() { return nombre; } public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Contenido> getItems() { return items; } public void addItem(Contenido c) { items.add(c); }

    @Override public void compartir(String plataforma) { System.out.println("Lista '"+nombre+"' compartida en "+plataforma); }
    @Override public void valorar(double estrellas) { System.out.println("Lista '"+nombre+"' valorada: "+estrellas+"★"); }
    @Override
    public void reproducir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'reproducir'");
    }
    @Override
    public void mostrarInfo() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mostrarInfo'");
    }
}
