package modelo;

/**
 * Apuesta concreta para el color NEGRO.
 * Implementa la lógica de acierto específica para NEGRO.
 */
public class ApuestaNegro extends ApuestaBase {

    // Etiqueta constante para el tipo de apuesta
    private static final String ETIQUETA = "NEGRO";

    /**
     * Construye una apuesta de color NEGRO.
     * @param monto El monto apostado.
     */
    public ApuestaNegro(int monto) {
        super(monto, ETIQUETA);
    }

    /**
     * Determina si la apuesta de NEGRO acierta.
     * Aciera si el color es "NEGRO" y no es el número 0.
     *
     * @param numero El número ganador de la ruleta.
     * @param color El color del número ganador.
     * @return true si acierta.
     */
    @Override
    public boolean acierta(int numero, String color) {
        // La ruleta no paga a ROJO/NEGRO si sale 0 (VERDE)
        return numero != 0 && color.equals("NEGRO");
    }
}
