package controlador;

import modelo.ApuestaBase; // NUEVO: Importamos la abstracción
import modelo.Ruleta;
import modelo.Resultado;
// Importación de TipoApuesta ELIMINADA

// NOTA: Se asume que el atributo Estadisticas se añadirá aquí por Ingeniería Directa (Round-Trip)

public class RuletaController {

    private final Ruleta ruleta;
    private final SessionController sessionController;
    // La instancia de Estadisticas se añadirá en este nivel de la jerarquía (Controlador)

    // CONSTRUCTOR
    public RuletaController(SessionController sessionController) {
        this.sessionController = sessionController;
        this.ruleta = new Ruleta();
    }

    /**
     * Ejecuta una ronda del juego de ruleta, manejando las validaciones,
     * el giro, la delegación del acierto (Polimorfismo), y el registro del resultado.
     *
     * @param apuesta El objeto de apuesta concreta, referenciado como ApuestaBase.
     * @return El objeto Resultado de la ronda.
     * @throws IllegalArgumentException Si el monto es inválido o el saldo es insuficiente.
     */
    // CAMBIO CLAVE: La firma del método ahora recibe ApuestaBase.
    public Resultado jugarRonda(ApuestaBase apuesta) throws IllegalArgumentException {

        // 1. Validaciones
        int monto = apuesta.getMontoApostado(); // Obtener el monto de la apuesta desde la Abstracción

        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo.");
        }
        if (monto > sessionController.getSaldoActual()) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }

        // 2. Ejecutar Apuesta y Giro
        sessionController.getUsuarioActual().retirar(monto);

        int numeroGanador = ruleta.girar();
        // Obtiene el color para que la Ruleta lo pase al método acierta(numero, color) de la Apuesta.
        String colorGanador = ruleta.colorDe(numeroGanador);

        // DELEGACIÓN POLIMÓRFICA: La Ruleta verifica el acierto, delegando la lógica
        // al objeto ApuestaBase (que en realidad es una subclase concreta).
        boolean acierto = ruleta.verificarAcierto(numeroGanador, colorGanador, apuesta);

        // La ganancia es el doble de lo apostado (monto inicial + ganancia = monto * 2)
        int ganancia = acierto ? monto : -monto;

        // 3. Acreditación de Ganancia/Pérdida
        if (acierto) {
            // Acredita lo apostado (monto) + la ganancia (monto), es decir, monto * 2
            sessionController.getUsuarioActual().ganar(monto * 2);
        }

        // 4. Registro del Resultado (usa la etiqueta String de ApuestaBase)
        Resultado resultado = new Resultado(numeroGanador, apuesta.getEtiqueta(), monto, acierto, ganancia);

        // El controlador DELEGA el almacenamiento al objeto Usuario
        sessionController.getUsuarioActual().agregarResultado(resultado);

        return resultado;
    }

    // El método obtenerEstadisticas() necesita ser adaptado.
    // En lugar de devolver un String estático, devolverá un reporte completo (por ejemplo, un Map o un objeto).
    public String obtenerEstadisticas() {
        return "Las estadísticas se obtendrán ahora usando la clase Estadisticas.";
    }
}