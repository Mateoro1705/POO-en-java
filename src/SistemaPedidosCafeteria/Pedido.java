package SistemaPedidosCafeteria;

public class Pedido {

    //! Atributos
    int idPedido;
    Producto producto;
    int cantidad;
    boolean productoEntregado;

    //! Constructores
    public Pedido() {
    }

    public Pedido(int idPedido, Producto producto, int cantidad){
        this.idPedido = idPedido;
        this.producto = producto;
        this.cantidad = cantidad;
        this.productoEntregado = false;
    }

    //! Método para entregar el pedido
    void entregarPedido(){
        if (!productoEntregado){
            producto.marcarVenta(cantidad);
            productoEntregado = true;
            System.out.println("Pedido " + idPedido + " entregado.");
        } else {
            System.out.println("El pedido ya fue entregado.");
        }
    }

    //! Método para calcular el total
    int calcularTotal(){
        return producto.precio * cantidad;
    }

    //! Mostrar detalles
    void mostrarDetallePedido(){
        System.out.println("----- Detalle Pedido -----");
        System.out.println("ID Pedido: " + idPedido);
        System.out.println("Producto: " + producto.nombre);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total: $" + calcularTotal());
        System.out.println("Entregado: " + (productoEntregado ? "Sí" : "No"));
    }
}
