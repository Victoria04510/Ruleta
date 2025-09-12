import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class VentanaLogin {

    public static final List<Usuario> USUARIOS = new ArrayList<>();

    private final JFrame frame = new JFrame("Login Casino Black Cat");
    private final JLabel lblUsuario = new JLabel("Usuario:");
    private final JTextField txtUsuario = new JTextField(15);
    private final JLabel lblClave = new JLabel("Clave:");
    private final JPasswordField txtClave = new JPasswordField(15);
    private final JButton btnIngresar = new JButton("Ingresar");
    private final JButton btnRegistrar = new JButton("Registrar");

    public VentanaLogin() {
        inicializarUsuarios();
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

    private void inicializarUsuarios() {
        USUARIOS.add(new Usuario("donnie", "donnie123", "Don Donnie"));
        USUARIOS.add(new Usuario("jugador1", "123", "Jugador Pro"));
        USUARIOS.add(new Usuario("hacker", "hacker2025", "Hacker Con Malas Intenciones"));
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

        Usuario usuarioEncontrado = validarCredenciales(u, p);

        if (usuarioEncontrado != null) {
            JOptionPane.showMessageDialog(frame, "¡Login exitoso! Bienvenido, " + usuarioEncontrado.getNombre() + ".");
            frame.dispose();
            // Llama a la nueva ventana del menú principal
            VentanaMenu ventanaMenu = new VentanaMenu();
            ventanaMenu.mostrarVentana();
        } else {
            JOptionPane.showMessageDialog(frame, "Credenciales incorrectas. Inténtalo de nuevo.", "Error de Login", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Usuario validarCredenciales(String u, String p) {
        for (Usuario usuario : USUARIOS) {
            if (usuario.validarCredenciales(u, p)) {
                return usuario;
            }
        }
        return null;
    }

    private void abrirRegistro() {
        frame.dispose();
        VentanaRegistro ventanaRegistro = new VentanaRegistro();
        ventanaRegistro.mostrarVentana();
    }
}