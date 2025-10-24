package modelo;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Estadisticas {

    // La clase no necesita un constructor, ya que todos los métodos son estáticos
    // o reciben el historial por parámetro. Dejamos el constructor simple para MVC.
    public Estadisticas() {

    }

    /**
     * Calcula la cantidad total de jugadas en el historial.
     * @param historial La lista de resultados de la jugada.
     */
    public int calcularTotalJugadas(List<Resultado> historial) {
        return historial.size();
    }

    /**
     * Calcula el porcentaje de victorias (aciertos) en el historial.
     * @param historial La lista de resultados de la jugada.
     */
    public double calcularPorcentajeVictorias(List<Resultado> historial) {
        int total = historial.size();
        if (total == 0) return 0.0;

        long aciertos = historial.stream()
                .filter(Resultado::isAcierto) // Filtra solo los resultados donde acierto es true
                .count();

        return (double) aciertos / total * 100.0;
    }

    /**
     * Calcula la racha máxima (victorias consecutivas) en el historial.
     * @param historial La lista de resultados de la jugada.
     */
    public int calcularRachaMaxima(List<Resultado> historial) {
        if (historial.isEmpty()) return 0;

        int rachaActual = 0;
        int rachaMaxima = 0;

        for (Resultado resultado : historial) {
            if (resultado.isAcierto()) {
                rachaActual++;
            } else {
                rachaMaxima = Math.max(rachaMaxima, rachaActual); // Guarda la racha antes de resetear
                rachaActual = 0;
            }
        }
        // Comprueba la última racha
        rachaMaxima = Math.max(rachaMaxima, rachaActual);
        return rachaMaxima;
    }

    /**
     * Calcula el tipo de apuesta más jugado, retornando su etiqueta (String).
     * @param historial La lista de resultados de la jugada.
     * @return La etiqueta de la apuesta más jugada o null si el historial está vacío.
     */
    public String calcularTipoMasJugado(List<Resultado> historial) {
        if (historial.isEmpty()) return null;

        // Map para contar la frecuencia de cada tipo de apuesta usando la nueva etiqueta String
        Map<String, Integer> conteo = new HashMap<>();

        for (Resultado resultado : historial) {
            // Usamos getEtiquetaApuesta() que devuelve un String
            String etiqueta = resultado.getEtiquetaApuesta();
            conteo.put(etiqueta, conteo.getOrDefault(etiqueta, 0) + 1);
        }

        // Encuentra el String (Etiqueta) con el conteo más alto
        return conteo.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null); // Nunca debería ser null si historial no está vacío
    }
}