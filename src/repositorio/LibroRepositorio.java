package repositorio;

import modelo.Libro;
import java.util.ArrayList;
import java.util.List;

public class LibroRepositorio {
    private ArrayList<Libro> baseDatosLibros;
    private Long idLibro = 1L;

    public LibroRepositorio(){
        this.baseDatosLibros = new ArrayList<>();
    }

    public void crearLibro(Libro libro){
        libro.setId(idLibro);
        baseDatosLibros.add(libro);
        idLibro++;
    }

    public Libro buscarPorId(Long id){
        for(Libro y : baseDatosLibros){
            if(y.getId().equals(id)){
                return  y;
            }
        }
        return null;
    }

    public Libro buscarIsbn(String isbn){
        for(Libro y : baseDatosLibros){
            if(y.getIsbn().equals(isbn)){
                return y;
            }
        }
        return null;
    }

    public List<Libro> mostrarLibros(){
           return baseDatosLibros;
    }


    public boolean actualizarLibro(Libro libroNuevo){
        for(Libro y : baseDatosLibros){
            if(y.getIsbn().equals(libroNuevo.getIsbn())){
               y.setTitulo(libroNuevo.getTitulo());
                y.setAutor(libroNuevo.getAutor());
                y.setEditorial(libroNuevo.getEditorial());
               return true;
            }
        }
        return false;
    }

    public boolean eliminarLibro(String isbn){
        for(Libro y : baseDatosLibros) {
            if (y.getIsbn().equals(isbn)) {
                baseDatosLibros.remove(y);
                return true;
            }
        }
        return false;
    }





}
