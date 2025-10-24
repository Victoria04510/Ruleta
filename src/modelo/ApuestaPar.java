package modelo;

/**
 * Apuesta concreta para la paridad PAR.
 * Implementa la lógica de acierto específica para PAR.
 */
public class ApuestaPar extends ApuestaBase {

    // Etiqueta constante para el tipo de apuesta
    private static final String ETIQUETA = "PAR";

    /**
     * Construye una apuesta de paridad PAR.
     * @param monto El monto apostado.
     */
    public ApuestaPar(int monto) {
        super(monto, ETIQUETA);
    }

    /**
     * Determina si la apuesta de PAR acierta.
     * Aciera si el número es par y no es el número 0 (el 0 generalmente no se considera ni par ni impar en ruleta, y paga la casa).
     *
     * @param numero El número ganador de la ruleta.
     * @param color El color (no se usa en esta apuesta, pero se mantiene la firma por polimorfismo).
     * @return true si acierta.
     */
    @Override
    public boolean acierta(int numero, String color) {
        // Criterio de la ruleta: El 0 no es PAR/IMPAR
        return numero != 0 && (numero % 2 == 0);
    }
}