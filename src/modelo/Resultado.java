package modelo;

// Clase POJO (Plain Old Java Object) para almacenar un resultado.
// Ahora almacena la apuesta como una 'etiqueta' de String en lugar del enum TipoApuesta.
public class Resultado {

    private final int numeroGanador;
    // CAMBIO CLAVE: Usamos String para almacenar la etiqueta/tipo de la apuesta.
    private final String etiquetaApuesta;
    private final int montoApostado;
    private final boolean acierto;
    private final int ganancia; // Ganancia neta (+monto o -monto)

    /**
     * CONSTRUCTOR con todos los campos
     * @param numeroGanador El número que salió en la ruleta.
     * @param etiquetaApuesta La etiqueta de la apuesta realizada (ej: "ROJO", "PAR").
     * @param montoApostado El monto inicial apostado.
     * @param acierto Indica si la apuesta fue ganadora.
     * @param ganancia La ganancia neta (+monto o -monto).
     */
    public Resultado(int numeroGanador, String etiquetaApuesta, int montoApostado, boolean acierto, int ganancia) {
        this.numeroGanador = numeroGanador;
        this.etiquetaApuesta = etiquetaApuesta;
        this.montoApostado = montoApostado;
        this.acierto = acierto;
        this.ganancia = ganancia;
    }

    // GETTERS

    public int getNumeroGanador() {
        return numeroGanador;
    }

    /**
     * CAMBIO CLAVE: Nuevo getter que devuelve la etiqueta (String) de la apuesta.
     * Reemplaza el antiguo getTipoApuesta().
     */
    public String getEtiquetaApuesta() {
        return etiquetaApuesta;
    }

    public int getMontoApostado() {
        return montoApostado;
    }

    public boolean isAcierto() {
        return acierto;
    }

    public int getGanancia() {
        return ganancia;
    }

    // NOTA: El antiguo método public TipoApuesta getTipoApuesta() ha sido eliminado.
}