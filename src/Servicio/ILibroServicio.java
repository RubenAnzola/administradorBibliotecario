package Servicio;

import modelo.Libro;
import java.util.List;


public interface ILibroServicio {

    Libro buscarPorId(Long id);
    Libro buscarIsbn(String isbn);
    boolean eliminarLibro(String isbn);
    List<Libro> mostrarLibros();
    void registrarNuevoLibro(String isbn,String autor, String titulo, String nombreEditorial);
    boolean actualizarLibro(Libro libro);

}
