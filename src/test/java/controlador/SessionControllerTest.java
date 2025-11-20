package controlador;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SessionControllerTest {

    private SessionController sessionController;

    @BeforeEach
    void setUp() {
        sessionController = new SessionController();
    }

    @Test
    void iniciarSesionConUsuarioNoRegistrado() {
        boolean resultado = sessionController.iniciarSesion("usuarioFantasma", "123");
        assertFalse(resultado, "No debe permitir login de usuario inexistente");
        assertNull(sessionController.getUsuarioActual());
    }

    @Test
    void registrarUsuarioConUsernameNuloLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> {
            sessionController.registrarUsuario(null, "123", "Nombre");
        }, "Debe rechazar username null");
    }

    @Test
    void registrarUsuarioValido() {
        String uniqueUser = "user" + System.currentTimeMillis();
        boolean resultado = sessionController.registrarUsuario(uniqueUser, "pass", "Nombre");
        assertTrue(resultado, "El registro válido debe retornar true");
        boolean login = sessionController.iniciarSesion(uniqueUser, "pass");
        assertTrue(login);
    }
}