import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class prueba {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Formulario con botón");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());

            JButton boton = new JButton("Haz clic");
            boton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Botón pulsado"));

            frame.add(boton);
            frame.setSize(300, 120);
            frame.setLocationRelativeTo(null); // centra la ventana
            frame.setVisible(true);
        });
    }
}
