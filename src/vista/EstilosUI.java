package vista;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class EstilosUI {

    public static Font fuenteTitulo() {
        return new Font("Segoe UI", Font.BOLD, 26);
    }

    public static Font fuenteTexto() {
        return new Font("Segoe UI", Font.PLAIN, 15);
    }

    public static Font fuenteBoton() {
        return new Font("Segoe UI", Font.BOLD, 14);
    }

    public static Color colorPrincipal() {
        return new Color(33, 150, 243);
    }

    public static Color colorFondo() {
        return new Color(245, 247, 250);
    }

    public static Color colorBoton() {
        return new Color(25, 118, 210);
    }

    public static Border bordePanel() {

        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220),1),
                BorderFactory.createEmptyBorder(10,10,10,10)
        );
    }

    public static void estilizarBoton(JButton boton) {

        boton.setBackground(colorBoton());
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(fuenteBoton());
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}