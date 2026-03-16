package model;

public class ItemPedido {

    private Producto producto;
    private int cantidad;

    public ItemPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal(double pDescuento, int pCantidad) {
        double subtotal = producto.mostrarPrecio() * cantidad;

        // regla de descuento
        if (cantidad >= pCantidad) {
            subtotal = subtotal * (1 - pDescuento);
        }

        return subtotal;
    }
    
    public double valorPedido() {
        double subtotal = producto.mostrarPrecio() * cantidad;
        return subtotal;
    }

    public String getNombreProducto() {
        return producto.mostrarNombre();
    }
    
    public int getCantidad() {
    	return cantidad;
    }
    
}