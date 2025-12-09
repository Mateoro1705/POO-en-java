package SistemaPedidosCafeteria;

import java.util.ArrayList;

public class Cafeteria {

    //! Atributos
    String nombre;
    ArrayList<Pedido> listaPedidos;

    //! Constructor
    public Cafeteria(String nombre){
        this.nombre = nombre;
        this.listaPedidos = new ArrayList<>();
    }

    //! Agregar pedido
    void agregarPedido(Pedido pedido){
        listaPedidos.add(pedido);
        System.out.println("Pedido " + pedido.idPedido + " agregado.");
    }

    //! Mostrar todos los pedidos
    void mostrarPedidos(){
        System.out.println("----- Lista de Pedidos en " + nombre + " -----");
        for (Pedido p : listaPedidos){
            p.mostrarDetallePedido();
        }
    }

    //! Calcular ventas totales (solo pedidos entregados)
    void mostrarVentasTotales(){
        int total = 0;
        for (Pedido p : listaPedidos){
            if (p.productoEntregado){
                total += p.calcularTotal();
            }
        }
        System.out.println("Ventas totales entregadas: $" + total);
    }
}
