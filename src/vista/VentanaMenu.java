package vista;

import controlador.SessionController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// --- IMPORTACIONES NECESARIAS ---
import vista.VentanaLogin;
import vista.VentanaRuleta;
import vista.VentanaPerfil;
import vista.VentanaHistorial;
// ------------------------------

public class VentanaMenu {

    private final JFrame frame = new JFrame("Menú Principal - Casino Black Cat");
    private final SessionController sessionController;

    // Atributos de la interfaz
    private final JButton btnJugar = new JButton("Jugar");
    private final JButton btnPerfil = new JButton("Perfil");
    private final JButton btnHistorial = new JButton("Historial");
    private final JButton btnSalir = new JButton("Cerrar Sesión");
    private final JLabel lblMensaje = new JLabel("Bienvenido al menú principal. Usa las opciones de la izquierda.");
    private final JLabel lblSaldo = new JLabel();

    // CONSTRUCTOR CORREGIDO: Recibe el SessionController
    public VentanaMenu(SessionController sessionController) {
        this.sessionController = sessionController;
        configurarVentana();
        accionesBotones();
        actualizarSaldo();
    }

    private void configurarVentana() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(4, 1, 10, 10));
        panelBotones.add(btnJugar);
        panelBotones.add(btnPerfil);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnSalir);

        JPanel panelContenido = new JPanel();
        panelContenido.setLayout(new BorderLayout(5, 5));
        panelContenido.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelContenido.add(lblMensaje, BorderLayout.NORTH);
        panelContenido.add(lblSaldo, BorderLayout.SOUTH);

        frame.add(panelBotones, BorderLayout.WEST);
        frame.add(panelContenido, BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    // Método público para que VentanaPerfil actualice el saldo
    public void actualizarSaldo() {
        lblSaldo.setText("Su saldo actual es: $" + sessionController.getSaldoActual());
    }

    private void accionesBotones() {
        btnJugar.addActionListener(e -> {
            // Pasa el controlador a la siguiente vista
            VentanaRuleta ventanaRuleta = new VentanaRuleta(sessionController);
            ventanaRuleta.mostrarVentana();
            frame.dispose();
        });

        btnPerfil.addActionListener(e -> {
            // Crea y muestra la ventana de perfil
            VentanaPerfil ventanaPerfil = new VentanaPerfil(sessionController, this);
            ventanaPerfil.mostrarVentana();
        });

        btnSalir.addActionListener(e -> {
            sessionController.cerrarSesion();
            frame.dispose();
            VentanaLogin ventanaLogin = new VentanaLogin(sessionController);
            ventanaLogin.mostrarVentana();
        });

        // CORRECCIÓN FINAL: Acción para mostrar la VentanaHistorial
        btnHistorial.addActionListener(e -> {
            // Llama a la nueva VentanaHistorial, pasando el controlador
            VentanaHistorial ventanaHistorial = new VentanaHistorial(sessionController);
            ventanaHistorial.mostrarVentana();
        });
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}