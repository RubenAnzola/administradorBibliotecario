package Servicio;
import modelo.Autor;
import repositorio.AutorRepositorio;

import java.util.List;

public class AutorServicioImpl implements IAutorServicio{

    private AutorRepositorio baseDatos;

    public AutorServicioImpl() {

        this.baseDatos = new AutorRepositorio();
    }

    @Override
    public void crearAutor(String autor) {
        

        Autor nuevoAutor = new Autor(autor);
     baseDatos.crearAutor(nuevoAutor);

    }

    @Override
    public Autor buscarPorId(Long idAutor) {
        return baseDatos.buscarPorID(idAutor);
    }

    @Override
    public Autor buscarPorNombre(String nombreAutor) { return baseDatos.buscarPorNombre(nombreAutor);}

    @Override
    public List<Autor> mostrarAutores() {
        return baseDatos.mostrarAutores();
    }

}
