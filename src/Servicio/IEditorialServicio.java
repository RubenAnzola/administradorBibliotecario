package Servicio;

import modelo.Editorial;
import java.util.List;

public interface IEditorialServicio {

    Editorial buscarPorId(Long id);
    Editorial buscarNombre(String nombre);
    boolean eliminarEditorial(Long id);
    List<Editorial> mostrarEditoriales();
    void registrarNuevoEditorial(String nombre);
    boolean actualizarEditorial(Editorial editorial);



}
