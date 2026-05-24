package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.LinkedList;
import java.util.Queue;

public class PanelTurnos extends JPanel {

    private JTextField txtNombre;
    private JTextField txtCedula;

    private JComboBox<String> comboLicencia;
    private JComboBox<String> comboAgencia;

    private JSpinner spinnerHora;

    private JButton btnAgregar;
    private JButton btnAtender;
    private JButton btnCancelar;

    private JList<String> listaTurnos;
    private DefaultListModel<String> modeloLista;

    private JLabel lblCantidad;

    private Queue<String> colaTurnos;

    public PanelTurnos() {

        setLayout(new BorderLayout(15,15));
        setBorder(new EmptyBorder(15,15,15,15));

        JLabel titulo = new JLabel("GESTIÓN DE TURNOS");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        add(titulo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new GridLayout(1,2,15,15));

        JPanel panelFormulario = new JPanel();

        panelFormulario.setLayout(
                new GridLayout(10,1,10,10)
        );

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder("Datos del Usuario")
        );

        panelFormulario.add(new JLabel("Nombre Completo:"));

        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Cédula:"));

        txtCedula = new JTextField();
        panelFormulario.add(txtCedula);

        panelFormulario.add(new JLabel("Tipo de Licencia:"));

        comboLicencia = new JComboBox<>();

        comboLicencia.addItem("Tipo B");
        comboLicencia.addItem("Tipo C");
        comboLicencia.addItem("Tipo D");

        panelFormulario.add(comboLicencia);

        panelFormulario.add(new JLabel("Agencia:"));

        comboAgencia = new JComboBox<>();

        comboAgencia.addItem("Quito Norte");
        comboAgencia.addItem("Quito Sur");
        comboAgencia.addItem("Tumbaco");

        panelFormulario.add(comboAgencia);

        panelFormulario.add(new JLabel("Hora del Turno:"));

        spinnerHora = new JSpinner(
                new SpinnerNumberModel(8,0,23,1)
        );

        panelFormulario.add(spinnerHora);

        JPanel panelBotones = new JPanel(
                new GridLayout(1,3,10,10)
        );

        btnAgregar = new JButton("Agregar");
        btnAtender = new JButton("Atender");
        btnCancelar = new JButton("Cancelar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnAtender);
        panelBotones.add(btnCancelar);

        JPanel panelDerecho = new JPanel(
                new BorderLayout(10,10)
        );

        panelDerecho.setBorder(
                BorderFactory.createTitledBorder("Cola de Turnos")
        );

        colaTurnos = new LinkedList<>();

        modeloLista = new DefaultListModel<>();

        listaTurnos = new JList<>(modeloLista);

        panelDerecho.add(
                new JScrollPane(listaTurnos),
                BorderLayout.CENTER
        );

        lblCantidad = new JLabel("Turnos en espera: 0");
        lblCantidad.setHorizontalAlignment(SwingConstants.CENTER);

        panelDerecho.add(lblCantidad, BorderLayout.NORTH);

        JTextArea info = new JTextArea();

        info.setText(
                "Sistema de atención de licencias\n" +
                        "• FIFO para turnos\n" +
                        "• Gestión digital\n" +
                        "• Optimización de colas"
        );

        info.setEditable(false);

        panelDerecho.add(info, BorderLayout.SOUTH);

        panelCentro.add(panelFormulario);
        panelCentro.add(panelDerecho);

        add(panelCentro, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> {

            String nombre = txtNombre.getText();
            String cedula = txtCedula.getText();

            if (!cedula.matches("^(17|09)\\d{8}$")) {

                JOptionPane.showMessageDialog(
                        null,
                        "La cédula debe comenzar con 17 o 09 y tener 10 dígitos"
                );

                return;
            }

            String licencia =
                    comboLicencia.getSelectedItem().toString();

            String agencia =
                    comboAgencia.getSelectedItem().toString();

            int hora = (int) spinnerHora.getValue();

            String turno =
                    nombre +
                            " | CI: " + cedula +
                            " | " + licencia +
                            " | " + agencia +
                            " | " + hora + ":00";

            colaTurnos.offer(turno);

            actualizarLista();

            txtNombre.setText("");
            txtCedula.setText("");
        });

        btnAtender.addActionListener(e -> {

            if (colaTurnos.isEmpty()) {

                JOptionPane.showMessageDialog(
                        null,
                        "No hay turnos en espera"
                );

                return;
            }

            String atendido = colaTurnos.poll();

            JOptionPane.showMessageDialog(
                    null,
                    "Turno atendido:\n" + atendido
            );

            actualizarLista();
        });

        btnCancelar.addActionListener(e -> {

            String seleccionado = listaTurnos.getSelectedValue();

            if (seleccionado == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Seleccione un turno"
                );

                return;
            }

            colaTurnos.remove(seleccionado);

            actualizarLista();

            JOptionPane.showMessageDialog(
                    null,
                    "Turno cancelado"
            );
        });
    }

    private void actualizarLista() {

        modeloLista.clear();

        for (String turno : colaTurnos) {
            modeloLista.addElement(turno);
        }

        lblCantidad.setText(
                "Turnos en espera: " + colaTurnos.size()
        );
    }
}