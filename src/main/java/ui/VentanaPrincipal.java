package ui;

import data.Gestor;
import data.GestorDatos;
import interfaces.Registrable;
import model.clientes.Cliente;
import model.comun.Direccion;
import model.comun.Rut;
import model.contratistas.Alojamientos;
import model.contratistas.ColaboradoresExternos;
import model.contratistas.Proveedores;
import model.personal.Guias;
import model.personal.OperadorLocal;
import model.personal.Personal;
import model.serviciosTours.ExcursionPersonalizada;
import model.serviciosTours.PaseosLacustres;
import model.serviciosTours.RutasCulturales;
import model.serviciosTours.ToursGastronomicos;
import util.RutInvalidoException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Ventana principal en Swing. Convive con el Main.java de consola —
 * ninguno de los dos depende del otro, ambos usan la misma capa de
 * datos (GestorDatos, Gestor<Registrable>, los modelos).
 *
 **/
public class VentanaPrincipal extends JFrame {

    private final GestorDatos gestorDatos = new GestorDatos();
    private final Gestor<Registrable> gestorServicios = new Gestor<>();
    private final Gestor<Registrable> gestorPersonal = new Gestor<>();
    private final Gestor<Registrable> gestorContratistas = new Gestor<>();
    private final Gestor<Registrable> gestorClientes = new Gestor<>();

    public VentanaPrincipal() {
        super("Llanquihue Tours");
        cargarTodo();

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                guardarTodo();
                dispose();
                System.exit(0);
            }
        });

        JTabbedPane pestañas = new JTabbedPane(); //JTabbedPane nos permite hacer varias pestañas seleccionables.
        pestañas.addTab("Servicios", crearPestanaServicios());
        pestañas.addTab("Personal", crearPestanaPersonal());
        pestañas.addTab("Contratistas", crearPestanaContratistas());
        pestañas.addTab("Clientes", crearPestanaClientes());

        add(pestañas);
        setSize(950, 620);
        setMinimumSize(new Dimension(700, 450));
        setLocationRelativeTo(null);
    }

    // =========================================================
    // Carga / guardado general
    // =========================================================

    private void cargarTodo() {
        gestorDatos.cargarTodos(gestorServicios);
        gestorDatos.cargarTodoElPersonal(gestorPersonal);
        gestorDatos.cargarTodosLosContratistas(gestorContratistas);
        gestorDatos.cargarClientes(gestorClientes);
    }

    private void guardarTodo() {
        gestorDatos.guardarTodos(gestorServicios.obtenerLista());
        gestorDatos.guardarTodoElPersonal(gestorPersonal.obtenerLista());
        gestorDatos.guardarTodosLosContratistas(gestorContratistas.obtenerLista());
        gestorDatos.guardarClientes(filtrarClientes(gestorClientes.obtenerLista()));
    }

    private List<Cliente> filtrarClientes(List<Registrable> lista) {
        List<Cliente> clientes = new ArrayList<>();
        for (Registrable r : lista) {
            if (r instanceof Cliente c) clientes.add(c);
        }
        return clientes;
    }

    // =========================================================
    // Pestaña de Servicios (completa)
    // =========================================================

    private JPanel crearPestanaServicios() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // ---- Tabla (centro) ----
        DefaultTableModel modeloTabla = new DefaultTableModel(new Object[]{"Servicio"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(24);

        JTextArea areaDetalle = new JTextArea(6, 30);
        areaDetalle.setEditable(false);
        areaDetalle.setLineWrap(true);
        areaDetalle.setWrapStyleWord(true);
        areaDetalle.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        areaDetalle.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int fila = tabla.getSelectedRow();
            if (fila >= 0 && fila < gestorServicios.obtenerLista().size()) {
                areaDetalle.setText(gestorServicios.obtenerLista().get(fila).mostrarDatos());
            } else {
                areaDetalle.setText("");
            }
        });

        actualizarTabla(modeloTabla, gestorServicios);

        JPanel panelCentro = new JPanel(new BorderLayout(0, 10));
        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Servicios registrados"));

        JScrollPane scrollDetalle = new JScrollPane(areaDetalle);
        scrollDetalle.setBorder(BorderFactory.createTitledBorder("Detalle"));
        scrollDetalle.setPreferredSize(new Dimension(0, 160));

        panelCentro.add(scrollTabla, BorderLayout.CENTER);
        panelCentro.add(scrollDetalle, BorderLayout.SOUTH);

        // ---- Formulario "Agregar" (izquierda) ----
        JComboBox<String> comboTipo = new JComboBox<>(new String[]{
                "Excursión Personalizada", "Paseo Lacustre", "Ruta Cultural", "Tour Gastronómico"
        });

        JTextField campoTipoActividad = new JTextField();
        JTextField campoNombre = new JTextField();
        JTextField campoDuracion = new JTextField();
        JTextField campoPrecio = new JTextField();
        JTextField campoExtra = new JTextField();
        JLabel etiquetaExtra = new JLabel("Tipo de navegación:");

        comboTipo.addActionListener(e -> {
            String seleccion = (String) comboTipo.getSelectedItem();
            String etiqueta = switch (seleccion) {
                case "Paseo Lacustre" -> "Tipo de navegación:";
                case "Ruta Cultural" -> "Número de paradas:";
                case "Tour Gastronómico" -> "Tipo de transporte:";
                default -> null; // Excursión Personalizada no tiene campo extra
            };
            boolean tieneExtra = etiqueta != null;
            etiquetaExtra.setText(etiqueta == null ? "" : etiqueta);
            etiquetaExtra.setVisible(tieneExtra);
            campoExtra.setVisible(tieneExtra);
            campoExtra.setText("");
        });

        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Agregar servicio"));
        panelFormulario.setPreferredSize(new Dimension(260, 0));

        agregarCampoFormulario(panelFormulario, "Tipo de servicio:", comboTipo);
        agregarCampoFormulario(panelFormulario, "Tipo de actividad:", campoTipoActividad);
        agregarCampoFormulario(panelFormulario, "Nombre:", campoNombre);
        agregarCampoFormulario(panelFormulario, "Duración (horas):", campoDuracion);
        agregarCampoFormulario(panelFormulario, "Precio:", campoPrecio);
        agregarCampoFormulario(panelFormulario, etiquetaExtra, campoExtra);

        etiquetaExtra.setVisible(false);
        campoExtra.setVisible(false);

        panelFormulario.add(Box.createVerticalStrut(10));

        JButton botonAgregar = new JButton("Agregar");
        botonAgregar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonAgregar.addActionListener(e -> {
            try {
                String tipoSeleccionado = (String) comboTipo.getSelectedItem();
                String tipoDeActividad = campoTipoActividad.getText();
                String nombre = campoNombre.getText();
                int duracion = parsearEntero(campoDuracion.getText());
                int precio = parsearEntero(campoPrecio.getText());

                Registrable nuevo = switch (tipoSeleccionado) {
                    case "Paseo Lacustre" ->
                            new PaseosLacustres(tipoDeActividad, nombre, duracion, precio, campoExtra.getText());
                    case "Ruta Cultural" ->
                            new RutasCulturales(tipoDeActividad, nombre, duracion, precio, parsearEntero(campoExtra.getText()));
                    case "Tour Gastronómico" ->
                            new ToursGastronomicos(tipoDeActividad, nombre, duracion, precio, campoExtra.getText());
                    default -> new ExcursionPersonalizada(tipoDeActividad, nombre, duracion, precio);
                };

                gestorServicios.agregar(nuevo);
                actualizarTabla(modeloTabla, gestorServicios);
                campoTipoActividad.setText("");
                campoNombre.setText("");
                campoDuracion.setText("");
                campoPrecio.setText("");
                campoExtra.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Duración, precio y número de paradas deben ser números enteros.",
                        "Dato inválido", JOptionPane.ERROR_MESSAGE);
            }
        });
        panelFormulario.add(botonAgregar);

        panelFormulario.add(Box.createVerticalStrut(20));

        JButton botonEliminar = new JButton("Eliminar seleccionado");
        botonEliminar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Selecciona un servicio de la tabla primero.");
                return;
            }
            gestorServicios.obtenerLista().remove(fila);
            actualizarTabla(modeloTabla, gestorServicios);
            areaDetalle.setText("");
        });
        panelFormulario.add(botonEliminar);

        panelFormulario.add(Box.createVerticalStrut(10));

        JButton botonGuardar = new JButton("Guardar cambios");
        botonGuardar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonGuardar.addActionListener(e -> {
            gestorDatos.guardarTodos(gestorServicios.obtenerLista());
            JOptionPane.showMessageDialog(this, "Servicios guardados.");
        });
        panelFormulario.add(botonGuardar);

        panelFormulario.add(Box.createVerticalGlue());

        panel.add(panelFormulario, BorderLayout.WEST);
        panel.add(panelCentro, BorderLayout.CENTER);
        return panel;
    }

    private void actualizarTabla(DefaultTableModel modeloTabla, Gestor<Registrable> gestor) {
        modeloTabla.setRowCount(0);
        for (Registrable r : gestor.obtenerLista()) {
            modeloTabla.addRow(new Object[]{primeraLinea(r.mostrarDatos())});
        }
    }

    // =========================================================
    // Pestaña de Personal
    // =========================================================

    private JPanel crearPestanaPersonal() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        DefaultTableModel modeloTabla = new DefaultTableModel(new Object[]{"Persona"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(24);

        JTextArea areaDetalle = crearAreaDetalle();
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int fila = tabla.getSelectedRow();
            if (fila >= 0 && fila < gestorPersonal.obtenerLista().size()) {
                areaDetalle.setText(gestorPersonal.obtenerLista().get(fila).mostrarDatos());
            } else {
                areaDetalle.setText("");
            }
        });

        actualizarTabla(modeloTabla, gestorPersonal);

        JPanel panelCentro = crearPanelCentro(tabla, areaDetalle, "Personal registrado");

        JComboBox<String> comboTipo = new JComboBox<>(new String[]{
                "Personal genérico", "Guía Turístico", "Operador Local"
        });

        JTextField campoNombre = new JTextField();
        JTextField campoEdad = new JTextField();
        JTextField campoRut = new JTextField();
        JTextField campoCalle = new JTextField();
        JTextField campoNumeroCalle = new JTextField();
        JTextField campoComuna = new JTextField();
        JTextField campoRegion = new JTextField();
        JTextField campoEmail = new JTextField();
        JTextField campoTelefono = new JTextField();
        JTextField campoExtra = new JTextField();
        JLabel etiquetaExtra = new JLabel();

        comboTipo.addActionListener(e -> {
            String seleccion = (String) comboTipo.getSelectedItem();
            String etiqueta = switch (seleccion) {
                case "Guía Turístico" -> "Idiomas:";
                case "Operador Local" -> "Especialidad:";
                default -> null;
            };
            etiquetaExtra.setText(etiqueta == null ? "" : etiqueta);
            etiquetaExtra.setVisible(etiqueta != null);
            campoExtra.setVisible(etiqueta != null);
            campoExtra.setText("");
        });

        JPanel panelFormulario = crearContenedorFormulario("Agregar personal");
        agregarCampoFormulario(panelFormulario, "Tipo:", comboTipo);
        agregarCampoFormulario(panelFormulario, "Nombre:", campoNombre);
        agregarCampoFormulario(panelFormulario, "Edad:", campoEdad);
        agregarCampoFormulario(panelFormulario, "RUT (xxxxxxxx-x):", campoRut);
        agregarCampoFormulario(panelFormulario, "Calle:", campoCalle);
        agregarCampoFormulario(panelFormulario, "Número:", campoNumeroCalle);
        agregarCampoFormulario(panelFormulario, "Comuna:", campoComuna);
        agregarCampoFormulario(panelFormulario, "Región:", campoRegion);
        agregarCampoFormulario(panelFormulario, "Email:", campoEmail);
        agregarCampoFormulario(panelFormulario, "Teléfono:", campoTelefono);
        agregarCampoFormulario(panelFormulario, etiquetaExtra, campoExtra);
        etiquetaExtra.setVisible(false);
        campoExtra.setVisible(false);
        panelFormulario.add(Box.createVerticalStrut(10));

        JButton botonAgregar = new JButton("Agregar");
        botonAgregar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonAgregar.addActionListener(e -> {
            try {
                Rut rut = new Rut(campoRut.getText());
                Direccion direccion = new Direccion(campoCalle.getText(), campoNumeroCalle.getText(),
                        campoComuna.getText(), campoRegion.getText());
                int edad = parsearEntero(campoEdad.getText());
                String tipoSeleccionado = (String) comboTipo.getSelectedItem();

                Registrable nuevo = switch (tipoSeleccionado) {
                    case "Guía Turístico" -> new Guias(campoNombre.getText(), edad, rut, direccion,
                            campoEmail.getText(), campoTelefono.getText(), campoExtra.getText());
                    case "Operador Local" -> new OperadorLocal(campoNombre.getText(), edad, rut, direccion,
                            campoEmail.getText(), campoTelefono.getText(), campoExtra.getText());
                    default -> new Personal(campoNombre.getText(), edad, rut, direccion,
                            campoEmail.getText(), campoTelefono.getText());
                };

                gestorPersonal.agregar(nuevo);
                actualizarTabla(modeloTabla, gestorPersonal);
                limpiarCampos(campoNombre, campoEdad, campoRut, campoCalle, campoNumeroCalle,
                        campoComuna, campoRegion, campoEmail, campoTelefono, campoExtra);
            } catch (NumberFormatException ex) {
                mostrarError("La edad debe ser un número entero.");
            } catch (RutInvalidoException ex) {
                mostrarError(ex.getMessage());
            }
        });
        panelFormulario.add(botonAgregar);
        panelFormulario.add(Box.createVerticalStrut(20));

        JButton botonEliminar = crearBotonEliminarPorFila(tabla, gestorPersonal, modeloTabla, areaDetalle);
        panelFormulario.add(botonEliminar);
        panelFormulario.add(Box.createVerticalStrut(10));

        JButton botonGuardar = new JButton("Guardar cambios");
        botonGuardar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonGuardar.addActionListener(e -> {
            gestorDatos.guardarTodoElPersonal(gestorPersonal.obtenerLista());
            JOptionPane.showMessageDialog(this, "Personal guardado.");
        });
        panelFormulario.add(botonGuardar);
        panelFormulario.add(Box.createVerticalGlue());

        panel.add(panelFormulario, BorderLayout.WEST);
        panel.add(panelCentro, BorderLayout.CENTER);
        return panel;
    }

    // =========================================================
    // Pestaña de Contratistas
    // =========================================================

    private JPanel crearPestanaContratistas() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        DefaultTableModel modeloTabla = new DefaultTableModel(new Object[]{"Contratista"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(24);

        JTextArea areaDetalle = crearAreaDetalle();
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int fila = tabla.getSelectedRow();
            if (fila >= 0 && fila < gestorContratistas.obtenerLista().size()) {
                areaDetalle.setText(gestorContratistas.obtenerLista().get(fila).mostrarDatos());
            } else {
                areaDetalle.setText("");
            }
        });

        actualizarTabla(modeloTabla, gestorContratistas);

        JPanel panelCentro = crearPanelCentro(tabla, areaDetalle, "Contratistas registrados");

        JComboBox<String> comboTipo = new JComboBox<>(new String[]{
                "Colaborador Externo genérico", "Alojamiento", "Proveedor"
        });

        JTextField campoNombreEmpresa = new JTextField();
        JTextField campoRepresentante = new JTextField();
        JTextField campoRut = new JTextField();
        JTextField campoEmail = new JTextField();
        JTextField campoTelefono = new JTextField();
        JTextField campoCalle = new JTextField();
        JTextField campoNumeroCalle = new JTextField();
        JTextField campoComuna = new JTextField();
        JTextField campoRegion = new JTextField();
        JTextField campoExtra = new JTextField();
        JLabel etiquetaExtra = new JLabel();

        comboTipo.addActionListener(e -> {
            String seleccion = (String) comboTipo.getSelectedItem();
            String etiqueta = switch (seleccion) {
                case "Alojamiento" -> "Precio por noche:";
                case "Proveedor" -> "Servicio que ofrece:";
                default -> null;
            };
            etiquetaExtra.setText(etiqueta == null ? "" : etiqueta);
            etiquetaExtra.setVisible(etiqueta != null);
            campoExtra.setVisible(etiqueta != null);
            campoExtra.setText("");
        });

        JPanel panelFormulario = crearContenedorFormulario("Agregar contratista");
        agregarCampoFormulario(panelFormulario, "Tipo:", comboTipo);
        agregarCampoFormulario(panelFormulario, "Nombre de la empresa:", campoNombreEmpresa);
        agregarCampoFormulario(panelFormulario, "Representante:", campoRepresentante);
        agregarCampoFormulario(panelFormulario, "RUT (xxxxxxxx-x):", campoRut);
        agregarCampoFormulario(panelFormulario, "Email:", campoEmail);
        agregarCampoFormulario(panelFormulario, "Teléfono:", campoTelefono);
        agregarCampoFormulario(panelFormulario, "Calle:", campoCalle);
        agregarCampoFormulario(panelFormulario, "Número:", campoNumeroCalle);
        agregarCampoFormulario(panelFormulario, "Comuna:", campoComuna);
        agregarCampoFormulario(panelFormulario, "Región:", campoRegion);
        agregarCampoFormulario(panelFormulario, etiquetaExtra, campoExtra);
        etiquetaExtra.setVisible(false);
        campoExtra.setVisible(false);
        panelFormulario.add(Box.createVerticalStrut(10));

        JButton botonAgregar = new JButton("Agregar");
        botonAgregar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonAgregar.addActionListener(e -> {
            try {
                Rut rut = new Rut(campoRut.getText());
                Direccion direccion = new Direccion(campoCalle.getText(), campoNumeroCalle.getText(),
                        campoComuna.getText(), campoRegion.getText());
                String tipoSeleccionado = (String) comboTipo.getSelectedItem();

                Registrable nuevo = switch (tipoSeleccionado) {
                    case "Alojamiento" -> new Alojamientos(campoNombreEmpresa.getText(), campoRepresentante.getText(),
                            rut, campoEmail.getText(), campoTelefono.getText(), direccion, parsearEntero(campoExtra.getText()));
                    case "Proveedor" -> new Proveedores(campoNombreEmpresa.getText(), campoRepresentante.getText(),
                            rut, campoEmail.getText(), campoTelefono.getText(), direccion, campoExtra.getText());
                    default -> new ColaboradoresExternos(campoNombreEmpresa.getText(), campoRepresentante.getText(),
                            rut, campoEmail.getText(), campoTelefono.getText(), direccion);
                };

                gestorContratistas.agregar(nuevo);
                actualizarTabla(modeloTabla, gestorContratistas);
                limpiarCampos(campoNombreEmpresa, campoRepresentante, campoRut, campoEmail, campoTelefono,
                        campoCalle, campoNumeroCalle, campoComuna, campoRegion, campoExtra);
            } catch (NumberFormatException ex) {
                mostrarError("El precio por noche debe ser un número entero.");
            } catch (RutInvalidoException ex) {
                mostrarError(ex.getMessage());
            }
        });
        panelFormulario.add(botonAgregar);
        panelFormulario.add(Box.createVerticalStrut(20));

        JButton botonEliminar = crearBotonEliminarPorFila(tabla, gestorContratistas, modeloTabla, areaDetalle);
        panelFormulario.add(botonEliminar);
        panelFormulario.add(Box.createVerticalStrut(10));

        JButton botonGuardar = new JButton("Guardar cambios");
        botonGuardar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonGuardar.addActionListener(e -> {
            gestorDatos.guardarTodosLosContratistas(gestorContratistas.obtenerLista());
            JOptionPane.showMessageDialog(this, "Contratistas guardados.");
        });
        panelFormulario.add(botonGuardar);
        panelFormulario.add(Box.createVerticalGlue());

        panel.add(panelFormulario, BorderLayout.WEST);
        panel.add(panelCentro, BorderLayout.CENTER);
        return panel;
    }

    // =========================================================
    // Pestaña de Clientes
    // =========================================================

    private JPanel crearPestanaClientes() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        DefaultTableModel modeloTabla = new DefaultTableModel(new Object[]{"Cliente"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(24);

        JTextArea areaDetalle = crearAreaDetalle();
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int fila = tabla.getSelectedRow();
            if (fila >= 0 && fila < gestorClientes.obtenerLista().size()) {
                areaDetalle.setText(gestorClientes.obtenerLista().get(fila).mostrarDatos());
            } else {
                areaDetalle.setText("");
            }
        });

        actualizarTabla(modeloTabla, gestorClientes);

        JPanel panelCentro = crearPanelCentro(tabla, areaDetalle, "Clientes registrados");

        JTextField campoNombre = new JTextField();
        JTextField campoEdad = new JTextField();
        JTextField campoRut = new JTextField();
        JTextField campoCalle = new JTextField();
        JTextField campoNumeroCalle = new JTextField();
        JTextField campoComuna = new JTextField();
        JTextField campoRegion = new JTextField();
        JTextField campoEmail = new JTextField();
        JTextField campoTelefono = new JTextField();
        JTextField campoNumeroCliente = new JTextField();

        JPanel panelFormulario = crearContenedorFormulario("Agregar cliente");
        agregarCampoFormulario(panelFormulario, "Nombre:", campoNombre);
        agregarCampoFormulario(panelFormulario, "Edad:", campoEdad);
        agregarCampoFormulario(panelFormulario, "RUT (xxxxxxxx-x):", campoRut);
        agregarCampoFormulario(panelFormulario, "Calle:", campoCalle);
        agregarCampoFormulario(panelFormulario, "Número:", campoNumeroCalle);
        agregarCampoFormulario(panelFormulario, "Comuna:", campoComuna);
        agregarCampoFormulario(panelFormulario, "Región:", campoRegion);
        agregarCampoFormulario(panelFormulario, "Email:", campoEmail);
        agregarCampoFormulario(panelFormulario, "Teléfono:", campoTelefono);
        agregarCampoFormulario(panelFormulario, "Número de cliente:", campoNumeroCliente);
        panelFormulario.add(Box.createVerticalStrut(10));

        JButton botonAgregar = new JButton("Agregar");
        botonAgregar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonAgregar.addActionListener(e -> {
            try {
                Rut rut = new Rut(campoRut.getText());
                Direccion direccion = new Direccion(campoCalle.getText(), campoNumeroCalle.getText(),
                        campoComuna.getText(), campoRegion.getText());
                int edad = parsearEntero(campoEdad.getText());

                Cliente nuevo = new Cliente(campoNombre.getText(), edad, rut, direccion,
                        campoEmail.getText(), campoTelefono.getText(), campoNumeroCliente.getText());

                gestorClientes.agregar(nuevo);
                actualizarTabla(modeloTabla, gestorClientes);
                limpiarCampos(campoNombre, campoEdad, campoRut, campoCalle, campoNumeroCalle,
                        campoComuna, campoRegion, campoEmail, campoTelefono, campoNumeroCliente);
            } catch (NumberFormatException ex) {
                mostrarError("La edad debe ser un número entero.");
            } catch (RutInvalidoException ex) {
                mostrarError(ex.getMessage());
            }
        });
        panelFormulario.add(botonAgregar);
        panelFormulario.add(Box.createVerticalStrut(20));

        JButton botonEliminar = crearBotonEliminarPorFila(tabla, gestorClientes, modeloTabla, areaDetalle);
        panelFormulario.add(botonEliminar);
        panelFormulario.add(Box.createVerticalStrut(10));

        JButton botonGuardar = new JButton("Guardar cambios");
        botonGuardar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonGuardar.addActionListener(e -> {
            gestorDatos.guardarClientes(filtrarClientes(gestorClientes.obtenerLista()));
            JOptionPane.showMessageDialog(this, "Clientes guardados.");
        });
        panelFormulario.add(botonGuardar);
        panelFormulario.add(Box.createVerticalGlue());

        panel.add(panelFormulario, BorderLayout.WEST);
        panel.add(panelCentro, BorderLayout.CENTER);
        return panel;
    }

    // =========================================================
    // Helpers
    // =========================================================

    private JTextArea crearAreaDetalle() {
        JTextArea areaDetalle = new JTextArea(6, 30);
        areaDetalle.setEditable(false);
        areaDetalle.setLineWrap(true);
        areaDetalle.setWrapStyleWord(true);
        areaDetalle.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        areaDetalle.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        return areaDetalle;
    }

    private JPanel crearPanelCentro(JTable tabla, JTextArea areaDetalle, String tituloTabla) {
        JPanel panelCentro = new JPanel(new BorderLayout(0, 10));

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createTitledBorder(tituloTabla));

        JScrollPane scrollDetalle = new JScrollPane(areaDetalle);
        scrollDetalle.setBorder(BorderFactory.createTitledBorder("Detalle"));
        scrollDetalle.setPreferredSize(new Dimension(0, 160));

        panelCentro.add(scrollTabla, BorderLayout.CENTER);
        panelCentro.add(scrollDetalle, BorderLayout.SOUTH);
        return panelCentro;
    }

    private JPanel crearContenedorFormulario(String titulo) {
        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
        panelFormulario.setBorder(BorderFactory.createTitledBorder(titulo));
        panelFormulario.setPreferredSize(new Dimension(270, 0));
        return panelFormulario;
    }

    /**
     * Botón "Eliminar seleccionado" genérico: quita de 'gestor' el elemento
     * en la misma posición que la fila seleccionada en 'tabla'. Funciona
     * para cualquier dominio porque la tabla siempre se repuebla en el
     * mismo orden que gestor.obtenerLista().
     */
    private JButton crearBotonEliminarPorFila(JTable tabla, Gestor<Registrable> gestor,
                                              DefaultTableModel modeloTabla, JTextArea areaDetalle) {
        JButton boton = new JButton("Eliminar seleccionado");
        boton.setAlignmentX(Component.LEFT_ALIGNMENT);
        boton.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Selecciona un registro de la tabla primero.");
                return;
            }
            gestor.obtenerLista().remove(fila);
            actualizarTabla(modeloTabla, gestor);
            areaDetalle.setText("");
        });
        return boton;
    }

    private void limpiarCampos(JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato inválido", JOptionPane.ERROR_MESSAGE);
    }

    private void agregarCampoFormulario(JPanel contenedor, String etiquetaTexto, JComponent campo) {
        agregarCampoFormulario(contenedor, new JLabel(etiquetaTexto), campo);
    }

    private void agregarCampoFormulario(JPanel contenedor, JLabel etiqueta, JComponent campo) {
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        contenedor.add(etiqueta);
        contenedor.add(Box.createVerticalStrut(4));
        contenedor.add(campo);
        contenedor.add(Box.createVerticalStrut(10));
    }

    private String primeraLinea(String texto) {
        int salto = texto.indexOf('\n');
        return salto == -1 ? texto : texto.substring(0, salto);
    }

    private int parsearEntero(String texto) {
        String limpio = texto == null ? "" : texto.trim().replace(".", "");
        return limpio.isEmpty() ? 0 : Integer.parseInt(limpio);
    }
}
