package vista;

import controlador.SessionController;
import modelo.Usuario;
import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// Ya no necesitas importar java.util.ArrayList o List.

public class VentanaLogin {

    // NUEVO: La instancia del controlador de sesión inyectada.
    private final SessionController sessionController;

    private final JFrame frame = new JFrame("Login Casino Black Cat");
    private final JLabel lblUsuario = new JLabel("Usuario:");
    private final JTextField txtUsuario = new JTextField(15);
    private final JLabel lblClave = new JLabel("Clave:");
    private final JPasswordField txtClave = new JPasswordField(15);
    private final JButton btnIngresar = new JButton("Ingresar");
    private final JButton btnRegistrar = new JButton("Registrar");

    // CONSTRUCTOR CORREGIDO: Solo acepta SessionController
    public VentanaLogin(SessionController sessionController) {
        this.sessionController = sessionController; // Guardamos la instancia

        configurarVentana();
        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirRegistro();
            }
        });
    }

    private void configurarVentana() {
        frame.setLayout(new FlowLayout());

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.add(lblUsuario);
        panel.add(txtUsuario);
        panel.add(lblClave);
        panel.add(txtClave);
        panel.add(btnIngresar);
        panel.add(btnRegistrar);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }

    private void login() {
        String u = txtUsuario.getText();
        String p = new String(txtClave.getPassword());

        // **DELEGACIÓN**: Llama al controlador para que se encargue de la lógica.
        if (sessionController.iniciarSesion(u, p)) {
            JOptionPane.showMessageDialog(frame, "¡Login exitoso! Bienvenido, " + sessionController.getNombreUsuario() + ".");
            frame.dispose();

            // Pasa el mismo controlador a la siguiente ventana.
            VentanaMenu ventanaMenu = new VentanaMenu(sessionController);
            ventanaMenu.mostrarVentana();
        } else {
            JOptionPane.showMessageDialog(frame, "Credenciales incorrectas. Inténtalo de nuevo.", "Error de Login", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirRegistro() {
        frame.dispose();
        // Pasa el controlador a la VentanaRegistro.
        VentanaRegistro ventanaRegistro = new VentanaRegistro(sessionController);
        ventanaRegistro.mostrarVentana();
    }
}