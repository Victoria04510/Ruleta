package vista;

import controlador.RuletaController;
import controlador.SessionController;
import modelo.Resultado;
import modelo.ApuestaBase;
import modelo.ApuestaRojo;
import modelo.ApuestaNegro;
import modelo.ApuestaPar;
import modelo.ApuestaImpar;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class VentanaRuleta {

    private final JFrame frame = new JFrame("Juego de Ruleta");
    private final SessionController sessionController;
    private final RuletaController ruletaController;
    private final JLabel lblSaldo = new JLabel();
    private final JComboBox<String> cmbApuestaTipo = new JComboBox<>(new String[]{"Color", "Paridad"});
    private final JComboBox<String> cmbApuestaColor = new JComboBox<>(new String[]{"ROJO", "NEGRO"});
    private final JComboBox<String> cmbApuestaParidad = new JComboBox<>(new String[]{"PAR", "IMPAR"});
    private final JTextField txtMonto = new JTextField("100", 10);
    private final JButton btnGirar = new JButton("Girar");
    private final JButton btnVolver = new JButton("Volver al Menú");
    private final JLabel lblResultado = new JLabel("Haz tu apuesta y gira la ruleta.");

    public VentanaRuleta(SessionController sessionController) {
        this.sessionController = sessionController;
        this.ruletaController = new RuletaController(sessionController);

        configurarVentana();
        accionesBotones();
        actualizarSaldo();
    }

    private void actualizarSaldo() {
        lblSaldo.setText("Saldo: $" + sessionController.getSaldoActual());
    }

    private void configurarVentana() {
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Configuración visual (sin cambios mayores)
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.WEST;
        frame.add(btnVolver, gbc);

        JPanel panelOpciones = new JPanel(new GridBagLayout());
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        panelOpciones.add(new JLabel("Tipo de apuesta:"), gbc);
        gbc.gridx = 1; panelOpciones.add(cmbApuestaTipo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelOpciones.add(new JLabel("Selecciona color:"), gbc);
        gbc.gridx = 1; panelOpciones.add(cmbApuestaColor, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelOpciones.add(new JLabel("Selecciona paridad:"), gbc);
        gbc.gridx = 1; panelOpciones.add(cmbApuestaParidad, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panelOpciones.add(new JLabel("Monto:"), gbc);
        gbc.gridx = 1; panelOpciones.add(txtMonto, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panelOpciones.add(btnGirar, gbc);

        JPanel panelInfo = new JPanel(new GridBagLayout());
        gbc.gridx = 0; gbc.gridy = 0; panelInfo.add(lblSaldo, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panelInfo.add(lblResultado, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        frame.add(panelOpciones, gbc);
        gbc.gridy = 2; frame.add(panelInfo, gbc);

        cmbApuestaColor.setVisible(true);
        cmbApuestaParidad.setVisible(false);

        cmbApuestaTipo.addActionListener(e -> {
            if (Objects.requireNonNull(cmbApuestaTipo.getSelectedItem()).equals("Color")) {
                cmbApuestaColor.setVisible(true);
                cmbApuestaParidad.setVisible(false);
            } else {
                cmbApuestaColor.setVisible(false);
                cmbApuestaParidad.setVisible(true);
            }
            frame.pack();
        });

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void accionesBotones() {
        btnGirar.addActionListener(e -> jugarRonda());
        btnVolver.addActionListener(e -> {
            frame.dispose();
            VentanaMenu ventanaMenu = new VentanaMenu(sessionController);
            ventanaMenu.mostrarVentana();
        });
    }

    private void jugarRonda() {
        try {
            // CAMBIO (Caso 2): Validación de entrada numérica (Validación de formato)
            int monto;
            try {
                monto = Integer.parseInt(txtMonto.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "El monto debe ser un número entero válido.", "Error de Formato", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // CAMBIO (Caso 2): Validación de rango lógico en la Vista (antes de molestar al controlador)
            if (monto <= 0) {
                JOptionPane.showMessageDialog(frame, "El monto debe ser mayor a 0.", "Monto Inválido", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (monto > sessionController.getSaldoActual()) {
                JOptionPane.showMessageDialog(frame, "Saldo insuficiente.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String valorApuestaStr;
            if (Objects.requireNonNull(cmbApuestaTipo.getSelectedItem()).equals("Color")) {
                valorApuestaStr = (String) cmbApuestaColor.getSelectedItem();
            } else {
                valorApuestaStr = (String) cmbApuestaParidad.getSelectedItem();
            }

            ApuestaBase apuesta;
            if ("ROJO".equals(valorApuestaStr)) apuesta = new ApuestaRojo(monto);
            else if ("NEGRO".equals(valorApuestaStr)) apuesta = new ApuestaNegro(monto);
            else if ("PAR".equals(valorApuestaStr)) apuesta = new ApuestaPar(monto);
            else if ("IMPAR".equals(valorApuestaStr)) apuesta = new ApuestaImpar(monto);
            else throw new IllegalArgumentException("Tipo de apuesta no reconocido.");

            // Llamada al controlador
            Resultado resultado = ruletaController.jugarRonda(apuesta);

            actualizarSaldo();
            String resultadoTexto = "<html>Número de la ruleta: " + resultado.getNumeroGanador() + "<br>" +
                    "Apuesta: " + resultado.getEtiquetaApuesta() + " | Monto: $" + monto + "<br>";
            if (resultado.isAcierto()) {
                resultadoTexto += "<span style='color:green;'>¡GANASTE! (+$" + resultado.getGanancia() + ")</span></html>";
            } else {
                resultadoTexto += "<span style='color:red;'>PERDISTE. (-$" + (-resultado.getGanancia()) + ")</span></html>";
            }
            lblResultado.setText(resultadoTexto);

        } catch (IllegalArgumentException | IllegalStateException ex) {
            // Capturamos excepciones de dominio (saldo insuficiente detectado por el controlador, apuesta nula, etc.)
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error de Juego", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}