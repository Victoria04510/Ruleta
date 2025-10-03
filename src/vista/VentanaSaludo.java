package vista;

import javax.swing.*;
import java.awt.FlowLayout;

public class VentanaSaludo {

    private final JFrame frame = new JFrame("Bienvenido");
    private final JLabel lblSaludo;

    public VentanaSaludo(String nombreUsuario) {
        this.lblSaludo = new JLabel("¡Bienvenido al Casino Black Cat, " + nombreUsuario + "!");

        configurarVentana();
    }

    private void configurarVentana() {
        frame.setLayout(new FlowLayout());
        frame.add(lblSaludo);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 100);
        frame.setLocationRelativeTo(null); // Centrar la ventana
    }

    public void mostrarVentana() {
        frame.setVisible(true);
    }
}