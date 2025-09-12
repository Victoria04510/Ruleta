import java.util.Random;

public class Ruleta {

    private final Random rng = new Random();
    private final int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};

    public int girar() {
        return rng.nextInt(37);
    }

    public boolean evaluarResultado(int numero, String tipoApuesta) {
        switch (tipoApuesta) {
            case "Rojo":
                return esRojo(numero);
            case "Negro":
                return !esRojo(numero) && numero != 0;
            case "Par":
                return numero % 2 == 0 && numero != 0;
            case "Impar":
                return numero % 2 != 0;
            default:
                return false;
        }
    }

    private boolean esRojo(int n) {
        for (int numeroRojo : numerosRojos) {
            if (numeroRojo == n) {
                return true;
            }
        }
        return false;
    }
}