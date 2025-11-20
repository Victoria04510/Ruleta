package modelo;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class EstadisticasTest {

    private final Estadisticas estadisticas = new Estadisticas();

    @Test
    void calcularPorcentajeVictoriasConHistorialMixto() {
        List<Resultado> historial = Arrays.asList(
                new Resultado(1, "ROJO", 100, true, 100),
                new Resultado(2, "NEGRO", 100, false, -100),
                new Resultado(3, "ROJO", 100, true, 100),
                new Resultado(4, "NEGRO", 100, false, -100)
        );

        double porcentaje = estadisticas.calcularPorcentajeVictorias(historial);
        assertEquals(50.0, porcentaje, 0.01);
    }

    @Test
    void calcularRachaMaxima() {
        List<Resultado> historial = Arrays.asList(
                new Resultado(1, "A", 10, true, 10),
                new Resultado(1, "A", 10, true, 10),
                new Resultado(2, "B", 10, false, -10),
                new Resultado(1, "A", 10, true, 10),
                new Resultado(1, "A", 10, true, 10),
                new Resultado(1, "A", 10, true, 10)
        );

        int racha = estadisticas.calcularRachaMaxima(historial);
        assertEquals(3, racha);
    }

    @Test
    void calcularTipoMasJugado() {
        List<Resultado> historial = Arrays.asList(
                new Resultado(1, "ROJO", 10, true, 10),
                new Resultado(1, "ROJO", 10, true, 10),
                new Resultado(2, "PAR", 10, false, -10)
        );

        String masJugado = estadisticas.calcularTipoMasJugado(historial);
        assertEquals("ROJO", masJugado);
    }

    @Test
    void calcularEstadisticasConHistorialVacio() {
        List<Resultado> vacio = Collections.emptyList();
        assertEquals(0.0, estadisticas.calcularPorcentajeVictorias(vacio));
        assertEquals(0, estadisticas.calcularRachaMaxima(vacio));
        assertNull(estadisticas.calcularTipoMasJugado(vacio));
    }
}