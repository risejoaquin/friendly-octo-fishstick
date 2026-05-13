package mx.itson.edu.mx.minipos.ui;

import mx.itson.edu.mx.minipos.model.Producto;

import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * Helper que configura y actualiza el modelo de la JTable de productos.
 * Mantiene la vista (tabla) sincronizada con la lista de productos de VentaLogica.
 *
 * @author Equipo MiniPoS – ITSON
 */
public class ComponentesTabla {

    /** Encabezados de las columnas de la tabla (RF2) */
    private static final String[] COLUMNAS = {"Nombre", "Precio ($)", "Cantidad", "Subtotal ($)"};

    // ─── Creación del modelo ─────────────────────────────────────────────────

    /**
     * Crea un DefaultTableModel vacío con las columnas definidas y sin edición directa.
     *
     * @return modelo listo para asignarse a un JTable
     */
    public static DefaultTableModel crearModelo() {
        return new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Las celdas no son editables directamente
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                // Columnas numéricas para ordenamiento correcto
                if (columnIndex == 1 || columnIndex == 3) return Double.class;
                if (columnIndex == 2) return Integer.class;
                return String.class;
            }
        };
    }

    // ─── Actualización de datos ──────────────────────────────────────────────

    /**
     * Refresca el modelo de la tabla con la lista actual de productos.
     * Borra todas las filas y las reconstruye.
     *
     * @param modelo    el DefaultTableModel asignado al JTable
     * @param productos lista de productos obtenida de VentaLogica
     */
    public static void refrescarTabla(DefaultTableModel modelo, List<Producto> productos) {
        modelo.setRowCount(0); // Limpia todas las filas
        for (Producto p : productos) {
            modelo.addRow(new Object[]{
                p.getNombre(),
                p.getPrecio(),
                p.getCantidad(),
                p.getSubtotal()
            });
        }
    }

    /**
     * Aplica estilos de ancho preferido a cada columna del JTable.
     *
     * @param tabla el JTable al que se le aplican los anchos
     */
    public static void configurarAnchos(javax.swing.JTable tabla) {
        tabla.getColumnModel().getColumn(0).setPreferredWidth(200); // Nombre
        tabla.getColumnModel().getColumn(1).setPreferredWidth(100); // Precio
        tabla.getColumnModel().getColumn(2).setPreferredWidth(80);  // Cantidad
        tabla.getColumnModel().getColumn(3).setPreferredWidth(110); // Subtotal
    }

    /**
     * Formatea un valor double como precio legible con 2 decimales.
     *
     * @param valor valor a formatear
     * @return cadena con formato "$ 1,234.56"
     */
    public static String formatearPrecio(double valor) {
        return String.format("$ %,.2f", valor);
    }
}
