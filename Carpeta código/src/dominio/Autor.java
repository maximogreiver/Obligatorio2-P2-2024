
package dominio;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class Autor implements Serializable{
    
    //Atributos
    private String nombre;
    private String nacionalidad;
    private ArrayList<Genero> generos;

    //Gets y sets
    public String getNombreAutor() {
        return nombre;
    }

    public void setNombreAutor(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public ArrayList<Genero> getListaGeneros() {
        return generos;
    }

    public void setListaGeneros(ArrayList<Genero> generos) {
        this.generos = generos;
    }

    //Constructor
    public Autor(String nombre, String nacionalidad, ArrayList<Genero> generos) {
        this.setNombreAutor(nombre);
        this.setNacionalidad(nacionalidad);
        this.setListaGeneros(generos);
    }

    @Override
    public String toString() {
        return this.nombre + " - " + this.nacionalidad ;
    }
    
    @Override
    public boolean equals(Object obj){
        return this.getNombreAutor().equalsIgnoreCase(((Autor)obj).getNombreAutor() ) ;
    }
}
