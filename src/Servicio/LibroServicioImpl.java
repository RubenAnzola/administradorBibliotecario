package Servicio;

import modelo.Autor;
import modelo.Editorial;
import modelo.Libro;
import repositorio.LibroRepositorio;
import java.util.List;


public class LibroServicioImpl implements ILibroServicio{

   private LibroRepositorio baseDatosLibro;
   private IAutorServicio autorServicio;
   private IEditorialServicio editorialServicio;


    public LibroServicioImpl( IAutorServicio autorServicio, IEditorialServicio editorialServicio) {
        this.baseDatosLibro = new LibroRepositorio();
        this.autorServicio = autorServicio;
        this.editorialServicio = editorialServicio;
    }

    @Override
    public Libro buscarPorId(Long id) {
        return baseDatosLibro.buscarPorId(id);
    }

    @Override
    public Libro buscarIsbn(String isbn) {
        return baseDatosLibro.buscarIsbn(isbn);
    }

    @Override
    public boolean eliminarLibro(String isbn) {
        return baseDatosLibro.eliminarLibro(isbn);
    }

    @Override
    public List<Libro> mostrarLibros() {
        return baseDatosLibro.mostrarLibros();
    }


    @Override
    public void registrarNuevoLibro(String isbn, String autor, String titulo, String nombreEditorial) {
        Autor autorEncontrado = this.autorServicio.buscarPorNombre(autor);
        Editorial editorialEncontrada = this.editorialServicio.buscarNombre(nombreEditorial);
        Libro nuevoLibro = new Libro(isbn, autorEncontrado ,titulo, editorialEncontrada);
        baseDatosLibro.crearLibro(nuevoLibro);
    }

    @Override
    public boolean actualizarLibro(Libro libro) {
       return baseDatosLibro.actualizarLibro(libro);
    }
}
