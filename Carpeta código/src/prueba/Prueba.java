package prueba;

import dominio.*;
import interfaz.*;
/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class Prueba {
    
    public static void main(String[] args) {
        Libreria libreria = new Libreria();

        VentanaMenu menu = new VentanaMenu(libreria);
        menu.setVisible(true);
        
        
    }
}
