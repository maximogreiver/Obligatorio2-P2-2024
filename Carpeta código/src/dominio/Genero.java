
package dominio;

import java.io.Serializable;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class Genero implements Serializable{
    //Atributos
    private String nombreGenero;
    private String descripcion;

    //Gets y sets
    public String getNombreGenero() {
        return nombreGenero;
    }

    public void setNombreGenero(String nombreGenero) {
        this.nombreGenero = nombreGenero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    //Constructor
    public Genero(String nombre, String descripcion){
        this.setNombreGenero(nombre);
        this.setDescripcion(descripcion);
    }

    @Override
    public String toString() {
        return  (nombreGenero + " - " + descripcion );
    }

    @Override
    public boolean equals(Object obj){
        return this.getNombreGenero().equalsIgnoreCase(((Genero)obj).getNombreGenero() ) ;
    }
}
