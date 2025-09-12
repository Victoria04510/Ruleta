import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaRuleta {

    private final JFrame frame = new JFrame("Juego de Ruleta");
    private final Ruleta ruleta = new Ruleta();

    private final JLabel lblSaldo = new JLabel("Saldo: $1100");
    private final JComboBox<String> cmbApuestaTipo = new JComboBox<>(new String[]{"Color", "Paridad"});
    private final JComboBox<String> cmbApuestaColor = new JComboBox<>(new String[]{"Rojo", "Negro"});
    private final JComboBox<String> cmbApuestaParidad = new JComboBox<>(new String[]{"Par", "Impar"});
    private final JTextField txtMonto = new JTextField("100", 10);
    private final JButton btnGirar = new JButton("Girar");
    private final JButton btnVolver = new JButton("Volver al Menú");
    private final JLabel lblResultado = new JLabel("Haz tu apuesta y gira la ruleta.");

    public VentanaRuleta() {
        configurarVentana();
        accionesBotones();
    }

    private void configurarVentana() {
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        frame.add(btnVolver, gbc);

        JPanel panelOpciones = new JPanel(new GridBagLayout());

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        panelOpciones.add(new JLabel("Tipo de apuesta:"), gbc);
        gbc.gridx = 1;
        panelOpciones.add(cmbApuestaTipo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelOpciones.add(new JLabel("Selecciona color:"), gbc);
        gbc.gridx = 1;
        panelOpciones.add(cmbApuestaColor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panelOpciones.add(new JLabel("Selecciona paridad:"), gbc);
        gbc.gridx = 1;
        panelOpciones.add(cmbApuestaParidad, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panelOpciones.add(new JLabel("Monto:"), gbc);
        gbc.gridx = 1;
        panelOpciones.add(txtMonto, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panelOpciones.add(btnGirar, gbc);

        JPanel panelInfo = new JPanel(new GridBagLayout());
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelInfo.add(lblSaldo, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelInfo.add(lblResultado, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        frame.add(panelOpciones, gbc);
        gbc.gridy = 2;
        frame.add(panelInfo, gbc);

        cmbApuestaColor.setVisible(true);
        cmbApuestaParidad.setVisible(false);

        cmbApuestaTipo.addActionListener(e -> {
            if (cmbApuestaTipo.getSelectedItem().equals("Color")) {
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
        btnGirar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jugarRonda();
            }
        });

        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                VentanaMenu ventanaMenu = new VentanaMenu();
                ventanaMenu.mostrarVentana();
            }
        });
    }

    private void jugarRonda() {
        try {
            int monto = Integer.parseInt(txtMonto.getText());
            String valorApuesta;

            if (cmbApuestaTipo.getSelectedItem().equals("Color")) {
                valorApuesta = (String) cmbApuestaColor.getSelectedItem();
            } else {
                valorApuesta = (String) cmbApuestaParidad.getSelectedItem();
            }

            int numero = ruleta.girar();
            boolean acierto = ruleta.evaluarResultado(numero, valorApuesta);

            String resultadoTexto = "<html>Número de la ruleta: " + numero + "<br>" +
                    "Apuesta: " + valorApuesta + " | Monto: $" + monto + "<br>";
            if (acierto) {
                resultadoTexto += "<span style='color:green;'>¡GANASTE!</span></html>";
            } else {
                resultadoTexto += "<span style='color:red;'>PERDISTE.</span></html>";
            }
            lblResultado.setText(resultadoTexto);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Por favor, ingresa un monto válido (número).", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}