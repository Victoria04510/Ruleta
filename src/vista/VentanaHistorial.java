package vista;

import controlador.SessionController;
import modelo.Resultado;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaHistorial {

    private final JFrame frame = new JFrame("Historial de Jugadas");
    private final SessionController sessionController;
    private final JTextArea txtHistorial = new JTextArea(15, 40);

    public VentanaHistorial(SessionController sessionController) {
        this.sessionController = sessionController;
        configurarVentana();
        cargarHistorial();
    }

    private void configurarVentana() {
        frame.setLayout(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(txtHistorial);
        txtHistorial.setEditable(false);

        frame.add(new JLabel("Historial de " + sessionController.getNombreUsuario() + ":"), BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void cargarHistorial() {
        // Obtener el historial del usuario activo (la asociación 1:N)
        List<Resultado> historial = sessionController.getUsuarioActual().getHistorial();

        if (historial.isEmpty()) {
            txtHistorial.setText("No se ha registrado ninguna jugada.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("--- Historial de Jugadas ---\n");

        for (int i = 0; i < historial.size(); i++) {
            Resultado r = historial.get(i);
            String estado = r.isAcierto() ? "GANÓ" : "PERDIÓ";
            String ganancia = r.getGanancia() > 0 ? ("+$" + r.getGanancia()) : ("-$" + (-r.getGanancia()));

            sb.append(String.format(
                    "%d. Número: %d | Apuesta: %s | Monto: $%d | Resultado: %s (%s)\n",
                    i + 1,
                    r.getNumeroGanador(),
                    // CORRECCIÓN: Usar getEtiquetaApuesta() en lugar de getTipoApuesta()
                    r.getEtiquetaApuesta(),
                    r.getMontoApostado(),
                    estado,
                    ganancia
            ));
        }

        txtHistorial.setText(sb.toString());
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}