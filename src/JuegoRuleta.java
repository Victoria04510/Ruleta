import java.util.Random;

public class JuegoRuleta {

    private final int MAX_HISTORIAL = 100;
    private int[] historialNumeros = new int[MAX_HISTORIAL];
    private int[] historialApuestas = new int[MAX_HISTORIAL];
    private boolean[] historialAciertos = new boolean[MAX_HISTORIAL];
    private int historialSize = 0;
    private Random rng = new Random();
    private final int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};

    public int girarRuleta() {
        return rng.nextInt(37);
    }

    public boolean evaluarResultado(int numero, char tipo) {
        switch (tipo) {
            case 'R':
                return esRojo(numero);
            case 'N':
                return !esRojo(numero) && numero != 0;
            case 'P':
                return numero % 2 == 0 && numero != 0;
            case 'I':
                return numero % 2 != 0;
            default:
                return false;
        }
    }

    private boolean esRojo(int n) {
        for (int i = 0; i < numerosRojos.length; i++) {
            if (numerosRojos[i] == n) {
                return true;
            }
        }
        return false;
    }

    public void registrarResultado(int numero, int monto, boolean acierto) {
        if (historialSize < MAX_HISTORIAL) {
            historialNumeros[historialSize] = numero;
            historialApuestas[historialSize] = monto;
            historialAciertos[historialSize] = acierto;
            historialSize++;
        } else {
        }
    }

    public String mostrarResultado(int numero, char tipo, int monto, boolean acierto) {
        String resultado = "Número de la ruleta: " + numero + "\n";
        resultado += "Apuesta: " + tipo + " (monto: " + monto + ")\n";
        if (acierto) {
            resultado += "¡Felicidades, ganaste! 🎉";
        } else {
            resultado += "Lo siento, perdiste. 😭";
        }
        return resultado;
    }

    public String obtenerEstadisticas() {
        if (historialSize == 0) {
            return "Aún no se ha jugado ninguna ronda.";
        }

        int totalAciertos = 0;
        int totalApostado = 0;
        int gananciaNeta = 0;

        for (int i = 0; i < historialSize; i++) {
            totalApostado += historialApuestas[i];
            if (historialAciertos[i]) {
                totalAciertos++;
                gananciaNeta += historialApuestas[i];
            } else {
                gananciaNeta -= historialApuestas[i];
            }
        }

        double porcentajeAcierto = (double) totalAciertos / historialSize * 100;

        String estadisticas = "--- Estadísticas del Casino Black Cat ---\n";
        estadisticas += "Cantidad de rondas jugadas: " + historialSize + "\n";
        estadisticas += "Total apostado: $" + totalApostado + "\n";
        estadisticas += "Total de aciertos: " + totalAciertos + "\n";
        estadisticas += String.format("%% de acierto: %.2f%%\n", porcentajeAcierto);
        estadisticas += "Ganancia/Pérdida neta: $" + gananciaNeta;

        return estadisticas;
    }
}