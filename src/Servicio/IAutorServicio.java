package Servicio;

import modelo.Autor;

import java.util.List;

public interface IAutorServicio {



 void crearAutor(String nombre);

 Autor buscarPorId(Long idAutor);

 Autor buscarPorNombre(String nombre);

 List<Autor> mostrarAutores();



}
