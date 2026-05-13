package mx.itson.edu.mx.minipos.ui;

import mx.itson.edu.mx.minipos.logic.VentaLogica;
import mx.itson.edu.mx.minipos.model.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Vista principal del Mini Punto de Venta (MiniPoS).
 * Construida manualmente con Java Swing (compatible con NetBeans).
 * Contiene todos los componentes y métodos de los botones.
 *
 * RF1 – Agregar producto
 * RF2 – Mostrar productos en tabla
 * RF3 – Calcular total
 * RF4 – Eliminar producto
 * RF5 – Finalizar venta
 *
 * @author Equipo MiniPoS – ITSON
 */
public class VistaPrincipal extends JFrame {

    // ─── Lógica de negocio ───────────────────────────────────────────────────
    private final VentaLogica ventaLogica;

    // ─── Panel de entrada ────────────────────────────────────────────────────
    private JLabel  lblNombre;
    private JLabel  lblPrecio;
    private JLabel  lblCantidad;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtCantidad;
    private JButton btnAgregar;
    private JButton btnLimpiarCampos;

    // ─── Tabla de productos ──────────────────────────────────────────────────
    private JTable          tablaProductos;
    private DefaultTableModel modeloTabla;
    private JScrollPane     scrollTabla;

    // ─── Panel de totales y acciones ─────────────────────────────────────────
    private JLabel  lblTotalTexto;
    private JLabel  lblTotalValor;
    private JLabel  lblContadorProductos;
    private JButton btnEliminar;
    private JButton btnFinalizarVenta;

    // ─── Barra de estado ─────────────────────────────────────────────────────
    private JLabel lblEstado;

    // ─── Colores personalizados ──────────────────────────────────────────────
    private static final Color COLOR_PRIMARIO    = new Color(0, 90, 160);   // Azul ITSON
    private static final Color COLOR_EXITO       = new Color(34, 139, 34);  // Verde
    private static final Color COLOR_PELIGRO     = new Color(180, 30, 30);  // Rojo
    private static final Color COLOR_FONDO       = new Color(245, 247, 250);
    private static final Color COLOR_FONDO_TABLA = Color.WHITE;
    private static final Font  FUENTE_LABEL      = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font  FUENTE_TITULO     = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font  FUENTE_TOTAL      = new Font("Segoe UI", Font.BOLD, 18);

    // ─── Constructor ─────────────────────────────────────────────────────────

    public VistaPrincipal() {
        ventaLogica = new VentaLogica();
        initComponents();
        configurarVentana();
    }

    // ─── Inicialización de componentes ───────────────────────────────────────

    /**
     * Crea, configura y ubica todos los componentes de la interfaz.
     */
    private void initComponents() {
        // ── Labels de entrada ──────────────────────────────────────────────
        lblNombre   = new JLabel("Nombre del producto:");
        lblPrecio   = new JLabel("Precio ($):");
        lblCantidad = new JLabel("Cantidad:");

        lblNombre.setFont(FUENTE_LABEL);
        lblPrecio.setFont(FUENTE_LABEL);
        lblCantidad.setFont(FUENTE_LABEL);

        // ── Campos de texto ────────────────────────────────────────────────
        txtNombre   = new JTextField(20);
        txtPrecio   = new JTextField(10);
        txtCantidad = new JTextField(10);

        txtNombre.setFont(FUENTE_LABEL);
        txtPrecio.setFont(FUENTE_LABEL);
        txtCantidad.setFont(FUENTE_LABEL);

        txtNombre.setToolTipText("Ingrese el nombre del producto (obligatorio)");
        txtPrecio.setToolTipText("Ingrese el precio: mayor a 0 y máximo $10,000");
        txtCantidad.setToolTipText("Ingrese la cantidad: entre 1 y 100 unidades");

        // ── Botones de entrada ─────────────────────────────────────────────
        btnAgregar      = crearBoton("➕  Agregar Producto", COLOR_PRIMARIO);
        btnLimpiarCampos = crearBoton("🗑  Limpiar Campos",  new Color(100, 100, 100));

        // ── Tabla de productos (RF2) ───────────────────────────────────────
        modeloTabla    = ComponentesTabla.crearModelo();
        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setFont(FUENTE_LABEL);
        tablaProductos.setRowHeight(28);
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaProductos.setBackground(COLOR_FONDO_TABLA);
        tablaProductos.setGridColor(new Color(220, 220, 220));
        tablaProductos.setSelectionBackground(new Color(184, 215, 255));
        tablaProductos.getTableHeader().setFont(FUENTE_TITULO);
        tablaProductos.getTableHeader().setBackground(COLOR_PRIMARIO);
        tablaProductos.getTableHeader().setForeground(Color.WHITE);
        tablaProductos.getTableHeader().setReorderingAllowed(false);
        ComponentesTabla.configurarAnchos(tablaProductos);

        scrollTabla = new JScrollPane(tablaProductos);
        scrollTabla.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        // ── Labels de total ────────────────────────────────────────────────
        lblTotalTexto = new JLabel("TOTAL DE LA VENTA:");
        lblTotalValor = new JLabel("$ 0.00");
        lblContadorProductos = new JLabel("Productos en venta: 0 / 20");

        lblTotalTexto.setFont(FUENTE_TOTAL);
        lblTotalTexto.setForeground(COLOR_PRIMARIO);
        lblTotalValor.setFont(FUENTE_TOTAL);
        lblTotalValor.setForeground(COLOR_EXITO);
        lblContadorProductos.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblContadorProductos.setForeground(new Color(90, 90, 90));

        // ── Botones de acción principal ────────────────────────────────────
        btnEliminar      = crearBoton("✖  Eliminar Seleccionado", COLOR_PELIGRO);
        btnFinalizarVenta = crearBoton("✔  Finalizar Venta",       COLOR_EXITO);

        // ── Barra de estado ────────────────────────────────────────────────
        lblEstado = new JLabel("Listo. Ingrese los datos del producto y presione Agregar.");
        lblEstado.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblEstado.setForeground(new Color(70, 70, 70));
        lblEstado.setBorder(new EmptyBorder(4, 8, 4, 8));

        // ── Registrar listeners de botones ─────────────────────────────────
        btnAgregar.addActionListener(e -> accionAgregarProducto());
        btnLimpiarCampos.addActionListener(e -> accionLimpiarCampos());
        btnEliminar.addActionListener(e -> accionEliminarProducto());
        btnFinalizarVenta.addActionListener(e -> accionFinalizarVenta());

        // ── Tecla Enter en txtCantidad dispara "Agregar" ──────────────────
        txtCantidad.addActionListener(e -> accionAgregarProducto());

        // ── Ensamblar layout ───────────────────────────────────────────────
        ensamblarLayout();
    }

    /**
     * Ensambla todos los paneles y los coloca en el JFrame.
     */
    private void ensamblarLayout() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(COLOR_FONDO);

        // ── Panel superior: formulario de entrada ──────────────────────────
        JPanel panelEntrada = crearPanelEntrada();

        // ── Panel central: tabla de productos ─────────────────────────────
        JPanel panelTabla = crearPanelTabla();

        // ── Panel inferior: total + botones ───────────────────────────────
        JPanel panelInferior = crearPanelInferior();

        // ── Barra de estado ────────────────────────────────────────────────
        JPanel panelEstado = new JPanel(new BorderLayout());
        panelEstado.setBackground(new Color(230, 235, 242));
        panelEstado.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
        panelEstado.add(lblEstado, BorderLayout.WEST);

        add(panelEntrada,  BorderLayout.NORTH);
        add(panelTabla,    BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        // Barra de estado pegada al fondo real
        JPanel contenedorSur = new JPanel(new BorderLayout());
        contenedorSur.setBackground(COLOR_FONDO);
        contenedorSur.add(panelInferior, BorderLayout.NORTH);
        contenedorSur.add(panelEstado,   BorderLayout.SOUTH);
        add(contenedorSur, BorderLayout.SOUTH);
    }

    /**
     * Crea el panel de entrada de datos del producto.
     */
    private JPanel crearPanelEntrada() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(COLOR_PRIMARIO, 1),
                " Datos del Producto ",
                TitledBorder.LEFT, TitledBorder.TOP,
                FUENTE_TITULO, COLOR_PRIMARIO));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(6, 8, 6, 8);
        gbc.anchor  = GridBagConstraints.WEST;
        gbc.fill    = GridBagConstraints.HORIZONTAL;

        // Fila 0 – Nombre
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(lblNombre, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(txtNombre, gbc);

        // Fila 0 – Precio (misma fila, columnas 2-3)
        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(lblPrecio, gbc);
        gbc.gridx = 3; gbc.weightx = 0.5;
        panel.add(txtPrecio, gbc);

        // Fila 0 – Cantidad (columnas 4-5)
        gbc.gridx = 4; gbc.weightx = 0;
        panel.add(lblCantidad, gbc);
        gbc.gridx = 5; gbc.weightx = 0.5;
        panel.add(txtCantidad, gbc);

        // Fila 1 – Botones
        gbc.gridy = 1; gbc.gridx = 0; gbc.gridwidth = 3; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnAgregar, gbc);

        gbc.gridx = 3; gbc.gridwidth = 3;
        panel.add(btnLimpiarCampos, gbc);

        return panel;
    }

    /**
     * Crea el panel central con la tabla de productos.
     */
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 10, 0, 10),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                        " Productos en la Venta ",
                        TitledBorder.LEFT, TitledBorder.TOP,
                        FUENTE_TITULO, COLOR_PRIMARIO)));

        panel.add(lblContadorProductos, BorderLayout.NORTH);
        panel.add(scrollTabla,          BorderLayout.CENTER);
        return panel;
    }

    /**
     * Crea el panel inferior con el total y los botones de acción.
     */
    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(new Color(235, 240, 248));
        panel.setBorder(new EmptyBorder(10, 15, 10, 15));

        // Sub-panel izquierdo: botón Eliminar
        JPanel izquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        izquierda.setOpaque(false);
        izquierda.add(btnEliminar);

        // Sub-panel central: total
        JPanel centro = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        centro.setOpaque(false);
        centro.add(lblTotalTexto);
        centro.add(lblTotalValor);

        // Sub-panel derecho: finalizar venta
        JPanel derecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        derecha.setOpaque(false);
        derecha.add(btnFinalizarVenta);

        panel.add(izquierda, BorderLayout.WEST);
        panel.add(centro,    BorderLayout.CENTER);
        panel.add(derecha,   BorderLayout.EAST);
        return panel;
    }

    // ─── Métodos de los botones ──────────────────────────────────────────────

    /**
     * RF1 – Acción del botón "Agregar Producto".
     * Lee los campos, delega la validación a VentaLogica y refresca la tabla.
     */
    private void accionAgregarProducto() {
        String nombre   = txtNombre.getText();
        String precio   = txtPrecio.getText();
        String cantidad = txtCantidad.getText();

        String error = ventaLogica.agregarProducto(nombre, precio, cantidad);

        if (error != null) {
            // Muestra el error y colorea la barra de estado en rojo
            mostrarEstadoError(error);
            JOptionPane.showMessageDialog(this, error, "Dato inválido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Éxito: refrescar tabla, total y limpiar campos
        refrescarVista();
        accionLimpiarCampos();
        mostrarEstadoExito("Producto agregado correctamente.");
        txtNombre.requestFocus();
    }

    /**
     * Acción del botón "Limpiar Campos".
     * Borra el contenido de los tres campos de entrada.
     */
    private void accionLimpiarCampos() {
        txtNombre.setText("");
        txtPrecio.setText("");
        txtCantidad.setText("");
        txtNombre.requestFocus();
        mostrarEstadoInfo("Campos limpiados. Ingrese los datos del siguiente producto.");
    }

    /**
     * RF4 – Acción del botón "Eliminar Seleccionado".
     * Elimina el producto seleccionado en la tabla.
     */
    private void accionEliminarProducto() {
        int filaSeleccionada = tablaProductos.getSelectedRow();

        if (filaSeleccionada < 0) {
            mostrarEstadoError("Seleccione un producto de la tabla para eliminar.");
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un producto de la lista para eliminarlo.",
                    "Sin selección", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Confirmación antes de eliminar
        String nombreProducto = (String) modeloTabla.getValueAt(filaSeleccionada, 0);
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar el producto \"" + nombreProducto + "\"?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirmacion != JOptionPane.YES_OPTION) return;

        String error = ventaLogica.eliminarProducto(filaSeleccionada);
        if (error != null) {
            mostrarEstadoError(error);
            return;
        }

        refrescarVista();
        mostrarEstadoExito("Producto \"" + nombreProducto + "\" eliminado.");
    }

    /**
     * RF5 – Acción del botón "Finalizar Venta".
     * Muestra el total final, limpia la lista y reinicia la vista.
     */
    private void accionFinalizarVenta() {
        if (ventaLogica.estaVacia()) {
            JOptionPane.showMessageDialog(this,
                    "No hay productos en la venta. Agregue al menos un producto.",
                    "Venta vacía", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        double totalFinal = ventaLogica.finalizarVenta();

        // Mostrar el resumen de la venta finalizada
        JOptionPane.showMessageDialog(this,
                "✔  Venta finalizada exitosamente.\n\n"
                + "   TOTAL COBRADO:  " + ComponentesTabla.formatearPrecio(totalFinal) + "\n\n"
                + "La lista de productos ha sido limpiada.",
                "Venta Finalizada",
                JOptionPane.INFORMATION_MESSAGE);

        // Reiniciar vista
        refrescarVista();
        mostrarEstadoInfo("Venta finalizada. Listo para una nueva venta.");
    }

    // ─── Métodos auxiliares de UI ────────────────────────────────────────────

    /**
     * Refresca la tabla de productos, el total y el contador.
     */
    private void refrescarVista() {
        List<Producto> productos = ventaLogica.getProductos();
        ComponentesTabla.refrescarTabla(modeloTabla, productos);

        double total = ventaLogica.calcularTotal();
        lblTotalValor.setText(ComponentesTabla.formatearPrecio(total));

        int cantidad = ventaLogica.getCantidadProductos();
        lblContadorProductos.setText("Productos en venta: " + cantidad + " / " + VentaLogica.PRODUCTOS_MAXIMOS);

        // Cambiar color del contador si se acerca al límite
        if (cantidad >= VentaLogica.PRODUCTOS_MAXIMOS) {
            lblContadorProductos.setForeground(COLOR_PELIGRO);
        } else if (cantidad >= VentaLogica.PRODUCTOS_MAXIMOS - 5) {
            lblContadorProductos.setForeground(new Color(200, 100, 0));
        } else {
            lblContadorProductos.setForeground(new Color(90, 90, 90));
        }
    }

    /** Muestra un mensaje de error en la barra de estado (texto rojo). */
    private void mostrarEstadoError(String mensaje) {
        lblEstado.setText("⚠  " + mensaje);
        lblEstado.setForeground(COLOR_PELIGRO);
    }

    /** Muestra un mensaje de éxito en la barra de estado (texto verde). */
    private void mostrarEstadoExito(String mensaje) {
        lblEstado.setText("✔  " + mensaje);
        lblEstado.setForeground(COLOR_EXITO);
    }

    /** Muestra un mensaje informativo en la barra de estado (texto gris). */
    private void mostrarEstadoInfo(String mensaje) {
        lblEstado.setText(mensaje);
        lblEstado.setForeground(new Color(70, 70, 70));
    }

    /**
     * Crea un JButton con el texto y color de fondo indicados.
     *
     * @param texto  etiqueta del botón
     * @param color  color de fondo
     * @return JButton configurado
     */
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(210, 36));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1),
                new EmptyBorder(4, 12, 4, 12)));

        // Efecto hover
        Color hoverColor = color.brighter();
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(hoverColor);
            }
            @Override public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(color);
            }
        });
        return btn;
    }

    // ─── Configuración de la ventana ─────────────────────────────────────────

    private void configurarVentana() {
        setTitle("MiniPoS – Mini Punto de Venta  |  ITSON");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(820, 520));
        setPreferredSize(new Dimension(950, 600));
        pack();
        setLocationRelativeTo(null); // Centrar en pantalla
    }
}
