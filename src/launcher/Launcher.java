package launcher;

import controlador.SessionController;
import vista.VentanaLogin;

public class Launcher {

    public static void main(String[] args) {
        SessionController sessionController = new SessionController();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("--- LOG: Shutdown hook activado. Guardando usuarios...");
            sessionController.guardarUsuarios();
        }));
        VentanaLogin ventanaLogin = new VentanaLogin(sessionController);
        ventanaLogin.mostrarVentana();
    }
}