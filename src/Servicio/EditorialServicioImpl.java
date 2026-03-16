package Servicio;

import modelo.Editorial;
import repositorio.EditorialRepositorio;
import java.util.List;

public class EditorialServicioImpl implements IEditorialServicio {

    private EditorialRepositorio baseDatosEditorial;

    public EditorialServicioImpl() {
        this.baseDatosEditorial = new EditorialRepositorio();
    }

    @Override
    public void registrarNuevoEditorial(String nombre) {
    Editorial nuevaEditorial = new Editorial(nombre);
        baseDatosEditorial.registrarNuevoEditorial(nuevaEditorial);
    }


    @Override
    public Editorial buscarPorId(Long id) {
        return baseDatosEditorial.buscarPorId(id);
    }

    @Override
    public Editorial buscarNombre(String nombre) {
        return baseDatosEditorial.buscarNombre(nombre);
    }

    @Override
    public boolean eliminarEditorial(Long id) {
        return baseDatosEditorial.eliminarEditorial(id);
    }

    @Override
    public List<Editorial> mostrarEditoriales() {
        return baseDatosEditorial.mostrarEditoriales();
    }



    @Override
    public boolean actualizarEditorial(Editorial editorial) {
        return baseDatosEditorial.actualizarEditorial(editorial);
    }
}
