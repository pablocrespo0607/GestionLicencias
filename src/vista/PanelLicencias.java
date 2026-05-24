package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class PanelLicencias extends JPanel {

    private JTextField txtNombre;
    private JTextField txtCedula;

    private JComboBox<String> comboTipo;

    private JButton btnAgregar;
    private JButton btnActualizar;
    private JButton btnEliminar;

    private JList<String> listaLicencias;
    private DefaultListModel<String> modeloLista;

    private ArrayList<String> licencias;

    public PanelLicencias() {

        setLayout(new BorderLayout(15,15));
        setBorder(new EmptyBorder(15,15,15,15));

        JLabel titulo = new JLabel("GESTIÓN DE LICENCIAS");

        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        add(titulo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(
                new GridLayout(1,2,15,15)
        );

        JPanel panelFormulario = new JPanel(
                new GridLayout(10,1,10,10)
        );

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder("Datos")
        );

        panelFormulario.add(new JLabel("Nombre:"));

        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Cédula:"));

        txtCedula = new JTextField();
        panelFormulario.add(txtCedula);

        panelFormulario.add(new JLabel("Tipo de Licencia:"));

        comboTipo = new JComboBox<>();

        comboTipo.addItem("Tipo B");
        comboTipo.addItem("Tipo C");
        comboTipo.addItem("Tipo D");

        panelFormulario.add(comboTipo);

        JPanel panelBotones = new JPanel(
                new GridLayout(1,3,10,10)
        );

        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);

        panelFormulario.add(panelBotones);

        JTextArea info = new JTextArea();

        info.setText(
                "Gestión de licencias\n" +
                        "• Emisión\n" +
                        "• Renovación\n" +
                        "• Actualización"
        );

        info.setEditable(false);

        panelFormulario.add(info);

        JPanel panelDerecho = new JPanel(
                new BorderLayout(10,10)
        );

        panelDerecho.setBorder(
                BorderFactory.createTitledBorder("Licencias")
        );

        licencias = new ArrayList<>();

        modeloLista = new DefaultListModel<>();

        listaLicencias = new JList<>(modeloLista);

        panelDerecho.add(
                new JScrollPane(listaLicencias),
                BorderLayout.CENTER
        );

        panelCentro.add(panelFormulario);
        panelCentro.add(panelDerecho);

        add(panelCentro, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {

            String licencia =
                    txtNombre.getText() +
                            " | " +
                            txtCedula.getText() +
                            " | " +
                            comboTipo.getSelectedItem();

            licencias.add(licencia);

            actualizarLista();
        });

        btnEliminar.addActionListener(e -> {

            String seleccionado =
                    listaLicencias.getSelectedValue();

            if (seleccionado != null) {

                licencias.remove(seleccionado);

                actualizarLista();
            }
        });

        btnActualizar.addActionListener(e -> {

            int indice =
                    listaLicencias.getSelectedIndex();

            if (indice != -1) {

                String licencia =
                        txtNombre.getText() +
                                " | " +
                                txtCedula.getText() +
                                " | " +
                                comboTipo.getSelectedItem();

                licencias.set(indice, licencia);

                actualizarLista();
            }
        });
    }

    private void actualizarLista() {

        modeloLista.clear();

        for (String licencia : licencias) {
            modeloLista.addElement(licencia);
        }
    }
}