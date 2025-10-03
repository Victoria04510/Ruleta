package launcher;

import controlador.SessionController;
import vista.VentanaLogin; // Importa la clase VentanaLogin

public class Launcher {
    // CORREGIDO: Se elimina el parámetro de tipo genérico <VentanaLogin>
    public static void main(String[] args) {

        // Se crea la única instancia del controlador de sesión
        SessionController sessionController = new SessionController();

        // Se inyecta la sesión en la primera vista
        // CORREGIDO: Se usa la clase VentanaLogin y se le inyecta la dependencia
        VentanaLogin ventanaLogin = new VentanaLogin(sessionController);

        // Llama al método correcto para mostrar la ventana
        ventanaLogin.mostrarVentana();
    }
}