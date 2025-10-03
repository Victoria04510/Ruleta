package vista;

import controlador.SessionController; // Importar el controlador de sesión
import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaRegistro {

    // NUEVO: La instancia del controlador de sesión inyectada
    private final SessionController sessionController;

    private final JFrame frame = new JFrame("Registro de Usuario");
    private final JLabel lblUsuario = new JLabel("Usuario:");
    private final JTextField txtUsuario = new JTextField(15);
    private final JLabel lblClave = new JLabel("Clave:");
    private final JPasswordField txtClave = new JPasswordField(15);
    private final JLabel lblNombre = new JLabel("Nombre Completo:");
    private final JTextField txtNombre = new JTextField(15);
    private final JButton btnRegistrar = new JButton("Registrar");

    // CONSTRUCTOR MODIFICADO: Recibe el SessionController
    public VentanaRegistro(SessionController sessionController) {
        this.sessionController = sessionController;
        configurarVentana();

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarUsuario();
            }
        });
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

        try {
            // **DELEGACIÓN**: Llama al controlador para que se encargue de la lógica de registro.
            if (sessionController.registrarUsuario(u, p, n)) {
                JOptionPane.showMessageDialog(frame, "¡Usuario registrado exitosamente! Ahora puedes iniciar sesión.", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
                frame.dispose();
                // Regresa a la ventana de login, pasando el mismo controlador.
                VentanaLogin ventanaLogin = new VentanaLogin(sessionController);
                ventanaLogin.mostrarVentana();
            } else {
                JOptionPane.showMessageDialog(frame, "Error: El nombre de usuario '" + u + "' ya está registrado.", "Error de Registro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage(), "Error de Registro", JOptionPane.ERROR_MESSAGE);
        }
    }
}