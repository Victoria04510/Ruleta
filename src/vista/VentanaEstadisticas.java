package vista;

import controlador.SessionController;
import controlador.RuletaController; // Necesario para obtener el reporte
import modelo.Estadisticas;
import modelo.Resultado;
import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

// NOTA: Se elimina la importación de modelo.TipoApuesta ya que fue eliminada.

public class VentanaEstadisticas {

    private final JFrame frame = new JFrame("Estadísticas del Jugador");
    private final SessionController sessionController;
    private final RuletaController ruletaController; // <<-- NUEVA DEPENDENCIA

    // Eliminada: private final Estadisticas estadisticas = new Estadisticas();

    private final JTextArea txtEstadisticas = new JTextArea(10, 30);
    private static final DecimalFormat df = new DecimalFormat("0.00");

    // Constructor modificado para recibir RuletaController si lo prefieres,
    // o simplemente crearlo aquí si no lo usas en otro lado:
    public VentanaEstadisticas(SessionController sessionController) {
        this.sessionController = sessionController;
        // Asumiendo que VentanaRuleta es la que crea el RuletaController,
        // necesitamos crearlo aquí si queremos obtener sus estadísticas.
        // Lo crearemos aquí, pero es más limpio que venga inyectado desde VentanaMenu si existe.
        this.ruletaController = new RuletaController(sessionController);

        configurarVentana();
        mostrarEstadisticas();
    }

    private void configurarVentana() {
        frame.setLayout(new BorderLayout(10, 10));

        txtEstadisticas.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtEstadisticas);

        frame.add(new JLabel("--- Reporte de Estadísticas ---", SwingConstants.CENTER), BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void mostrarEstadisticas() {
        // Obtener el historial del usuario activo (la lógica de obtener el historial sigue en el Modelo)
        List<Resultado> historial = sessionController.getUsuarioActual().getHistorial();

        if (historial.isEmpty()) {
            txtEstadisticas.setText("Aún no tienes jugadas registradas.");
            return;
        }

        // Obtener el reporte completo del Controlador
        Estadisticas estadisticas = new Estadisticas();

        int totalJugadas = estadisticas.calcularTotalJugadas(historial);
        double porcentajeVictorias = estadisticas.calcularPorcentajeVictorias(historial);
        int rachaMaxima = estadisticas.calcularRachaMaxima(historial);
        // CORRECCIÓN: El método ahora devuelve un String (la etiqueta)
        String tipoMasJugado = estadisticas.calcularTipoMasJugado(historial);

        // Formatear la salida
        StringBuilder sb = new StringBuilder();
        sb.append("Jugador: ").append(sessionController.getNombreUsuario()).append("\n");
        sb.append("------------------------------------------\n");
        sb.append(String.format("Total de Rondas Jugadas: %d\n", totalJugadas));
        sb.append(String.format("%% de Victorias: %.2f%%\n", porcentajeVictorias));
        sb.append(String.format("Racha Máxima de Victorias: %d\n", rachaMaxima));
        sb.append(String.format("Apuesta Más Frecuente: %s\n",
                // CORRECCIÓN: Como ya es un String, no necesita .toString()
                tipoMasJugado != null ? tipoMasJugado : "N/A"));

        txtEstadisticas.setText(sb.toString());
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}