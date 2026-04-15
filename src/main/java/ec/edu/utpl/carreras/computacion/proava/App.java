package ec.edu.utpl.carreras.computacion.proava;

import ec.edu.utpl.carreras.computacion.proava.controller.RegistrationController;
import ec.edu.utpl.carreras.computacion.proava.model.RegistrationDAO;
import ec.edu.utpl.carreras.computacion.proava.view.VistaConsola;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        RegistrationDAO modelo = new RegistrationDAO();
        VistaConsola vista = new VistaConsola();
        RegistrationController controlador = new RegistrationController(modelo, vista);

        controlador.iniciar();

    }
}
