package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class PanelUsuarios extends JPanel {

    private JTextField txtNombre;
    private JTextField txtCedula;
    private JTextField txtCorreo;
    private JTextField txtDireccion;

    private JComboBox<String> comboPerfil;

    private JButton btnAgregar;
    private JButton btnActualizar;
    private JButton btnEliminar;

    private JList<String> listaUsuarios;
    private DefaultListModel<String> modeloLista;

    private JLabel lblCantidad;

    private ArrayList<String> usuarios;

    public PanelUsuarios() {

        setLayout(new BorderLayout(15,15));
        setBorder(new EmptyBorder(15,15,15,15));

        JLabel titulo = new JLabel("GESTIÓN DE USUARIOS");

        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        add(titulo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(
                new GridLayout(1,2,15,15)
        );

        JPanel panelFormulario = new JPanel();

        panelFormulario.setLayout(
                new GridLayout(12,1,10,10)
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

        panelFormulario.add(new JLabel("Correo Electrónico:"));

        txtCorreo = new JTextField();
        panelFormulario.add(txtCorreo);

        panelFormulario.add(new JLabel("Dirección:"));

        txtDireccion = new JTextField();
        panelFormulario.add(txtDireccion);

        panelFormulario.add(new JLabel("Tipo de Perfil:"));

        comboPerfil = new JComboBox<>();

        comboPerfil.addItem("Aspirante");
        comboPerfil.addItem("Evaluador");
        comboPerfil.addItem("Administrador");

        panelFormulario.add(comboPerfil);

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
                "Módulo de gestión de usuarios\n" +
                        "• Registro digital\n" +
                        "• Administración de perfiles\n" +
                        "• CRUD completo"
        );

        info.setEditable(false);

        panelFormulario.add(info);

        JPanel panelDerecho = new JPanel(
                new BorderLayout(10,10)
        );

        panelDerecho.setBorder(
                BorderFactory.createTitledBorder("Lista de Usuarios")
        );

        usuarios = new ArrayList<>();

        modeloLista = new DefaultListModel<>();

        listaUsuarios = new JList<>(modeloLista);

        panelDerecho.add(
                new JScrollPane(listaUsuarios),
                BorderLayout.CENTER
        );

        lblCantidad = new JLabel("Usuarios registrados: 0");

        lblCantidad.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        panelDerecho.add(lblCantidad, BorderLayout.NORTH);

        panelCentro.add(panelFormulario);
        panelCentro.add(panelDerecho);

        add(panelCentro, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {

            String nombre = txtNombre.getText();
            String cedula = txtCedula.getText();
            String correo = txtCorreo.getText();
            String direccion = txtDireccion.getText();

            if (!cedula.matches("^(17|09)\\d{8}$")) {

                JOptionPane.showMessageDialog(
                        null,
                        "La cédula debe comenzar con 17 o 09 y tener 10 dígitos"
                );

                return;
            }

            String perfil =
                    comboPerfil.getSelectedItem().toString();

            String usuario =
                    nombre +
                            " | CI: " + cedula +
                            " | " + correo +
                            " | " + direccion +
                            " | " + perfil;

            usuarios.add(usuario);

            actualizarLista();

            limpiarCampos();
        });

        btnEliminar.addActionListener(e -> {

            String seleccionado =
                    listaUsuarios.getSelectedValue();

            if (seleccionado == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Seleccione un usuario"
                );

                return;
            }

            usuarios.remove(seleccionado);

            actualizarLista();
        });

        btnActualizar.addActionListener(e -> {

            int indice =
                    listaUsuarios.getSelectedIndex();

            if (indice == -1) {

                JOptionPane.showMessageDialog(
                        null,
                        "Seleccione un usuario"
                );

                return;
            }

            String nombre = txtNombre.getText();
            String cedula = txtCedula.getText();
            String correo = txtCorreo.getText();
            String direccion = txtDireccion.getText();

            String perfil =
                    comboPerfil.getSelectedItem().toString();

            String usuarioActualizado =
                    nombre +
                            " | CI: " + cedula +
                            " | " + correo +
                            " | " + direccion +
                            " | " + perfil;

            usuarios.set(indice, usuarioActualizado);

            actualizarLista();

            limpiarCampos();
        });

        listaUsuarios.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                String seleccionado =
                        listaUsuarios.getSelectedValue();

                if (seleccionado != null) {

                    String[] datos =
                            seleccionado.split(" \\| ");

                    txtNombre.setText(datos[0]);

                    txtCedula.setText(
                            datos[1].replace("CI: ", "")
                    );

                    txtCorreo.setText(datos[2]);

                    txtDireccion.setText(datos[3]);

                    comboPerfil.setSelectedItem(datos[4]);
                }
            }
        });
    }

    private void actualizarLista() {

        modeloLista.clear();

        for (String usuario : usuarios) {
            modeloLista.addElement(usuario);
        }

        lblCantidad.setText(
                "Usuarios registrados: " + usuarios.size()
        );
    }

    private void limpiarCampos() {

        txtNombre.setText("");
        txtCedula.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
    }
}