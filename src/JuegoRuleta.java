import java.util.Random;
import java.util.Scanner;

public class JuegoRuleta {

    private final int MAX_HISTORIAL = 100;
    private int[] historialNumeros = new int[MAX_HISTORIAL];
    private int[] historialApuestas = new int[MAX_HISTORIAL];
    private boolean[] historialAciertos = new boolean[MAX_HISTORIAL];
    private int historialSize = 0;
    private Random rng = new Random();
    private final int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};

    public void menu() {
        Scanner in = new Scanner(System.in);
        int opcion = 0;

        do {
            mostrarMenu();
            opcion = leerOpcion(in);
            ejecutarOpcion(opcion, in);
        } while (opcion != 3);

        in.close();
    }

    private void mostrarMenu() {
        System.out.println("\n--- Bienvenido al Casino Black Cat ---");
        System.out.println("1. Iniciar una ronda de ruleta");
        System.out.println("2. Ver estadísticas");
        System.out.println("3. Salir");
        System.out.print("Elige una opción: ");
    }

    private int leerOpcion(Scanner in) {
        while (!in.hasNextInt()) {
            System.out.println("Entrada inválida. Por favor, ingresa un número.");
            in.next();
        }
        return in.nextInt();
    }

    private void ejecutarOpcion(int opcion, Scanner in) {
        switch (opcion) {
            case 1:
                iniciarRonda(in);
                break;
            case 2:
                mostrarEstadisticas();
                break;
            case 3:
                System.out.println("¡Gracias por jugar en el Casino Black Cat! 😼");
                break;
            default:
                System.out.println("Opción no válida. Por favor, intenta de nuevo.");
                break;
        }
    }

    private void iniciarRonda(Scanner in) {
        char tipoApuesta = leerTipoApuesta(in);
        System.out.print("Ingresa el monto a apostar: ");
        int monto = in.nextInt();

        int numeroRuleta = girarRuleta();
        boolean acierto = evaluarResultado(numeroRuleta, tipoApuesta);

        registrarResultado(numeroRuleta, monto, acierto);
        mostrarResultado(numeroRuleta, tipoApuesta, monto, acierto);
    }

    private char leerTipoApuesta(Scanner in) {
        char apuesta;
        do {
            System.out.println("Elige tu apuesta:");
            System.out.println("R - Rojo");
            System.out.println("N - Negro");
            System.out.println("P - Par");
            System.out.println("I - Impar");
            System.out.print("Ingresa tu opción (R/N/P/I): ");
            apuesta = in.next().toUpperCase().charAt(0);

            if (apuesta != 'R' && apuesta != 'N' && apuesta != 'P' && apuesta != 'I') {
                System.out.println("Entrada inválida. Por favor, elige una de las opciones válidas.");
            }
        } while (apuesta != 'R' && apuesta != 'N' && apuesta != 'P' && apuesta != 'I');

        return apuesta;
    }

    private int girarRuleta() {
        return rng.nextInt(37);
    }

    private boolean evaluarResultado(int numero, char tipo) {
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

    private void registrarResultado(int numero, int monto, boolean acierto) {
        if (historialSize < MAX_HISTORIAL) {
            historialNumeros[historialSize] = numero;
            historialApuestas[historialSize] = monto;
            historialAciertos[historialSize] = acierto;
            historialSize++;
        } else {
            System.out.println("El historial está lleno. No se puede registrar la ronda.");
        }
    }

    private void mostrarResultado(int numero, char tipo, int monto, boolean acierto) {
        System.out.println("\n--- Resultado de la Ronda ---");
        System.out.println("Número de la ruleta: " + numero);
        System.out.println("Apuesta: " + tipo + " (monto: " + monto + ")");
        if (acierto) {
            System.out.println("¡Felicidades, ganaste! 🎉");
        } else {
            System.out.println("Lo siento, perdiste. 😭");
        }
    }

    private void mostrarEstadisticas() {
        if (historialSize == 0) {
            System.out.println("Aún no se ha jugado ninguna ronda.");
            return;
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

        System.out.println("\n--- Estadísticas del Casino Black Cat ---");
        System.out.println("Cantidad de rondas jugadas: " + historialSize);
        System.out.println("Total apostado: $" + totalApostado);
        System.out.println("Total de aciertos: " + totalAciertos);
        System.out.printf("%% de acierto: %.2f%%\n", porcentajeAcierto);
        System.out.println("Ganancia/Pérdida neta: $" + gananciaNeta);
    }
}