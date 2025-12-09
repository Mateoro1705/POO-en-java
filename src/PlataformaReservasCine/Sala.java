package PlataformaReservasCine;

public class Sala {

    //! Atributos
    private String identificador;
    private String tipoSala;
    int capacidadTotal;
    int asientosOcupados;

    //! Constructores
    public Sala() {}

    public Sala(String identificador, String tipoSala, int capacidadTotal, int asientosOcupados) {
        this.identificador = identificador;
        this.tipoSala = tipoSala;
        this.capacidadTotal = capacidadTotal;
        this.asientosOcupados = asientosOcupados;
    }

    //! Métodos
    boolean ocuparAsiento(int cantidad) {
        if (asientosOcupados + cantidad <= capacidadTotal) {
            asientosOcupados += cantidad;
            System.out.println("Se ocuparon " + cantidad + " asientos.");
            return true;
        } else {
            System.out.println("No hay suficientes asientos disponibles.");
            return false;
        }
    }

    void estadoActualSala() {
        System.out.println("---- Estado de la sala ----");
        System.out.println("Número de sala: " + identificador);
        System.out.println("Tipo de sala: " + tipoSala);
        System.out.println("Capacidad total: " + capacidadTotal);
        System.out.println("Asientos ocupados: " + asientosOcupados);
        System.out.println("Asientos disponibles: " + (capacidadTotal - asientosOcupados));
    }
}
