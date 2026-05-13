package mx.itson.edu.mx.minipos.model;

/**
 * Modelo de un Producto en la venta.
 * Calcula automáticamente el subtotal (RN6).
 *
 * @author Equipo MiniPoS – ITSON
 */
public class Producto {

    private String nombre;
    private double precio;
    private int cantidad;
    private double subtotal;

    /**
     * Constructor principal. Calcula el subtotal de forma automática (RN6).
     *
     * @param nombre   Nombre del producto (obligatorio, RN1)
     * @param precio   Precio del producto (> 0 y <= 10000, RN2 / RN5)
     * @param cantidad Cantidad del producto (> 0 y <= 100, RN3 / RN4)
     */
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre   = nombre;
        this.precio   = precio;
        this.cantidad = cantidad;
        this.subtotal = calcularSubtotal(); // RN6 – se calcula automáticamente
    }

    // ─── Cálculo automático ──────────────────────────────────────────────────

    /**
     * Calcula el subtotal: precio × cantidad (RN6).
     *
     * @return subtotal calculado
     */
    private double calcularSubtotal() {
        return this.precio * this.cantidad;
    }

    /**
     * Recalcula y actualiza el subtotal cuando cambia precio o cantidad.
     */
    public void actualizarSubtotal() {
        this.subtotal = calcularSubtotal();
    }

    // ─── Getters y Setters ───────────────────────────────────────────────────

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
        actualizarSubtotal();
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        actualizarSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

    // ─── toString ────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format("Producto{nombre='%s', precio=%.2f, cantidad=%d, subtotal=%.2f}",
                nombre, precio, cantidad, subtotal);
    }
}
