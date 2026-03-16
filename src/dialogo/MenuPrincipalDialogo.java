package dialogo;

import java.util.Scanner;

public class MenuPrincipalDialogo {

    private LibroDialogo libroDialogo;
    private AutorDialogo autorDialogo;
    private EditorialDialogo editorialDialogo;
    private Scanner scanner;



    public MenuPrincipalDialogo(LibroDialogo libroDialogo, AutorDialogo autorDialogo, EditorialDialogo editorialDialogo, Scanner scannerGlobal) {
        this.libroDialogo = libroDialogo;
        this.autorDialogo = autorDialogo;
        this.editorialDialogo = editorialDialogo;
        this.scanner = scannerGlobal;

    }

    public void iniciarMenuPrincipal() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n========================================");
            System.out.println("      🏛️  SISTEMA DE BIBLIOTECA  🏛️      ");
            System.out.println("========================================");
            System.out.println("  [ 1 ] 📚 Gestión de Libros");
            System.out.println("  [ 2 ] ✍️  Gestión de Autores");
            System.out.println("  [ 3 ] 🏢 Gestión de Editoriales");
            System.out.println("----------------------------------------");
            System.out.println("  [ 4 ] 🚪 Salir del Sistema");
            System.out.println("========================================");
            System.out.print("👉 Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    libroDialogo.mostrarSubMenuLibros();
                    break;
                case 2:
                    autorDialogo.mostrarSubMenuAutores();
                    break;
                case 3:
                    editorialDialogo.mostrarSubMenuEditorial();
                    break;
                case 4:
                    salir = true;
                    break;
            }
        }
    }
}
