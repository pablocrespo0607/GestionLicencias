package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Stack;

public class PanelHistorial extends JPanel {

    private JTextField txtEvento;

    private JButton btnAgregar;
    private JButton btnEliminar;

    private JList<String> listaHistorial;
    private DefaultListModel<String> modeloLista;

    private Stack<String> historial;

    public PanelHistorial() {

        setLayout(new BorderLayout(15,15));
        setBorder(new EmptyBorder(15,15,15,15));

        JLabel titulo = new JLabel("HISTORIAL");

        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        add(titulo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(
                new GridLayout(1,2,15,15)
        );

        JPanel panelFormulario = new JPanel(
                new GridLayout(8,1,10,10)
        );

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder("Nuevo Evento")
        );

        panelFormulario.add(new JLabel("Evento:"));

        txtEvento = new JTextField();

        panelFormulario.add(txtEvento);

        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar Último");

        panelFormulario.add(btnAgregar);
        panelFormulario.add(btnEliminar);

        JTextArea info = new JTextArea();

        info.setText(
                "Historial del conductor\n" +
                        "• Stack\n" +
                        "• LIFO\n" +
                        "• Seguimiento"
        );

        info.setEditable(false);

        panelFormulario.add(info);

        JPanel panelDerecho = new JPanel(
                new BorderLayout(10,10)
        );

        panelDerecho.setBorder(
                BorderFactory.createTitledBorder("Historial")
        );

        historial = new Stack<>();

        modeloLista = new DefaultListModel<>();

        listaHistorial = new JList<>(modeloLista);

        panelDerecho.add(
                new JScrollPane(listaHistorial),
                BorderLayout.CENTER
        );

        panelCentro.add(panelFormulario);
        panelCentro.add(panelDerecho);

        add(panelCentro, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {

            historial.push(txtEvento.getText());

            actualizarLista();

            txtEvento.setText("");
        });

        btnEliminar.addActionListener(e -> {

            if (!historial.isEmpty()) {

                historial.pop();

                actualizarLista();
            }
        });
    }

    private void actualizarLista() {

        modeloLista.clear();

        for (String evento : historial) {
            modeloLista.addElement(evento);
        }
    }
}