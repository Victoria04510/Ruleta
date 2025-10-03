package controlador;

import modelo.Ruleta;
import modelo.Resultado;
import modelo.TipoApuesta;

// Ya no necesitamos importar List ni ArrayList, ya que el historial se mueve a Usuario.
// import java.util.ArrayList;
// import java.util.List;

public class RuletaController {

    private final Ruleta ruleta;
    private final SessionController sessionController;
    // ELIMINADO: Se quita la lista temporal del controlador
    // private final List<Resultado> historialRondas;

    // CONSTRUCTOR
    public RuletaController(SessionController sessionController) {
        this.sessionController = sessionController;
        this.ruleta = new Ruleta();
        // ELIMINADO: Ya no se inicializa la lista
        // this.historialRondas = new ArrayList<>();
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

        // CAMBIO CLAVE: El controlador DELEGA el almacenamiento al objeto Usuario
        sessionController.getUsuarioActual().agregarResultado(resultado);

        // ELIMINADO: Ya no se usa la lista temporal
        // historialRondas.add(resultado);

        return resultado;
    }

    // El método obtenerEstadisticas() ya no es funcional en esta clase
    // porque los datos fueron movidos al Modelo/Usuario.
    // Lo dejamos como un placeholder o lo eliminaríamos por completo,
    // pero se debería adaptar para usar el historial del Usuario.
    public String obtenerEstadisticas() {
        // En un futuro, este método usaría:
        // List<Resultado> historial = sessionController.getUsuarioActual().getHistorial();
        // para calcular las estadísticas.
        return "Las estadísticas se obtendrán ahora directamente del historial del usuario.";
    }
}