package PlataformaReservasCine;

public class Pelicula {

    //! Atributos
    String titulo;
    String genero;
    int duracion;
    int cantidadEntradasDisponibles;

    //! Constructores
    public Pelicula() {}

    public Pelicula(String titulo, String genero, int duracion, int cantidadEntradasDisponibles) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.cantidadEntradasDisponibles = cantidadEntradasDisponibles;
    }

    //! Métodos
    boolean venderEntrada(int cantidad) {
        if (cantidadEntradasDisponibles >= cantidad) {
            cantidadEntradasDisponibles -= cantidad;
            System.out.println("Se vendieron " + cantidad + " entradas.");
            return true;
        } else {
            System.out.println("No hay entradas suficientes.");
            return false;
        }
    }

    void mostrarInformacion() {
        System.out.println("---- Información de la película ----");
        System.out.println("Título: " + titulo);
        System.out.println("Género: " + genero);
        System.out.println("Duración: " + duracion + " minutos");
        System.out.println("Entradas disponibles: " + cantidadEntradasDisponibles);
    }
}
