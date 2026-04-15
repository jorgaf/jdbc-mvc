package ec.edu.utpl.carreras.computacion.proava.view;

import java.util.Scanner;

public class VistaConsola {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n--- CRUD Registrar ---");
        System.out.println("1. Listar");
        System.out.println("2. Insertar");
        System.out.println("3. Actualizar");
        System.out.println("4. Borrar");
        System.out.println("9. Salir");
        System.out.print("Opción: ");
        return scanner.nextInt();
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public String leerDatos(String campo) {
        System.out.println("Ingrese " + campo);
        return scanner.next();
    }
}
