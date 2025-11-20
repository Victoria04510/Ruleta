package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void depositarMontoPositivoAumentaSaldo() {
        Usuario usuario = new Usuario("testUser", "pass", "Test User");
        int saldoInicial = usuario.getSaldo();
        int montoDeposito = 500;
        boolean resultado = usuario.depositar(montoDeposito);
        assertTrue(resultado, "El depósito debería ser exitoso");
        assertEquals(saldoInicial + montoDeposito, usuario.getSaldo(), "El saldo debe aumentar exactamente el monto depositado");
    }

    @Test
    void depositarMontoNegativoEsRechazado() {
        Usuario usuario = new Usuario("testUser", "pass", "Test User");
        int saldoInicial = usuario.getSaldo();
        boolean resultado = usuario.depositar(-100);
        assertFalse(resultado, "El depósito negativo no debe permitirse");
        assertEquals(saldoInicial, usuario.getSaldo(), "El saldo no debe cambiar");
    }
}