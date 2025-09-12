import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaMenu {

    private final JFrame frame = new JFrame("Menú Principal - Casino Black Cat");
    private final JButton btnJugar = new JButton("Jugar");
    private final JButton btnHistorial = new JButton("Historial");
    private final JButton btnSalir = new JButton("Salir");
    private final JLabel lblMensaje = new JLabel("Bienvenido al menú principal. \n Usa las opciones de la izquierda.");

    public VentanaMenu() {
        configurarVentana();
        accionesBotones();
    }

    private void configurarVentana() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(4, 1, 10, 10));
        panelBotones.add(btnJugar);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnSalir);

        JPanel panelContenido = new JPanel();
        panelContenido.add(lblMensaje);

        frame.add(panelBotones, BorderLayout.WEST);
        frame.add(panelContenido, BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    private void accionesBotones() {
        btnJugar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                VentanaRuleta ventanaRuleta = new VentanaRuleta();
                ventanaRuleta.mostrarVentana();
                frame.dispose();
            }
        });

        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                VentanaLogin ventanaLogin = new VentanaLogin();
                ventanaLogin.mostrarVentana();
            }
        });

        btnHistorial.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "La ventana de historial se implementará en una futura actualización.");
            }
        });
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}