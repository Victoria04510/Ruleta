package modelo;

import java.util.Random;

public class Ruleta {

    private final Random rng = new Random();
    // Números rojos, usado para determinar el color de cualquier número
    private final int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};

    public Ruleta() {
        // Constructor sin parámetros
    }

    /**
     * Genera un número aleatorio simulando el giro de la ruleta.
     * @return Número ganador (0 al 36).
     */
    public int girar() {
        return rng.nextInt(37); // Genera un número del 0 al 36
    }

    /**
     * Determina el color del número ganador.
     * Es crucial para que las subclases ApuestaRojo y ApuestaNegro puedan evaluar el acierto.
     * @param n El número ganador.
     * @return La etiqueta del color ("ROJO", "NEGRO", "VERDE").
     */
    public String colorDe(int n) {
        if (n == 0) return "VERDE";

        // Verifica si está en el array de números rojos
        for (int numeroRojo : numerosRojos) {
            if (numeroRojo == n) {
                return "ROJO";
            }
        }
        // Si no es 0 y no es rojo, debe ser negro.
        return "NEGRO";
    }

    /**
     * Nuevo método de verificación de acierto.
     * Este método DELEGA la lógica específica de la apuesta a la instancia concreta
     * que es referenciada como ApuestaBase (Polimorfismo).
     *
     * @param numeroGanador El número que salió en la ruleta.
     * @param colorGanador El color de ese número.
     * @param apuesta El objeto de apuesta concreta (ej. ApuestaRojo, ApuestaPar).
     * @return true si la apuesta acierta, false si no.
     */
    public boolean verificarAcierto(int numeroGanador, String colorGanador, ApuestaBase apuesta) {
        // Llama al método 'acierta' de la instancia real (ej. ApuestaRojo.acierta)
        return apuesta.acierta(numeroGanador, colorGanador);
    }

    // ELIMINADO: El método public boolean evaluarResultado(...) ha sido eliminado
    // ELIMINADO: El método privado esRojo(int n) se ha movido/adaptado a colorDe(int n)
}
