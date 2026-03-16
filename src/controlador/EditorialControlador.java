package controlador;


import modelo.Editorial;
import Servicio.IEditorialServicio;


import java.util.List;

public class EditorialControlador {

    private IEditorialServicio servicio;

    public EditorialControlador(IEditorialServicio editorialServicio) {
        this.servicio = editorialServicio;
    }


    public void registrarNuevoEditorial(String nombre){ this.servicio.registrarNuevoEditorial(nombre);}

    public Editorial buscarPorId(Long id) {
        return this.servicio.buscarPorId(id);
    }

    public Editorial buscarNombre(String nombre){ return this.servicio.buscarNombre(nombre);}

    public List<Editorial> mostrarEditoriales(){return this.servicio.mostrarEditoriales();};

    public boolean eliminarEditorial(Long id){ return this.servicio.eliminarEditorial(id);};

    public boolean actualizarEditorial(Editorial editorial){ return this.servicio.actualizarEditorial(editorial);};





}
