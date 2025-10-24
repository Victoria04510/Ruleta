package modelo;

/**
 * Clase base abstracta para todas las apuestas de la ruleta.
 * Aplica Polimorfismo y herencia para encapsular la lógica de acierto
 * en las subclases concretas.
 */
public abstract class ApuestaBase {

    private final int montoApostado;
    private final String etiqueta; // Describe el tipo de apuesta (ej: ROJO, PAR)

    /**
     * Constructor para inicializar los atributos base de la apuesta.
     * @param montoApostado El dinero apostado en esta ronda.
     * @param etiqueta La descripción de la apuesta.
     */
    public ApuestaBase(int montoApostado, String etiqueta) {
        if (montoApostado <= 0) {
            throw new IllegalArgumentException("El monto apostado debe ser positivo.");
        }
        this.montoApostado = montoApostado;
        this.etiqueta = etiqueta;
    }

    /**
     * Método polimórfico que determina si la apuesta es ganadora.
     * La implementación específica de la lógica de acierto reside en cada subclase.
     *
     * @param numero El número ganador de la ruleta.
     * @param color El color del número ganador (se puede derivar del número,
     * pero se mantiene para facilitar la lógica de color en las subclases).
     * @return true si la apuesta acierta, false en caso contrario.
     */
    public abstract boolean acierta(int numero, String color);

    // Getters

    public int getMontoApostado() {
        return montoApostado;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}