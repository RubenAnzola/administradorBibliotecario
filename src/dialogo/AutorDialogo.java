package dialogo;

import controlador.AutorControlador;
import modelo.Autor;


import java.util.List;
import java.util.Scanner;

public class AutorDialogo {

    private Scanner scanner;
    private AutorControlador controlador;


    //Constructor:
    public AutorDialogo(AutorControlador controlador, Scanner scanner)  {
        this.scanner = scanner;
        this.controlador = controlador;
    }


    public void mostrarSubMenuAutores() {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n======= GESTION DE AUTORES  =======");
            System.out.println("1. Crear Nuevo Autor ");
            System.out.println("2. Buscar Autores Por Nombre  ");
            System.out.println("3. Mostrar Todos Los Autores Disponibles En La Biblioteca  ");

            int opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    crearAutor();
                    break;
                case 2:
                    buscarAutor();
                    break;
                case 3:
                    mostrarTodos();
                    break;
                case 4:
                    salir = true;
                default:
                    System.out.println("Ingrese una opcion correcta");
            }
        }
    }

    public void crearAutor(){
        System.out.println("\n======= CREAR NUEVO AUTOR  =======");
        System.out.println("Ingrese el Nombre del Autor : ");
        String nombre = scanner.nextLine();
        controlador.registrarAutor(nombre);
        System.out.println("Autor creado con exito");
    }

    public void buscarAutor(){
        System.out.println("\n======= BUSCAR AUTORES POR NOMBRE  =======");
        System.out.println("\n======= Ingrese el Id del que desee buscar  =======");
        Long idAutor = scanner.nextLong();
        scanner.nextLine();
        Autor autorEncontrado = controlador.buscarAutor(idAutor);
        if (idAutor.equals(autorEncontrado.getId())){
            System.out.println("El Id Corresponde al del Autor  :" + autorEncontrado.getNombre());
        }else{
            System.out.println("ERROR: autor no encontrado en la Base de datos");
        }
    }

    public void mostrarTodos(){
        System.out.println("\n======= AUTORES DISPONIBLES  =======");
        List<Autor> autores = controlador.obtenerTodos();
        if(autores.isEmpty()){
            System.out.println("No se encuentran autores registrados actualmente");
        }else{
            for (Autor y : autores){
                System.out.println("autores disponibles: " + y.getNombre() + " " + y.getId());
            }
        }
    }

}