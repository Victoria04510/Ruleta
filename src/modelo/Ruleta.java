package modelo;

import java.util.Random;

public class Ruleta {

    private final Random rng = new Random();
    private final int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};

    public Ruleta() {
        // Constructor sin parámetros
    }

    public int girar() {
        return rng.nextInt(37); // Genera un número del 0 al 36
    }

    public boolean evaluarResultado(int numero, TipoApuesta tipoApuesta) {

        return switch (tipoApuesta) {
            case ROJO -> esRojo(numero);
            case NEGRO -> !esRojo(numero) && numero != 0;
            case PAR -> numero % 2 == 0 && numero != 0;
            case IMPAR -> numero % 2 != 0;
        };
    }

    private boolean esRojo(int n) {
        if (n == 0) return false;
        for (int numeroRojo : numerosRojos) {
            if (numeroRojo == n) {
                return true;
            }
        }
        return false;
    }
}