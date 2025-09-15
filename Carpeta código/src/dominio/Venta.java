package dominio;

import java.io.Serializable;

import java.util.HashMap;
import java.util.Iterator;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class Venta implements Serializable {

    //Atributos
    private String fecha;
    private String cliente;
    private static int contadorVentas = 1;
    private int nroFactura;
    private HashMap<Libro, Integer> pedido;
    private int totalFactura;

    //Gets y sets
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public static int getContadorVentas() {
        return contadorVentas;
    }

    public static void setContadorVentas(int contadorVentas) {
        Venta.contadorVentas = contadorVentas;
    }

    public HashMap<Libro, Integer> getPedido() {
        return pedido;
    }

    public void setPedido(HashMap<Libro, Integer> pedido) {
        this.pedido = pedido;
    }

    public void vaciarPedido() {
        this.pedido.clear();
    }

    public int getTotalFactura() {
        return totalFactura;
    }

    public void setTotalFactura(int totalFactura) {
        this.totalFactura = totalFactura;
    }

    public int getNroFactura() {
        return nroFactura;
    }

    public void setNroFactura(int nroFactura) {
        this.nroFactura = nroFactura;
    }

    //Constructor sin parámetros
    public Venta() {
        this.setFecha(null);
        this.setCliente("");
        this.setPedido(new HashMap<Libro, Integer>());
        this.setTotalFactura(0);
    }

    //Constructor con parámetros
    public Venta(String fecha, String cliente, HashMap<Libro, Integer> unPedido, int nro) {
        this.setFecha(fecha);
        this.setCliente(cliente);
        this.setPedido(unPedido);
        this.setTotalFactura(0);
        this.setNroFactura(nro);
    }

    //Agrega un libro al pedido de la venta (o verifica si ya esta en el pedido)
    public void agregarLibro(Libro libro) {
        if (this.getPedido().containsKey(libro)) {
            this.getPedido().put(libro, this.getPedido().get(libro) + 1);
        } else {
            this.getPedido().put(libro, 1);
        }
        calcularTotal();
    }

    //Remueve un libro del pedido
    public void removerLibro(Libro libro) {
        if (this.getPedido().containsKey(libro)) {
            int cantidadActual = this.getPedido().get(libro);
            if (cantidadActual > 1) {
                this.getPedido().put(libro, cantidadActual - 1);
            } else {
                this.getPedido().remove(libro);
            }
        }
        calcularTotal();
    }

    //Calcula el precio total de la venta recorriendo el pedido
    private void calcularTotal() {
        this.setTotalFactura(0);
        for (Libro libro : this.getPedido().keySet()) {
            int cantidad = this.getPedido().get(libro);
            this.setTotalFactura(this.getTotalFactura() + libro.getPrecioVenta() * cantidad);
        }
    }

    //Para cada libro del pedido verifica si al descontar stock nos falta cantidad o no, en caso de que falte devuelve un booleano para avisar. Ademas actualiza la cantidad vendida
    public boolean cerrarPedido() {
        boolean faltanLibros = false;
        for (Libro libro : this.getPedido().keySet()) {
            int cantidadPedida = this.getPedido().get(libro);
            int cantidadQueFalta = libro.descontarStock(cantidadPedida);

            if (cantidadQueFalta > 0) {
                faltanLibros = true;
                this.getPedido().put(libro, cantidadPedida - cantidadQueFalta);
            }
        }

        this.calcularTotal();

        return faltanLibros;
    }

    //Aumenta el número de factura
    public static void aumentarContador() {
        Venta.contadorVentas++;
    }

    //Se anula una venta y actualiza el stock a cada libro
    public void anulacionVenta() {
        for (Libro libro : this.getPedido().keySet()) {
            int cantidad = this.getPedido().get(libro);
            libro.reponerStock(cantidad);
        }
    }

    //De un string del tipo (Cantidad-Titulo-Precio) devuelve el titulo
    public String obtenerTitulo(String libro) {
        String retorno = "";
        int primerGuion = libro.indexOf('-');
        int segundoGuion = libro.indexOf('-', primerGuion + 1);

        if (primerGuion != -1 && segundoGuion != -1) {
            retorno = libro.substring(primerGuion + 1, segundoGuion).trim();
        } else {
            retorno = "Formato incorrecto";
        }
        return retorno;
    }

    //Elimina del pedido los libros con cero ejemplares vendidos
    public void limpiarCeros() {
        Iterator<Libro> it = this.getPedido().keySet().iterator();

        while (it.hasNext()) {
            Libro l = it.next();
            if (this.getPedido().get(l) == 0) {
                it.remove();
            }
        }
    }

    //Verifica si un pedido esta vacío
    public boolean pedidoVacio() {
        return this.getPedido().isEmpty();
    }

    @Override
    public String toString() {
        return fecha + " - " + cliente + " - " + pedido + " - " + totalFactura + "$  - " + nroFactura;
    }
}
