package modelo;

public abstract class ApuestaBase {

    private final int montoApostado;
    private final String etiqueta;

    public ApuestaBase(int montoApostado, String etiqueta) {
        if (montoApostado <= 0) {
            throw new IllegalArgumentException("El monto apostado debe ser positivo.");
        }
        this.montoApostado = montoApostado;
        this.etiqueta = etiqueta;
    }

    public abstract boolean acierta(int numero, String color);

    public int getMontoApostado() {
        return montoApostado;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}