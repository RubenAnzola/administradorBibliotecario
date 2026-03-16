package dialogo;

import controlador.LibroControlador;
import modelo.Libro;
import java.util.List;
import java.util.Scanner;

public class LibroDialogo {
    private Scanner scanner;
    private LibroControlador controlador;


    public LibroDialogo(LibroControlador controlador, Scanner scannerGlobal) {
        this.scanner =scannerGlobal;
        this.controlador = controlador;
    }


    public void mostrarSubMenuLibros() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n======= MENÚ  =======");
            System.out.println("1. Registrar nuevo libro");
            System.out.println("2. Consultar libro por Isbn");
            System.out.println("3. Consultar todos los libros disponibles");
            System.out.println("4. Actualizar Libro");
            System.out.println("5. Eliminar un libro");
            System.out.println("6. Volver atras");
            System.out.print("Elige una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    opcionRegistrarLibro();
                    break;
                case 2:
                    opcionBuscarLibro();
                    break;
                case 3:
                    opcionBuscarTodosLibros();
                    break;
                case 4:
                    actualizarLibro();
                case 5:
                    opcionEliminarLibro();
                    break;
                case 6:
                    salir = true;
                default:
                    System.out.println("❌ Opción inválida. Intenta de nuevo.");
            }
        }
    }



    private void opcionRegistrarLibro() {
        System.out.println("\n--- REGISTRO DE LIBRO ---");
        System.out.print("Ingrese el ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Ingrese el Nombre del Autor: ");
        String autor = scanner.nextLine();
        System.out.print("Ingrese el Titulo: ");
        String titulo = scanner.nextLine();
        System.out.print("Ingrese el nombre de la Editorial: ");
        String nombreEditorial = scanner.nextLine();

        controlador.registrarLibro(isbn,autor, titulo, nombreEditorial);
    }

    private void opcionBuscarLibro() {
        System.out.println("\n--- BUSAR LIBRO POR ISBN ---");
        System.out.print("Ingrese el ISBN: ");
        String isbn = scanner.nextLine();

        Libro libroEncontrado = controlador.buscarLibroIsbn(isbn);

        if (libroEncontrado != null) {
            System.out.println("\n✅ ¡Libro Encontrado!");
            System.out.println("-------------------------");
            System.out.println("ISBN: " + libroEncontrado.getIsbn());
            System.out.println("Título: " + libroEncontrado.getTitulo());
            System.out.println("Nombre del Autor: " + libroEncontrado.getAutor());
        } else {
            System.out.println("❌ Error: No se encontró ningún libro con el ISBN " + isbn);
        }
    }

    private void opcionBuscarTodosLibros() {
        System.out.println("\n--- Los Libros Disponibles Son: ---");

        List<Libro> libros = controlador.mostrarLibros();

        if (libros.isEmpty()) {
            System.out.println("\n¡La biblioteca está vacía. ¡Registra un libro primero!");
        } else {
            for(Libro y : libros){
                System.out.println(" ISBN: " + y.getIsbn() + " | Título: " + y.getTitulo() + " | Autor: " + y.getAutor());
            }
        }
    }

    private void actualizarLibro(){
        System.out.println("\n--- Ingrese el ISBN del Libro a Actualizar: ---");
        String isbn = scanner.nextLine();
        Libro libroEncontrado = controlador.buscarLibroIsbn(isbn);
        if (libroEncontrado != null) {
            System.out.println("El libro encontrado es : " + libroEncontrado.getTitulo());
            System.out.println("¿Que dato desea modificar?");
            System.out.println("1. Actualizar titulo ");
            System.out.println("2. Autor");
            System.out.println("3. Editorial");
            System.out.println("4. Cancelar");
            System.out.println("Elija una opcion");

            int opcion = scanner.nextInt();
            scanner.nextLine();
                switch (opcion){
                    case 1:
                        System.out.println("El titulo actual es " + libroEncontrado.getTitulo());
                        System.out.println("Ingrese el nuevo titulo :");
                        String nuevoTitulo = scanner.nextLine();
                        libroEncontrado.setTitulo(nuevoTitulo);
                        boolean exitoTitulo = controlador.actualizarLibro(libroEncontrado);
                        if (exitoTitulo){
                            System.out.println(" Libro actualizado con exito el nuevo nombre es : " + libroEncontrado.getTitulo() );
                            break;
                    }
                    case 2:
                        System.out.println("El autor actual es " + libroEncontrado.getAutor());
                        System.out.println("Ingrese el Id del autor : ");
                        Long idAutor = scanner.nextLong();
                        scanner.nextLine();
                        libroEncontrado.setId(idAutor);
                        boolean exitoAutor = controlador.actualizarLibro(libroEncontrado);
                        if(exitoAutor){
                            System.out.println("El autor ha sido actualizado con exito" + libroEncontrado.getAutor());
                            break;
                        }
                        else {
                            System.out.println(" Error: No se encontró ningún Autor con el id  " + idAutor);
                }
            }
        }
    }

    private void opcionEliminarLibro() {
        System.out.println("\n--- ELIMINAR LIBRO ---");
        System.out.print("Ingrese el ISBN del libro a eliminar: ");
        String isbn = scanner.nextLine();

        boolean exito = controlador.eliminarLibro(isbn);

        if (exito) {
            System.out.println(" Libro eliminado con éxito de la base de datos.");
        } else {
            System.out.println(" Error: No se encontró ningún libro con el ISBN " + isbn);
        }
    }
}