package controlador;

import Servicio.IAutorServicio;
import modelo.Autor;
import java.util.List;


public class AutorControlador {

    private IAutorServicio servicio;

    //Metodo
    public AutorControlador(IAutorServicio servicio) {
        this.servicio = servicio;
    }

    public void registrarAutor(String nombre) {
        this.servicio.crearAutor(nombre);
    }


    public Autor buscarAutor(Long idAutor) {
        return this.servicio.buscarPorId(idAutor);
    }

    public List<Autor> obtenerTodos() {
        return this.servicio.mostrarAutores();
    }

}
