package vista;

import controlador.RuletaController;
import controlador.SessionController;
import modelo.Resultado;
import modelo.ApuestaBase;       // NUEVO: La clase abstracta
import modelo.ApuestaRojo;       // NUEVO: Apuesta concreta
import modelo.ApuestaNegro;      // NUEVO: Apuesta concreta
import modelo.ApuestaPar;        // NUEVO: Apuesta concreta
import modelo.ApuestaImpar;      // NUEVO: Apuesta concreta
// Importación de modelo.TipoApuesta eliminada

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class VentanaRuleta {

    private final JFrame frame = new JFrame("Juego de Ruleta");
    // Instancias de los controladores
    private final SessionController sessionController;
    private final RuletaController ruletaController;

    private final JLabel lblSaldo = new JLabel();
    private final JComboBox<String> cmbApuestaTipo = new JComboBox<>(new String[]{"Color", "Paridad"});
    // Usamos los nombres de la etiqueta (String) de las clases concretas
    private final JComboBox<String> cmbApuestaColor = new JComboBox<>(new String[]{"ROJO", "NEGRO"});
    private final JComboBox<String> cmbApuestaParidad = new JComboBox<>(new String[]{"PAR", "IMPAR"});
    private final JTextField txtMonto = new JTextField("100", 10);
    private final JButton btnGirar = new JButton("Girar");
    private final JButton btnVolver = new JButton("Volver al Menú");
    private final JLabel lblResultado = new JLabel("Haz tu apuesta y gira la ruleta.");

    // CONSTRUCTOR
    public VentanaRuleta(SessionController sessionController) {
        this.sessionController = sessionController;
        // La Vista crea su propio controlador del juego, pasándole la sesión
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
                // Pasa el controlador a la ventana del menú
                VentanaMenu ventanaMenu = new VentanaMenu(sessionController);
                ventanaMenu.mostrarVentana();
            }
        });
    }

    private void jugarRonda() {
        try {
            int monto = Integer.parseInt(txtMonto.getText());
            String valorApuestaStr;

            // Determinar el valor de la apuesta seleccionada
            if (Objects.requireNonNull(cmbApuestaTipo.getSelectedItem()).equals("Color")) {
                valorApuestaStr = (String) cmbApuestaColor.getSelectedItem();
            } else {
                valorApuestaStr = (String) cmbApuestaParidad.getSelectedItem();
            }

            // PASO CLAVE 1: Crear el objeto ApuestaBase (usando polimorfismo)
            ApuestaBase apuesta;

            // La vista INSTANCIA la clase concreta según lo que el usuario eligió
            if (valorApuestaStr.equals("ROJO")) {
                apuesta = new ApuestaRojo(monto);
            } else if (valorApuestaStr.equals("NEGRO")) {
                apuesta = new ApuestaNegro(monto);
            } else if (valorApuestaStr.equals("PAR")) {
                apuesta = new ApuestaPar(monto);
            } else if (valorApuestaStr.equals("IMPAR")) {
                apuesta = new ApuestaImpar(monto);
            } else {
                throw new IllegalArgumentException("Tipo de apuesta no reconocido.");
            }

            // PASO CLAVE 2: Llama al controlador pasando el objeto ApuestaBase
            Resultado resultado = ruletaController.jugarRonda(apuesta);

            // Actualiza el saldo en la vista usando el controlador
            actualizarSaldo();

            // PASO CLAVE 3: Muestra el resultado de la ronda usando la etiqueta del Resultado (String)
            String resultadoTexto = "<html>Número de la ruleta: " + resultado.getNumeroGanador() + "<br>" +
                    "Apuesta: " + resultado.getEtiquetaApuesta() + " | Monto: $" + monto + "<br>";
            if (resultado.isAcierto()) {
                resultadoTexto += "<span style='color:green;'>¡GANASTE! (+$" + resultado.getGanancia() + ")</span></html>";
            } else {
                resultadoTexto += "<span style='color:red;'>PERDISTE. (-$" + (-resultado.getGanancia()) + ")</span></html>";
            }
            lblResultado.setText(resultadoTexto);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Por favor, ingresa un monto válido (número).", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            // Captura errores del controlador (ej. saldo insuficiente)
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error de Apuesta", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}