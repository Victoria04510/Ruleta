package modelo;

// Clase POJO (Plain Old Java Object) para almacenar un resultado.
public class Resultado {

    private final int numeroGanador;
    private final TipoApuesta tipoApuesta;
    private final int montoApostado;
    private final boolean acierto;
    private final int ganancia; // Ganancia neta (+monto o -monto)

    // CONSTRUCTOR con todos los campos
    public Resultado(int numeroGanador, modelo.TipoApuesta tipoApuesta, int montoApostado, boolean acierto, int ganancia) {
        this.numeroGanador = numeroGanador;
        this.tipoApuesta = tipoApuesta;
        this.montoApostado = montoApostado;
        this.acierto = acierto;
        this.ganancia = ganancia;
    }

    // GETTERS
    public int getNumeroGanador() {
        return numeroGanador;
    }

    public TipoApuesta getTipoApuesta() {
        return tipoApuesta;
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
}