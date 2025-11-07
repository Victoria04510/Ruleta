package vista;

import controlador.SessionController;
import controlador.RuletaController;
import modelo.Estadisticas;
import modelo.Resultado;
import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class VentanaEstadisticas {

    private final JFrame frame = new JFrame("Estadísticas del Jugador");
    private final SessionController sessionController;
    private final RuletaController ruletaController;
    private final JTextArea txtEstadisticas = new JTextArea(10, 30);
    private static final DecimalFormat df = new DecimalFormat("0.00");
    public VentanaEstadisticas(SessionController sessionController) {
        this.sessionController = sessionController;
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
        List<Resultado> historial = sessionController.getUsuarioActual().getHistorial();

        if (historial.isEmpty()) {
            txtEstadisticas.setText("Aún no tienes jugadas registradas.");
            return;
        }

        Estadisticas estadisticas = new Estadisticas();

        int totalJugadas = estadisticas.calcularTotalJugadas(historial);
        double porcentajeVictorias = estadisticas.calcularPorcentajeVictorias(historial);
        int rachaMaxima = estadisticas.calcularRachaMaxima(historial);
        String tipoMasJugado = estadisticas.calcularTipoMasJugado(historial);

        StringBuilder sb = new StringBuilder();
        sb.append("Jugador: ").append(sessionController.getNombreUsuario()).append("\n");
        sb.append("------------------------------------------\n");
        sb.append(String.format("Total de Rondas Jugadas: %d\n", totalJugadas));
        sb.append(String.format("%% de Victorias: %.2f%%\n", porcentajeVictorias));
        sb.append(String.format("Racha Máxima de Victorias: %d\n", rachaMaxima));
        sb.append(String.format("Apuesta Más Frecuente: %s\n",
                tipoMasJugado != null ? tipoMasJugado : "N/A"));

        txtEstadisticas.setText(sb.toString());
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}