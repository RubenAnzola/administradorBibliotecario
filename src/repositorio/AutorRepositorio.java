package repositorio;
import modelo.Autor;


import javax.swing.undo.AbstractUndoableEdit;
import java.util.ArrayList;
import java.util.List;

public class AutorRepositorio {

    private ArrayList<Autor> baseDatosAutores;
    private Long idAutor = 1L;

    public AutorRepositorio(){
        this.baseDatosAutores = new ArrayList<>();
    }


    public boolean crearAutor(Autor autor){
        autor.setId(idAutor);
        idAutor++;
        baseDatosAutores.add(autor);
        return true;
    }

    public Autor buscarPorID(Long idAutor){
        for(Autor y : baseDatosAutores){
            if(y.getId().equals(idAutor)){
                return y;
            }
        }
        return null;
    }

    public Autor buscarPorNombre(String nombreAutor){
        for (Autor y : baseDatosAutores){
            if(y.getNombre().equals(nombreAutor)){
                return y;
            }
        }
        return null;
    }

    public List<Autor> mostrarAutores(){
        return baseDatosAutores;
    }

}
