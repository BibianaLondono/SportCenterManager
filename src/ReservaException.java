
/**
 * Clase ReservaException.
 * Se utiliza cuando no se puede realizar una reserva.
 */
public class ReservaException extends Exception {

    /**
     * Constructor que recibe el motivo del error.
     *
     * @param mensaje Explica por qué no se puede realizar la reserva.
     */
    public ReservaException(String mensaje) {

        /* Se envía el mensaje a la clase Exception
        para poder mostrarlo cuando ocurra un error. */
        super(mensaje);
    }
}
