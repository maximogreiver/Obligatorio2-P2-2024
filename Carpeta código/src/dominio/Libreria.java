package dominio;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

/**
 * @author Maximo Greiver (290017) y Agustin Fraygola (291184)
 */

public class Libreria extends Observable implements Serializable {
    //Atributos
    private ArrayList<Libro> libros;
    private ArrayList<Editorial> editoriales;
    private ArrayList<Autor> autores;
    private ArrayList<Genero> generos;
    private ArrayList<Venta> ventas;

    //Gets y sets
    public ArrayList<Libro> getListaLibros() {
        Collections.sort(this.libros);
        return libros;
    }

    public void setListaLibros(ArrayList<Libro> libros) {
        this.libros = libros;
        this.setChanged();
        this.notifyObservers();
    }

    public ArrayList<Venta> getListaVentas() {
        return ventas;
    }

    public void setListaVentas(ArrayList<Venta> ventas) {
        this.ventas = ventas;
        this.setChanged();
        this.notifyObservers();
    }

    public ArrayList<Editorial> getListaEditoriales() {
        return editoriales;
    }

    public void setListaEditoriales(ArrayList<Editorial> editoriales) {
        this.editoriales = editoriales;
        this.setChanged();
        this.notifyObservers();
    }

    public ArrayList<Autor> getListaAutores() {
        return autores;
    }

    public void setListaAutores(ArrayList<Autor> autores) {
        this.autores = autores;
        this.setChanged();
        this.notifyObservers();
    }

    public ArrayList<Genero> getListaGeneros() {
        return generos;
    }

    public void setListaGeneros(ArrayList<Genero> generos) {
        this.generos = generos;
        this.setChanged();
        this.notifyObservers();
    }

    //Constructor
    public Libreria() {
        this.setListaAutores(new ArrayList<Autor>());
        this.setListaGeneros(new ArrayList<Genero>());
        this.setListaLibros(new ArrayList<Libro>());
        this.setListaEditoriales(new ArrayList<Editorial>());
        this.setListaVentas(new ArrayList<Venta>());

    }

    //Recibe Genero y lo registra en la lista de géneros de la librería
    public boolean registrarGenero(Genero nuevoGenero) {
        boolean seRegistro = true;
        if (this.getListaGeneros().contains(nuevoGenero)) {
            seRegistro = false;
        } else {
            this.getListaGeneros().add(nuevoGenero);
            this.setChanged();
            this.notifyObservers();
        }
        
        return seRegistro;
    }

    //Recibe Editorial y lo registra en la lista de editoriales de la librería
    public boolean registrarEditorial(Editorial nuevaEditorial) {
        boolean seRegistro = true;
        if (this.getListaEditoriales().contains(nuevaEditorial)) {
            seRegistro = false;
        } else {
            this.getListaEditoriales().add(nuevaEditorial);
            this.setChanged();
            this.notifyObservers();
        }
        return seRegistro;
    }

    //Recibe Autor y lo registra en la lista de autores de la librería
    public boolean registrarAutor(Autor nuevoAutor) {
        boolean seRegistro = true;
        if (this.getListaAutores().contains(nuevoAutor)) {
            seRegistro = false;
        } else {
            this.getListaAutores().add(nuevoAutor);
            this.setChanged();
            this.notifyObservers();
        }
        return seRegistro;
    }

    //Recibe Libro y lo registra en la lista de libros de la librería, además actualiza la dirección de la foto de portada del libro ingresado
    public boolean registrarLibro(Libro nuevoLibro) {
        boolean seRegistro = true;
        if (this.getListaLibros().contains(nuevoLibro)) {
            seRegistro = false;
        } else {
            if (!nuevoLibro.getFoto().equals("Sin foto")) {
                String nuevaRuta = this.guardarImagen(nuevoLibro.getFoto(), nuevoLibro.getIsbn());
                nuevoLibro.setFoto(nuevaRuta);
            }
            this.getListaLibros().add(nuevoLibro);
            this.setChanged();
            this.notifyObservers();
        }
        return seRegistro;
    }

    //Recibe una venta, limpia los libros con cero ejemplares pedidos y cierra el pedido. Además avisa a la ventana si faltó stock en una venta. Por último, modifica el número de factura
    public boolean[] registrarVenta(Venta venta) {
        boolean[] avisar = {false, false};
        if (venta.cerrarPedido()) {
            avisar[0] = true;
        }

        venta.limpiarCeros();
        if (venta.pedidoVacio()) {
            venta.vaciarPedido();
            avisar[1] = true;
        } else {
            Venta.aumentarContador();
            this.getListaVentas().add(venta);
            this.setChanged();
            this.notifyObservers();
        }

        return avisar;
    }

    //Recorre la lista de libros de un pedido y devuelve un libro según su titulo
    public Libro buscarLibroPorTitulo(String titulo, HashMap<Libro, Integer> miPedido) {
        Libro libroEncontrado = null;
        for (Libro libro : miPedido.keySet()) {
            if (titulo.equals(libro.getTitulo())) {
                libroEncontrado = libro;
            }
        }
        return libroEncontrado;
    }

    //Recorre la lista de libros de la librería y devuelve un libro según su isbn
    public Libro buscarLibroPorIsbn(String isbn) {
        Libro libroEncontrado = null;
        for (Libro libro : this.getListaLibros()) {
            if (isbn.equals(libro.getIsbn())) {
                libroEncontrado = libro;
            }
        }
        return libroEncontrado;
    }

    //Recorre la lista de ventas de la librería y devuelve una venta según su número de factura
    public Venta buscarVentaPorFactura(int factura) {
        Venta ventaEncontrada = null;
        for (Venta venta : this.getListaVentas()) {
            if (factura == venta.getNroFactura()) {
                ventaEncontrada = venta;
            }
        }
        return ventaEncontrada;
    }

    //Elimina una venta de la lista de ventas de la librería
    public void eliminarVenta(Venta unaVenta) {
        this.getListaVentas().remove(unaVenta);
        this.setChanged();
        this.notifyObservers();
    }

    //Devuelve la cantidad de ventas realizadas
    public int cantidadDeVentasRealizadas() {
        return Venta.getContadorVentas() - 1;
    }

    //Según tres posibles parámetros (Genero, Editorial y Autor), devuelve los libros coindicentes
    public ArrayList<Libro> buscarLibros(String genero, String titulo, String autor) {

        ArrayList<Libro> librosEncontrados = new ArrayList<>();

        for (Libro libro : this.getListaLibros()) {

            boolean coincideGenero = genero.isEmpty() || libro.getGenero().getNombreGenero().toLowerCase().contains(genero.toLowerCase());
            boolean coincideTitulo = titulo.isEmpty() || libro.getTitulo().toLowerCase().contains(titulo.toLowerCase());
            boolean coincideAutor = autor.isEmpty() || libro.getAutor().getNombreAutor().toLowerCase().contains(autor.toLowerCase());

            if (coincideGenero && coincideTitulo && coincideAutor) {
                librosEncontrados.add(libro);
            }
        }
        return librosEncontrados;
    }

    //Recibe la ubicación de una imagen con un nombre según su isbn y la guarda en la carpeta imágenes del programa (Si no existe, la crea)
    public String guardarImagen(String rutaOrigen, String isbn) {
        String carpetaDestino = ".." + File.separator + "Carpeta código" + File.separator + "src" + File.separator + "prueba" + File.separator + "imagenes" + File.separator;
        String nuevaFoto = "Sin foto";

        try {

            Path carpetaPath = Paths.get(carpetaDestino);
            if (!Files.exists(carpetaPath)) {
                Files.createDirectories(carpetaPath);
            }

            File archivoOrigen = new File(rutaOrigen);
            String extensionArchivo = archivoOrigen.getName().substring(archivoOrigen.getName().lastIndexOf('.'));
            String nombreArchivo = isbn + extensionArchivo;

            Path rutaDestino = Paths.get(carpetaDestino + nombreArchivo);

            Files.copy(archivoOrigen.toPath(), rutaDestino);

            nuevaFoto = carpetaDestino + nombreArchivo;

        } catch (IOException e) {
            e.printStackTrace();
        }
        return nuevaFoto;
    }

    //Guarda los últimos datos
    public void guardarUltimosDatos(String archivo) {
        try (
            FileOutputStream f1 = new FileOutputStream(archivo);
            BufferedOutputStream b1 = new BufferedOutputStream(f1);
            ObjectOutputStream out = new ObjectOutputStream(b1);) {
            
            out.writeObject(this.getListaAutores());
            out.writeObject(this.getListaEditoriales());
            out.writeObject(this.getListaGeneros());
            out.writeObject(this.getListaLibros());
            out.writeObject(this.getListaVentas());
            out.writeObject(Venta.getContadorVentas());
        } catch (NotSerializableException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    //Carga los últimos datos
    public void cargarUltimosDatos(String archivo) {
        try (
            FileInputStream f1 = new FileInputStream(archivo);
            BufferedInputStream b1 = new BufferedInputStream(f1);
            ObjectInputStream in = new ObjectInputStream(b1);) {

            this.setListaAutores((ArrayList<Autor>) in.readObject());
            this.setListaEditoriales((ArrayList<Editorial>) in.readObject());
            this.setListaGeneros((ArrayList<Genero>) in.readObject());
            this.setListaLibros((ArrayList<Libro>) in.readObject());
            this.setListaVentas((ArrayList<Venta>) in.readObject());
            Venta.setContadorVentas((Integer) in.readObject());

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    //Al iniciar un programa con datos nuevos, si existe, borra la carpeta imágenes
    public void borrarCarpeta(File directorio) {
        if(directorio.isDirectory() && (directorio.listFiles().length != 0)){
            for(File archivo : directorio.listFiles()){
                if(archivo.isFile()){
                    archivo.delete();
                }
            }
        }
        directorio.delete();
    }
}
