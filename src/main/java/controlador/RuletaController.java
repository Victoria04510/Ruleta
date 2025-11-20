package controlador;

import modelo.ApuestaBase;
import modelo.Ruleta;
import modelo.Resultado;

public class RuletaController {

    private final Ruleta ruleta;
    private final SessionController sessionController;

    public RuletaController(SessionController sessionController) {
        this.sessionController = sessionController;
        this.ruleta = new Ruleta();
    }

    public Resultado jugarRonda(ApuestaBase apuesta) throws IllegalArgumentException {

        if (apuesta == null) {
            throw new IllegalArgumentException("Apuesta requerida: No se puede jugar sin una apuesta válida.");
        }

        int monto = apuesta.getMontoApostado();
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo.");
        }
        if (monto > sessionController.getSaldoActual()) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }

        sessionController.getUsuarioActual().retirar(monto);
        int numeroGanador = ruleta.girar();
        String colorGanador = ruleta.colorDe(numeroGanador);
        boolean acierto = ruleta.verificarAcierto(numeroGanador, colorGanador, apuesta);

        int ganancia = acierto ? monto : -monto;
        if (acierto) {
            sessionController.getUsuarioActual().ganar(monto * 2);
        }

        Resultado resultado = new Resultado(numeroGanador, apuesta.getEtiqueta(), monto, acierto, ganancia);
        sessionController.getUsuarioActual().agregarResultado(resultado);
        return resultado;
    }

    public String obtenerEstadisticas() {
        return "Las estadísticas se obtendrán ahora usando la clase Estadisticas.";
    }
}