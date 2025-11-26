package java.INTERFACES.CONCRETAS;

import java.INTERFACES.descargable;
import java.INTERFACES.favorito;

public class serieNetflix extends CSerie implements descargable, favorito {
    private String titulo;
    private String temporadas;
    public serieNetflix() { super(); }
    public serieNetflix(String id,String titulo,String genero,int duracionMin,String clasificacion,String formato,int bitrate,int temporadas) {
        super(id,titulo,genero,duracionMin,clasificacion,formato,bitrate,temporadas);
    }

    @Override public void descargar() { System.out.println("Descargando episodio de "+titulo); }
    @Override public void agregarAFavoritos() { System.out.println("'"+titulo+"' agregado a favoritos."); }
    @Override public void mostrarInfo() { System.out.println("Serie: "+titulo+" - "+temporadas+" temporadas."); }
    public void reproducir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'reproducir'");
    }
}
