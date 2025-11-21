package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class RepositorioArchivo implements IRepositorioResultados {

    private final String nombreArchivo;
    private List<Resultado> historial;
    private static final String SEPARADOR = ",";

    public RepositorioArchivo(String username) {
        this.nombreArchivo = "historial_" + username + ".csv";
        this.historial = new ArrayList<>();
        cargar();
    }

    @Override
    public void agregar(Resultado resultado) {
        historial.add(resultado);
        guardar();
    }

    @Override
    public List<Resultado> obtenerTodo() {
        return Collections.unmodifiableList(historial);
    }

    @Override
    public void guardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreArchivo))) {
            for (Resultado r : historial) {
                String linea = r.getNumeroGanador() + SEPARADOR +
                        r.getEtiquetaApuesta() + SEPARADOR +
                        r.getMontoApostado() + SEPARADOR +
                        r.isAcierto() + SEPARADOR +
                        r.getGanancia();
                pw.println(linea);
            }
        } catch (IOException e) {
            System.err.println("Error CRÍTICO al guardar el historial: " + e.getMessage());
        }
    }

    @Override
    public void cargar() {
        historial.clear();
        File file = new File(nombreArchivo);
        if (!file.exists() || !file.isFile()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            int lineaNum = 0;
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                lineaNum++;

                try {
                    String[] partes = linea.split(SEPARADOR);
                    if (partes.length == 5) {
                        int numeroGanador = Integer.parseInt(partes[0]);
                        String etiquetaApuesta = partes[1];
                        int montoApostado = Integer.parseInt(partes[2]);
                        boolean acierto = Boolean.parseBoolean(partes[3]);
                        int ganancia = Integer.parseInt(partes[4]);

                        historial.add(new Resultado(numeroGanador, etiquetaApuesta, montoApostado, acierto, ganancia));
                    } else {
                        System.err.println("Línea " + lineaNum + " corrupta (formato incorrecto): " + linea);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Línea " + lineaNum + " corrupta (datos numéricos inválidos): " + linea);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo de historial: " + e.getMessage());
        }
    }
}