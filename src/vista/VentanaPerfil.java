package vista;

import controlador.SessionController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// --- IMPORTACIÓN NECESARIA ---
import vista.VentanaMenu;
// -----------------------------

public class VentanaPerfil {

    private final JFrame frame = new JFrame("Perfil de Usuario");
    private final SessionController sessionController;
    private final VentanaMenu ventanaPadre;

    private final JLabel lblUsuario = new JLabel();
    private final JTextField txtNombre = new JTextField(15);
    private final JLabel lblSaldo = new JLabel();
    private final JTextField txtMontoRecarga = new JTextField("100", 10);
    private final JButton btnActualizarNombre = new JButton("Actualizar Nombre");
    private final JButton btnRecargar = new JButton("Recargar Saldo");

    public VentanaPerfil(SessionController sessionController, VentanaMenu ventanaPadre) {
        this.sessionController = sessionController;
        this.ventanaPadre = ventanaPadre;
        configurarVentana();
        refrescarDatos();
        accionesBotones();
    }

    // ... (El resto de la configuración de la ventana y los métodos se mantienen) ...

    private void configurarVentana() {
        frame.setLayout(new FlowLayout());

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.add(new JLabel("Usuario:"));
        panel.add(lblUsuario);
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Saldo Actual:"));
        panel.add(lblSaldo);
        panel.add(new JLabel("Monto a Recargar:"));
        panel.add(txtMontoRecarga);

        frame.add(panel);

        JPanel panelAcciones = new JPanel(new FlowLayout());
        panelAcciones.add(btnActualizarNombre);
        panelAcciones.add(btnRecargar);
        frame.add(panelAcciones);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void refrescarDatos() {
        lblUsuario.setText(sessionController.getUsernameActual());
        txtNombre.setText(sessionController.getNombreUsuario());
        lblSaldo.setText("$" + sessionController.getSaldoActual());
    }

    private void accionesBotones() {
        btnActualizarNombre.addActionListener(e -> {
            if (sessionController.actualizarNombre(txtNombre.getText())) {
                JOptionPane.showMessageDialog(frame, "Nombre actualizado exitosamente.");
                refrescarDatos();
                // Ahora funciona porque VentanaMenu es visible a través del import
                ventanaPadre.actualizarSaldo();
            } else {
                JOptionPane.showMessageDialog(frame, "Error: El nombre no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRecargar.addActionListener(e -> {
            try {
                int monto = Integer.parseInt(txtMontoRecarga.getText());
                if (sessionController.recargarSaldo(monto)) {
                    JOptionPane.showMessageDialog(frame, "Recarga de $" + monto + " exitosa.");
                    refrescarDatos();
                    ventanaPadre.actualizarSaldo();
                } else {
                    JOptionPane.showMessageDialog(frame, "Error: Ingresa un monto de recarga válido.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Por favor, ingresa un monto válido (número).", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}