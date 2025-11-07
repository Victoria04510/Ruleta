package modelo;
public class Resultado {

    private final int numeroGanador;
    private final String etiquetaApuesta;
    private final int montoApostado;
    private final boolean acierto;
    private final int ganancia;

    public Resultado(int numeroGanador, String etiquetaApuesta, int montoApostado, boolean acierto, int ganancia) {
        this.numeroGanador = numeroGanador;
        this.etiquetaApuesta = etiquetaApuesta;
        this.montoApostado = montoApostado;
        this.acierto = acierto;
        this.ganancia = ganancia;
    }

    public int getNumeroGanador() {
        return numeroGanador;
    }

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
}