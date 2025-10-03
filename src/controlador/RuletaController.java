package controlador;

import modelo.Ruleta;
import modelo.Resultado;
import modelo.TipoApuesta;

import java.util.ArrayList;
import java.util.List;

public class RuletaController {

    private final Ruleta ruleta;
    private final controlador.SessionController sessionController;
    private final List<Resultado> historialRondas;

    // CONSTRUCTOR: Recibe el SessionController
    public RuletaController(controlador.SessionController sessionController) {
        this.sessionController = sessionController;
        this.ruleta = new Ruleta();
        this.historialRondas = new ArrayList<>();
    }

    public Resultado jugarRonda(TipoApuesta tipoApuesta, int monto) throws IllegalArgumentException {

        // 1. Validaciones
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo.");
        }
        if (monto > sessionController.getSaldoActual()) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }

        // 2. Ejecutar Apuesta y Giro
        sessionController.getUsuarioActual().retirar(monto);

        int numeroGanador = ruleta.girar();
        boolean acierto = ruleta.evaluarResultado(numeroGanador, tipoApuesta);

        int ganancia = acierto ? monto : -monto;

        // 3. Acreditación de Ganancia/Pérdida
        if (acierto) {
            sessionController.getUsuarioActual().ganar(monto * 2);
        }

        // 4. Registro del Resultado
        Resultado resultado = new Resultado(numeroGanador, tipoApuesta, monto, acierto, ganancia);
        historialRondas.add(resultado);

        return resultado;
    }

    // Getter para la Vista (Historial/Estadísticas)
    public String obtenerEstadisticas() {
        // ... (el código de las estadísticas es similar al que tenías en JuegoRuleta.java,
        // pero usa la lista de objetos Resultado) ...
        return "Estadísticas basadas en " + historialRondas.size() + " rondas.";
    }
}