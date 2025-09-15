
package dominio;

import java.io.Serializable;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class Editorial implements Serializable{
    //Atributos
    private String nombreEditorial;
    private String paisOrigen;

    //Gets y sets
    public String getNombreEditorial() {
        return nombreEditorial;
    }

    public void setNombreEditorial(String unNombreEditorial) {
        this.nombreEditorial = unNombreEditorial;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String unPaisOrigen) {
        this.paisOrigen = unPaisOrigen;
    }

    //Constructor
    public Editorial(String unNombreEditorial,String unPaisOrigen){
        this.setNombreEditorial(unNombreEditorial);
        this.setPaisOrigen(unPaisOrigen);
    }

    @Override
    public String toString() {
        return nombreEditorial + " - " + paisOrigen;
    }
    
    @Override
    public boolean equals(Object obj){
        return this.getNombreEditorial().equalsIgnoreCase(((Editorial)obj).getNombreEditorial() ) ;
    }
}
