package modelo;

/**
 * Apuesta concreta para el color ROJO.
 * Implementa la lógica de acierto específica para ROJO.
 */
public class ApuestaRojo extends ApuestaBase {

    // Etiqueta constante para el tipo de apuesta
    private static final String ETIQUETA = "ROJO";

    /**
     * Construye una apuesta de color ROJO.
     * @param monto El monto apostado.
     */
    public ApuestaRojo(int monto) {
        super(monto, ETIQUETA);
    }

    /**
     * Determina si la apuesta de ROJO acierta.
     * Aciera si el color es "ROJO" y no es el número 0.
     *
     * @param numero El número ganador de la ruleta.
     * @param color El color del número ganador ("ROJO", "NEGRO", o "VERDE" para 0).
     * @return true si acierta.
     */
    @Override
    public boolean acierta(int numero, String color) {
        // La ruleta no paga a ROJO/NEGRO si sale 0 (VERDE)
        return numero != 0 && color.equals("ROJO");
    }
}
