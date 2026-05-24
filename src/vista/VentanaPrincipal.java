package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private JTabbedPane pestañas;

    public VentanaPrincipal() {

        setTitle("Sistema de Gestión de Licencias");

        setSize(1200, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        getContentPane().setBackground(
                EstilosUI.colorFondo()
        );

        iniciarComponentes();

        setVisible(true);
    }

    private void iniciarComponentes() {

        pestañas = new JTabbedPane();

        pestañas.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        pestañas.setBackground(Color.WHITE);

        pestañas.setForeground(
                EstilosUI.colorPrincipal()
        );

        pestañas.addTab(
                "👤 Usuarios",
                new PanelUsuarios()
        );

        pestañas.addTab(
                "📅 Turnos",
                new PanelTurnos()
        );

        pestañas.addTab(
                "🪪 Licencias",
                new PanelLicencias()
        );

        pestañas.addTab(
                "📝 Evaluaciones",
                new PanelEvaluaciones()
        );

        pestañas.addTab(
                "📚 Historial",
                new PanelHistorial()
        );

        add(pestañas, BorderLayout.CENTER);
    }
}