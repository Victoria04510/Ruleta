package modelo;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Estadisticas {

    public Estadisticas() {

    }

    public int calcularTotalJugadas(List<Resultado> historial) {
        return historial.size();
    }

    public double calcularPorcentajeVictorias(List<Resultado> historial) {
        int total = historial.size();
        if (total == 0) return 0.0;

        long aciertos = historial.stream()
                .filter(Resultado::isAcierto)
                .count();

        return (double) aciertos / total * 100.0;
    }


    public int calcularRachaMaxima(List<Resultado> historial) {
        if (historial.isEmpty()) return 0;

        int rachaActual = 0;
        int rachaMaxima = 0;

        for (Resultado resultado : historial) {
            if (resultado.isAcierto()) {
                rachaActual++;
            } else {
                rachaMaxima = Math.max(rachaMaxima, rachaActual);
                rachaActual = 0;
            }
        }
        rachaMaxima = Math.max(rachaMaxima, rachaActual);
        return rachaMaxima;
    }


    public String calcularTipoMasJugado(List<Resultado> historial) {
        if (historial.isEmpty()) return null;

        Map<String, Integer> conteo = new HashMap<>();

        for (Resultado resultado : historial) {
            String etiqueta = resultado.getEtiquetaApuesta();
            conteo.put(etiqueta, conteo.getOrDefault(etiqueta, 0) + 1);
        }

        return conteo.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }
}