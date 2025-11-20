package controlador;

import modelo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RuletaControllerTest {

    private SessionController sessionController;
    private RuletaController ruletaController;

    @BeforeEach
    void setUp() {
        sessionController = new SessionController();
        String user = "testUnit" + System.currentTimeMillis();
        sessionController.registrarUsuario(user, "123", "Tester");
        sessionController.iniciarSesion(user, "123");

        ruletaController = new RuletaController(sessionController);
    }

    @Test
    void jugarConApuestaNulaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> {
            ruletaController.jugarRonda(null);
        }, "Debe lanzar excepción si la apuesta es null");
    }

    @Test
    void jugarConMontoMayorAlSaldoLanzaExcepcion() {
        Usuario usuario = sessionController.getUsuarioActual();
        int saldoActual = usuario.getSaldo();
        ApuestaBase apuestaExcesiva = new ApuestaRojo(saldoActual + 500);

        assertThrows(IllegalArgumentException.class, () -> {
            ruletaController.jugarRonda(apuestaExcesiva);
        }, "Debe lanzar excepción por saldo insuficiente");
    }

    @Test
    void jugarRondaValidaDescuentaSaldo() {
        Usuario usuario = sessionController.getUsuarioActual();
        int saldoInicial = usuario.getSaldo();
        int monto = 100;

        ApuestaBase apuesta = new ApuestaRojo(monto);
        Resultado resultado = ruletaController.jugarRonda(apuesta);
        assertNotNull(resultado);
        assertNotEquals(saldoInicial, usuario.getSaldo(), "El saldo debió cambiar (asumiendo que no quedó exactamente igual por azar en este test simple)");
    }
}