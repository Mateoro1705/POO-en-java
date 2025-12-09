package SistemaPedidosCafeteria;

public class Producto {

    //! Atributos
    String nombre;
    int precio;
    int cantidadVendida;

    //! Constructores
    public Producto() {
    }

    public Producto(String nombre, int precio){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadVendida = 0;
    }

    //! Métodos
    void marcarVenta(int cantidad){
        if (cantidad > 0 ){
            cantidadVendida += cantidad;
        } else {
            System.out.println("Cantidad incorrecta");
        }
    }

    void mostrarInformacionProducto(){
        System.out.println("--- Información del producto ---");
        System.out.println("Nombre del producto: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad vendida: " + cantidadVendida);
    }
}
