package launcher;

import controlador.SessionController;
import vista.VentanaLogin;

public class Launcher {
    public static void main(String[] args) {
        // Se crea la única instancia del controlador de sesión
        SessionController sessionController = new SessionController();

        // Se inyecta la sesión en la primera vista
        VentanaLogin ventanaLogin = new VentanaLogin(sessionController);
        ventanaLogin.mostrarVentana();
    }
}