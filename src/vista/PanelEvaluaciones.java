package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class PanelEvaluaciones extends JPanel {

    private JTextField txtNombre;
    private JSpinner spinnerNota;

    private JButton btnAgregar;
    private JButton btnEliminar;

    private JList<String> listaEvaluaciones;
    private DefaultListModel<String> modeloLista;

    private ArrayList<String> evaluaciones;

    public PanelEvaluaciones() {

        setLayout(new BorderLayout(15,15));
        setBorder(new EmptyBorder(15,15,15,15));

        JLabel titulo = new JLabel("EVALUACIONES");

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
                BorderFactory.createTitledBorder("Evaluación")
        );

        panelFormulario.add(new JLabel("Nombre:"));

        txtNombre = new JTextField();

        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Puntaje:"));

        spinnerNota = new JSpinner(
                new SpinnerNumberModel(0,0,100,1)
        );

        panelFormulario.add(spinnerNota);

        btnAgregar = new JButton("Registrar");
        btnEliminar = new JButton("Eliminar");

        panelFormulario.add(btnAgregar);
        panelFormulario.add(btnEliminar);

        JTextArea info = new JTextArea();

        info.setText(
                "Evaluaciones teóricas\n" +
                        "• Registro de notas\n" +
                        "• Seguimiento\n" +
                        "• Reportes"
        );

        info.setEditable(false);

        panelFormulario.add(info);

        JPanel panelDerecho = new JPanel(
                new BorderLayout(10,10)
        );

        panelDerecho.setBorder(
                BorderFactory.createTitledBorder("Resultados")
        );

        evaluaciones = new ArrayList<>();

        modeloLista = new DefaultListModel<>();

        listaEvaluaciones = new JList<>(modeloLista);

        panelDerecho.add(
                new JScrollPane(listaEvaluaciones),
                BorderLayout.CENTER
        );

        panelCentro.add(panelFormulario);
        panelCentro.add(panelDerecho);

        add(panelCentro, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {

            String evaluacion =
                    txtNombre.getText() +
                            " | Nota: " +
                            spinnerNota.getValue();

            evaluaciones.add(evaluacion);

            actualizarLista();
        });

        btnEliminar.addActionListener(e -> {

            String seleccionado =
                    listaEvaluaciones.getSelectedValue();

            if (seleccionado != null) {

                evaluaciones.remove(seleccionado);

                actualizarLista();
            }
        });
    }

    private void actualizarLista() {

        modeloLista.clear();

        for (String evaluacion : evaluaciones) {
            modeloLista.addElement(evaluacion);
        }
    }
}