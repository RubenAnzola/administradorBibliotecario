package controlador;

import Servicio.ILibroServicio;
import modelo.Libro;

import java.util.List;


public class LibroControlador {

    private ILibroServicio servicio;



    public LibroControlador(ILibroServicio servicio) {
        this.servicio = servicio;
    }

    public void registrarLibro(String isbn, String autor, String titulo,String nombreEditorial) {
        this.servicio.registrarNuevoLibro(isbn, autor, titulo, nombreEditorial);
    }

    public boolean eliminarLibro(String isbn) {
        return this.servicio.eliminarLibro(isbn);
    }

    public Libro buscarLibroIsbn(String isbn) {
        return this.servicio.buscarIsbn(isbn);
    }

    public List<Libro> mostrarLibros() {
        return this.servicio.mostrarLibros();
    }

    public boolean actualizarLibro(Libro libro){
        return this.servicio.actualizarLibro(libro);
    }

}
