package vista;

import controlador.SessionController;
import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaRegistro {
    private final SessionController sessionController;
    private final JFrame frame = new JFrame("Registro de Usuario");
    private final JLabel lblUsuario = new JLabel("Usuario:");
    private final JTextField txtUsuario = new JTextField(15);
    private final JLabel lblClave = new JLabel("Clave:");
    private final JPasswordField txtClave = new JPasswordField(15);
    private final JLabel lblNombre = new JLabel("Nombre Completo:");
    private final JTextField txtNombre = new JTextField(15);
    private final JButton btnRegistrar = new JButton("Registrar");

    public VentanaRegistro(SessionController sessionController) {
        this.sessionController = sessionController;
        configurarVentana();

        btnRegistrar.addActionListener(e -> registrarUsuario());
    }

    private void configurarVentana() {
        frame.setLayout(new FlowLayout());
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.add(lblUsuario);
        panel.add(txtUsuario);
        panel.add(lblClave);
        panel.add(txtClave);
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(new JLabel(""));
        panel.add(btnRegistrar);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }

    private void registrarUsuario() {
        String u = txtUsuario.getText().trim();
        String p = new String(txtClave.getPassword()).trim();
        String n = txtNombre.getText().trim();

        // CAMBIO (Caso 1): Validación de campos vacíos en la Vista
        if (u.isEmpty() || p.isEmpty() || n.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Todos los campos son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Intentamos registrar. El controlador lanzará excepción si el usuario ya existe.
            sessionController.registrarUsuario(u, p, n);

            JOptionPane.showMessageDialog(frame, "¡Usuario registrado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            frame.dispose();
            VentanaLogin ventanaLogin = new VentanaLogin(sessionController);
            ventanaLogin.mostrarVentana();

        } catch (IllegalStateException | IllegalArgumentException ex) {
            // Capturamos la excepción de negocio (usuario duplicado o datos inválidos)
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error de Registro", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Ocurrió un error inesperado.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}