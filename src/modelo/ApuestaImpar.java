package modelo;

/**
 * Apuesta concreta para la paridad IMPAR.
 * Implementa la lógica de acierto específica para IMPAR.
 */
public class ApuestaImpar extends ApuestaBase {

    // Etiqueta constante para el tipo de apuesta
    private static final String ETIQUETA = "IMPAR";

    /**
     * Construye una apuesta de paridad IMPAR.
     * @param monto El monto apostado.
     */
    public ApuestaImpar(int monto) {
        super(monto, ETIQUETA);
    }

    /**
     * Determina si la apuesta de IMPAR acierta.
     * Aciera si el número es impar. No se considera 0.
     *
     * @param numero El número ganador de la ruleta.
     * @param color El color (no se usa en esta apuesta, pero se mantiene la firma por polimorfismo).
     * @return true si acierta.
     */
    @Override
    public boolean acierta(int numero, String color) {
        // Criterio de la ruleta: El 0 no es PAR/IMPAR
        return numero != 0 && (numero % 2 != 0);
    }
}