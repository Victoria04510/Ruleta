package launcher;

import controlador.SessionController;
import vista.VentanaLogin;

public class Launcher {

    public static void main(String[] args) {

        // Se crea la única instancia del controlador de sesión
        SessionController sessionController = new SessionController();

        // **NUEVO: Añadir un hook de apagado para guardar los datos**
        // Esto garantiza que la información se guarda al cerrar la aplicación.
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("--- LOG: Shutdown hook activado. Guardando usuarios...");
            sessionController.guardarUsuarios();
        }));

        // Se inyecta la sesión en la primera vista
        VentanaLogin ventanaLogin = new VentanaLogin(sessionController);

        // Llama al método correcto para mostrar la ventana
        ventanaLogin.mostrarVentana();
    }
}