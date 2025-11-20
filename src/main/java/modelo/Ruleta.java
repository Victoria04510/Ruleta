package modelo;
import java.util.Random;
public class Ruleta {

    private final Random rng = new Random();
    private final int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};

    public Ruleta() {
    }

    public int girar() {
        return rng.nextInt(37); // Genera un número del 0 al 36
    }

    public String colorDe(int n) {
        if (n == 0) return "VERDE";

        for (int numeroRojo : numerosRojos) {
            if (numeroRojo == n) {
                return "ROJO";
            }
        }
        return "NEGRO";
    }

    public boolean verificarAcierto(int numeroGanador, String colorGanador, ApuestaBase apuesta) {
        return apuesta.acierta(numeroGanador, colorGanador);
    }
}
