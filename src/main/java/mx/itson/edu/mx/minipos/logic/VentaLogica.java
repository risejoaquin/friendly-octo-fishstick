package mx.itson.edu.mx.minipos.logic;

import mx.itson.edu.mx.minipos.model.Producto;

import java.util.ArrayList;
import java.util.List;

/**
 * Lógica de negocio del Mini Punto de Venta.
 * Aplica y valida las Reglas de Negocio RN1 a RN8.
 *
 * @author Equipo MiniPoS – ITSON
 */
public class VentaLogica {

    // ─── Constantes de las Reglas de Negocio ────────────────────────────────

    /** RN4 – Cantidad máxima permitida por producto */
    public static final int CANTIDAD_MAXIMA = 100;

    /** RN5 – Precio máximo permitido */
    public static final double PRECIO_MAXIMO = 10_000.0;

    /** RN8 – Máximo de productos distintos por venta */
    public static final int PRODUCTOS_MAXIMOS = 20;

    // ─── Estado de la venta ──────────────────────────────────────────────────

    private final List<Producto> productos;

    public VentaLogica() {
        this.productos = new ArrayList<>();
    }

    // ─── Validaciones individuales (devuelven mensaje o null si es válido) ───

    /**
     * RN1 – El nombre del producto es obligatorio.
     */
    public String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre del producto es obligatorio. (RN1)";
        }
        return null;
    }

    /**
     * RN2 / RN5 – El precio debe ser mayor a 0 y máximo 10,000.
     */
    public String validarPrecio(String precioTexto) {
        if (precioTexto == null || precioTexto.trim().isEmpty()) {
            return "El precio es obligatorio.";
        }
        double precio;
        try {
            precio = Double.parseDouble(precioTexto.trim());
        } catch (NumberFormatException e) {
            return "El precio debe ser un valor numérico.";
        }
        if (precio <= 0) {
            return "El precio debe ser mayor a 0. (RN2)";
        }
        if (precio > PRECIO_MAXIMO) {
            return "El precio no puede superar $" + PRECIO_MAXIMO + ". (RN5)";
        }
        return null;
    }

    /**
     * RN3 / RN4 – La cantidad debe ser un entero mayor a 0 y máximo 100.
     */
    public String validarCantidad(String cantidadTexto) {
        if (cantidadTexto == null || cantidadTexto.trim().isEmpty()) {
            return "La cantidad es obligatoria.";
        }
        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadTexto.trim());
        } catch (NumberFormatException e) {
            return "La cantidad debe ser un número entero.";
        }
        if (cantidad <= 0) {
            return "La cantidad debe ser mayor a 0. (RN3)";
        }
        if (cantidad > CANTIDAD_MAXIMA) {
            return "La cantidad no puede superar " + CANTIDAD_MAXIMA + " unidades. (RN4)";
        }
        return null;
    }

    /**
     * Valida los tres campos y devuelve el primer error encontrado, o null si todo es válido.
     */
    public String validarCampos(String nombre, String precioTexto, String cantidadTexto) {
        String errorNombre   = validarNombre(nombre);
        if (errorNombre   != null) return errorNombre;

        String errorPrecio   = validarPrecio(precioTexto);
        if (errorPrecio   != null) return errorPrecio;

        String errorCantidad = validarCantidad(cantidadTexto);
        if (errorCantidad != null) return errorCantidad;

        return null;
    }

    // ─── Operaciones de la venta ─────────────────────────────────────────────

    /**
     * RF1 – Agrega un producto a la venta después de validar todos los campos.
     * RN8 – No se pueden agregar más de 20 productos por venta.
     *
     * @return null si se agregó correctamente, o un mensaje de error.
     */
    public String agregarProducto(String nombre, String precioTexto, String cantidadTexto) {
        // RN8 – límite de productos
        if (productos.size() >= PRODUCTOS_MAXIMOS) {
            return "No se pueden agregar más de " + PRODUCTOS_MAXIMOS + " productos por venta. (RN8)";
        }

        // Validar campos
        String error = validarCampos(nombre, precioTexto, cantidadTexto);
        if (error != null) {
            return error;
        }

        double precio   = Double.parseDouble(precioTexto.trim());
        int    cantidad = Integer.parseInt(cantidadTexto.trim());

        Producto producto = new Producto(nombre.trim(), precio, cantidad);
        productos.add(producto);
        return null; // éxito
    }

    /**
     * RF4 – Elimina el producto en la posición indicada (índice basado en 0).
     *
     * @return null si se eliminó correctamente, o mensaje de error.
     */
    public String eliminarProducto(int indice) {
        if (indice < 0 || indice >= productos.size()) {
            return "Seleccione un producto válido de la lista para eliminar.";
        }
        productos.remove(indice);
        return null;
    }

    /**
     * RF3 / RN7 – Calcula el total sumando todos los subtotales.
     *
     * @return total de la venta
     */
    public double calcularTotal() {
        double total = 0.0;
        for (Producto p : productos) {
            total += p.getSubtotal();
        }
        return total;
    }

    /**
     * RF5 – Finaliza la venta: devuelve el total y limpia la lista.
     *
     * @return total final de la venta antes de limpiar.
     */
    public double finalizarVenta() {
        double total = calcularTotal();
        productos.clear();
        return total;
    }

    /**
     * RF2 – Devuelve la lista de productos actual (lectura).
     */
    public List<Producto> getProductos() {
        return new ArrayList<>(productos); // copia defensiva
    }

    /**
     * Devuelve cuántos productos hay actualmente en la venta.
     */
    public int getCantidadProductos() {
        return productos.size();
    }

    /**
     * Indica si la venta está vacía.
     */
    public boolean estaVacia() {
        return productos.isEmpty();
    }
}
