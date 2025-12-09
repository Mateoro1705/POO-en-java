package PlataformaReservasCine;

public class Main {

    public static void main(String[] args) {

        //! 1. Crear película
        Pelicula pelicula1 = new Pelicula(
                "Mario Bros",
                "Animación",
                110,
                10   // 10 entradas disponibles
        );

        //! 2. Crear sala
        Sala sala1 = new Sala(
                "Sala 7",
                "3D",
                10,  // capacidad total
                0    // asientos ocupados
        );

        //! 3. Crear reservas con cantidad de asientos
        Reserva r1 = new Reserva(pelicula1, sala1, "Juan Pérez", 2);
        Reserva r2 = new Reserva(pelicula1, sala1, "Ana Gómez", 3);
        Reserva r3 = new Reserva(pelicula1, sala1, "Carlos Ortiz", 4);
        Reserva r4 = new Reserva(pelicula1, sala1, "Luisa Martínez", 5); // debería fallar


        r1.procesarReserva();
        r2.procesarReserva();
        r3.procesarReserva();
        r4.procesarReserva();

        pelicula1.mostrarInformacion();
        sala1.estadoActualSala();

        r1.mostrarDetalles();
        r2.mostrarDetalles();
        r3.mostrarDetalles();
        r4.mostrarDetalles();
    }
}
