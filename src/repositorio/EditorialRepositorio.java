package repositorio;

import modelo.Editorial;

import java.util.ArrayList;
import java.util.List;

public class EditorialRepositorio {

    ArrayList<Editorial> baseDatosEditorial;
    private Long idEditorial = 1L;


    public EditorialRepositorio(){
        this.baseDatosEditorial = new ArrayList<>();

    }


    public void registrarNuevoEditorial(Editorial nombre) {
        for(Editorial y : baseDatosEditorial){

        }


        nombre.setId(idEditorial);
        baseDatosEditorial.add(nombre);
        idEditorial++;
    }

    public Editorial buscarPorId(Long id){
        for(Editorial y : baseDatosEditorial){
            if(y.getId().equals(id)){
                return  y;
            }
        }
        return null;
    }


    public Editorial buscarNombre(String nombre) {
        for (Editorial y: baseDatosEditorial){
            if(y.getNombre().equals(nombre)){
                return y;
            }
        }
        return null;
    }


    public boolean eliminarEditorial(Long idEditorial) {
        baseDatosEditorial.remove(idEditorial);
        return false;
    }


    public List<Editorial> mostrarEditoriales() {
        return baseDatosEditorial;
    }



    public boolean actualizarEditorial(Editorial editorial) {
        for(Editorial y : baseDatosEditorial){
            if(y.getId().equals(editorial.getId())){
                y.setNombre(editorial.getNombre());
            }
        }
        return false;
    }
}
