package dominio;

import java.io.Serializable;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class Libro implements Comparable<Libro>, Serializable {
    //Atributos
    private Editorial editorial;
    private Genero genero;
    private Autor autor;
    private String isbn;
    private String titulo;
    private int precioVenta;
    private int precioCosto;
    private int stock;
    private String foto;

    //Constructor
    public Libro(String isbn, String titulo, int stock, int costo, int venta, Editorial editorial, Genero genero, Autor autor, String foto) {
        this.setIsbn(isbn);
        this.setTitulo(titulo);
        this.setStock(stock);
        this.setPrecioCosto(costo);
        this.setPrecioVenta(venta);
        this.setAutor(autor);
        this.setEditorial(editorial);
        this.setGenero(genero);
        this.setFoto(foto);
    }

    
    //Gets y sets
    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(int precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getPrecioCosto() {
        return precioCosto;
    }

    public void setPrecioCosto(int precioCosto) {
        this.precioCosto = precioCosto;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    //Recibe una cantidad de stock de un libro y la descuenta
    public int descontarStock(int cantidad) {
        int faltan = 0;

        if (cantidad <= this.getStock()) {
            this.setStock(this.getStock() - cantidad);
        } else {
            //Caso en donde pido mas cantidad de la que tengo disponible en stock
            faltan = cantidad - this.getStock();
            this.setStock(0);
        }
        return faltan;
    }

    //Si se anula una venta devuelve el stock vendido
    public void reponerStock(int cantidad) {
        this.setStock(this.getStock() + cantidad);
    }

    @Override
    public String toString() {
        return isbn + " - " + titulo;
    }

    @Override
    public boolean equals(Object obj) {
        return this.getIsbn().equalsIgnoreCase(((Libro) obj).getIsbn());
    }

    //Ordena los libros alfabeticamente segun su titulo
    @Override
    public int compareTo(Libro unLibro) {
        return this.getTitulo().compareToIgnoreCase(unLibro.getTitulo());
    }
}
