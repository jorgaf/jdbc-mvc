package ec.edu.utpl.carreras.computacion.proava.controller;

import ec.edu.utpl.carreras.computacion.proava.model.Registration;
import ec.edu.utpl.carreras.computacion.proava.model.RegistrationDAO;
import ec.edu.utpl.carreras.computacion.proava.view.VistaConsola;

import java.sql.SQLException;
import java.util.List;

public class RegistrationController {
    private RegistrationDAO modelo;
    private VistaConsola vista;

    public RegistrationController(RegistrationDAO modelo, VistaConsola vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1 -> listarRegistrados();
                case 2 -> agregarRegistro();
                case 3 -> actualizarRegistro();
                case 4 -> borrarRegistro();
            }
        }while (opcion != 9);
    }
    private void listarRegistrados() {
        List<Registration> lista = null;
        try {
            lista = modelo.listar();
        } catch (SQLException e) {
            vista.mostrarMensaje("Error: "+ e.getMessage());
        }
        if(lista.isEmpty()) vista.mostrarMensaje("No hay datos.");
        else lista.forEach(e -> vista.mostrarMensaje(e.lastName() + " " + e.firstName() + " (" + e.age() + ")"));
    }
    private void agregarRegistro() {
        String nombre = vista.leerDatos("Nombre");
        String apellido = vista.leerDatos("Apellido");
        String edad = vista.leerDatos("Edad");
        try {
            modelo.insertar(new Registration(0, nombre, apellido, Integer.parseInt(edad)));
            vista.mostrarMensaje("¡Éxito!");
        } catch (Exception e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        }
    }

    private void actualizarRegistro() {
        String id = vista.leerDatos("ID a actualizar");
        String nombre = vista.leerDatos("Nuevo Nombre");
        String apellido = vista.leerDatos("Nuevo Apellido");
        String edad = vista.leerDatos("Nueva Edad");
        try {
            modelo.actualizar(new Registration(Integer.parseInt(id), nombre, apellido, Integer.parseInt(edad)));
            vista.mostrarMensaje("¡Actualización exitosa!");
        } catch (Exception e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        }
    }

    private void borrarRegistro() {
        String id = vista.leerDatos("ID a borrar");
        try {
            modelo.borrar(Integer.parseInt(id));
            vista.mostrarMensaje("¡Registro eliminado!");
        } catch (Exception e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        }
    }

}
