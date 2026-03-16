import Servicio.*;
import controlador.*;
import dialogo.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {


        Scanner scannerGlobal = new Scanner(System.in);

        IAutorServicio autorServicio = new AutorServicioImpl();
        IEditorialServicio editorialServicio = new EditorialServicioImpl();
        ILibroServicio libroServicio = new LibroServicioImpl(autorServicio, editorialServicio);

        LibroControlador libroControlador = new LibroControlador(libroServicio);
        AutorControlador autorControlador = new AutorControlador(autorServicio);
        EditorialControlador editorialControlador = new EditorialControlador(editorialServicio);

        LibroDialogo libroDialogo = new LibroDialogo(libroControlador, scannerGlobal);
        AutorDialogo autorDialogo = new AutorDialogo(autorControlador, scannerGlobal);
        EditorialDialogo editorialDialogo = new EditorialDialogo(editorialControlador, scannerGlobal);

        MenuPrincipalDialogo menuPrincipal = new MenuPrincipalDialogo(
                libroDialogo,
                autorDialogo,
                editorialDialogo,
                scannerGlobal
        );

        menuPrincipal.iniciarMenuPrincipal();
    }
}

