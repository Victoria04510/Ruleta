import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaRegistro {

    private final JFrame frame = new JFrame("Registro de Usuario");
    private final JLabel lblUsuario = new JLabel("Usuario:");
    private final JTextField txtUsuario = new JTextField(15);
    private final JLabel lblClave = new JLabel("Clave:");
    private final JPasswordField txtClave = new JPasswordField(15);
    private final JLabel lblNombre = new JLabel("Nombre Completo:");
    private final JTextField txtNombre = new JTextField(15);
    private final JButton btnRegistrar = new JButton("Registrar");

    public VentanaRegistro() {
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
        frame.pack(); // Ajusta el tamaño de la ventana a los componentes
        frame.setLocationRelativeTo(null); // Centra la ventana en la pantalla
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }

    private void registrarUsuario() {
        String u = txtUsuario.getText().trim();
        String p = new String(txtClave.getPassword()).trim();
        String n = txtNombre.getText().trim();

        if (u.isEmpty() || p.isEmpty() || n.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Todos los campos deben estar completos.", "Error de Registro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario nuevoUsuario = new Usuario(u, p, n);
        VentanaLogin.USUARIOS.add(nuevoUsuario);

        JOptionPane.showMessageDialog(frame, "¡Usuario registrado exitosamente! Ahora puedes iniciar sesión.", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);

        frame.dispose();
        VentanaLogin ventanaLogin = new VentanaLogin();
        ventanaLogin.mostrarVentana();
    }
}