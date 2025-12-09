package PlataformaReservasCine;

public class Reserva {

    //! Atributos
    Pelicula pelicula;
    Sala sala;
    String cliente;
    int cantidadAsientos;
    boolean procesada;

    //! Constructor
    public Reserva(Pelicula pelicula, Sala sala, String cliente, int cantidadAsientos) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.cliente = cliente;
        this.cantidadAsientos = cantidadAsientos;
        this.procesada = false;
    }

    //! Metodos
    void procesarReserva() {
        System.out.println("\nProcesando la reserva del cliente: " + cliente);

        boolean entradaVendida = pelicula.venderEntrada(cantidadAsientos);
        boolean asientosOcupados = sala.ocuparAsiento(cantidadAsientos);

        if (entradaVendida && asientosOcupados) {
            procesada = true;
            System.out.println("Reserva procesada con éxito.");
        } else {
            System.out.println("La reserva no pudo completarse.");
        }
    }

    //! Mostrar detalles
    void mostrarDetalles() {
        System.out.println("---- Detalles de la reserva ----");
        System.out.println("Cliente: " + cliente);
        System.out.println("Película: " + pelicula.titulo);
        System.out.println("Asientos reservados: " + cantidadAsientos);
        System.out.println("Estado: " + (procesada ? "Procesada" : "No procesada"));
    }
}
