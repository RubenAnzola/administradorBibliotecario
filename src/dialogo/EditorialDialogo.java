package dialogo;

import controlador.EditorialControlador;
import modelo.Editorial;
import java.util.List;
import java.util.Scanner;

public class EditorialDialogo {

    private EditorialControlador controlador;
    private Scanner scanner;

    public EditorialDialogo(EditorialControlador controlador, Scanner scanner) {
        this.controlador = controlador;
        this.scanner = scanner;
    }

    public void mostrarSubMenuEditorial() {
        boolean salir = false;

        while (!salir){
            System.out.println("\n ======== GESTIÓN DE EDITORIALES ========" );
            System.out.println("---- Ingrese el número de la opción a realizar ---- ");
            System.out.println("1. Registrar nueva editorial");
            System.out.println("2. Buscar editorial por ID");
            System.out.println("3. Buscar editorial por nombre");
            System.out.println("4. Mostrar todas las editoriales disponibles");
            System.out.println("5. Actualizar una editorial");
            System.out.println("6. Eliminar una editorial");
            System.out.println("0. Regresar al menú principal");
            System.out.print(" Su opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion){
                case 1:
                    registrarNuevaEditorial();
                    break;
                case 2:
                    buscarEditorialPorId();
                    break;
                case 3:
                    buscarEditorialPorNombre();
                    break;
                case 4:
                    mostrarTodasEditoriales();
                    break;
                case 5:
                    actualizarEditorial();
                    break;
                case 6:
                    eliminarUnaEditorial();
                    break;
                case 0:
                    salir= true;
                    break;
                default:
                    System.out.println("Ingrese una opción correcta : ");
            }
        }
    }

    private void registrarNuevaEditorial(){
        System.out.println("\n ==== REGISTRO DE NUEVA EDITORIAL  ====   ");
        System.out.println("Ingrese el Nombre de la Editorial : ");
        String nuevaEditorial = scanner.nextLine();
       controlador.registrarNuevoEditorial(nuevaEditorial);

    }

    private void buscarEditorialPorId(){
        System.out.println("\n ==== BÚSQUEDA DE EDITORIALES POR ID  ====   ");
        System.out.println("Ingrese el ID de la editorial que desea buscar");
        Long id = scanner.nextLong();
        scanner.nextLine();

        Editorial idEncontrado = controlador.buscarPorId(id);

        if (idEncontrado != null) {
                System.out.println("ID : " + idEncontrado.getId());
                System.out.println("Nombre : " + idEncontrado.getNombre());
            }else{
            System.out.println("Error: Editorial no encontrada");
        }
    }

    private void  buscarEditorialPorNombre(){
        System.out.println("Ingrese el nombre de la editorial");
        String nombreEditorial = scanner.nextLine();

        Editorial editorialEncontrada = controlador.buscarNombre(nombreEditorial);

        if(editorialEncontrada != null){
            System.out.println("DATOS DE LA EDITORIAL");
            System.out.println("Nombre de la editorial " + editorialEncontrada.getNombre());
            System.out.println("ID de la editorial : " + editorialEncontrada.getId());
        }else{
            System.out.println("ERROR: No existe registrada en la base de datos.");
        }
    }

    private void mostrarTodasEditoriales(){

        System.out.println("\n ===== EDITORIALES DISPONIBLES :  ");
        List<Editorial> todasEditoriales = controlador.mostrarEditoriales();
        if(todasEditoriales.isEmpty()){
            System.out.println("No hay editoriales Registradas");
        } else {
            for(Editorial y : todasEditoriales){
                System.out.println("ID :" + y.getId() + "| Nombre : " + y.getNombre());
            }
        }
    }

    private void actualizarEditorial(){
        System.out.println("\n ===== ACTUALIZAR EDITORIAL =====  ");
        System.out.println(" Ingrese el ID de la editorial que desea actualizar :");
        Long idActualizar = scanner.nextLong();
        scanner.nextLine();

        Editorial editorialActualizada = controlador.buscarPorId(idActualizar);

        if(editorialActualizada != null ){
            System.out.println("El la editorial encontrada es :" + editorialActualizada.getNombre());
            System.out.println("¿Que datos desea Modificar?");
            System.out.println("1. Nombre");
            System.out.println("2. Dirección (En construcción)");

            int opcion = scanner.nextInt();
            scanner.nextLine();
                switch (opcion){
                    case 1:
                        System.out.println("Edición de nombre de editorial");
                        System.out.println("Ingrese El nuevo nombre :");
                        String nuevoNombre = scanner.nextLine();

                        editorialActualizada.setNombre(nuevoNombre);
                        boolean exito = controlador.actualizarEditorial(editorialActualizada);

                        if(exito){
                            System.out.println("Editorial actualizada con exito!");
                            break;
                        }
                    case 2:
                        break;

                }
            }

    }

    private void eliminarUnaEditorial(){
        System.out.println("\n ==== ELIMINAR EDITORIAL EXISTENTE ");
        System.out.println("Ingrese el ID de la editorial que desea eliminar :");
        Long idEliminar = scanner.nextLong();
        scanner.nextLine();
        boolean exito = controlador.eliminarEditorial(idEliminar);

        if(exito){
            System.out.println("Editorial eliminada con exito!");
        }
        }
    }

