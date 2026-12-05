
/**
 * Clase Reserva.
 * Guarda los datos de una reserva y calcula su precio.
 */
public class Reserva {

    // Atributos
    private int id;
    private Socio socio;//Se guardan los objetos de la clase Socio
    private Pista pista;//Se guardan los objetos de la clase Pista
    private int franja;
    private double precio;

    /* Contador static para asignar un ID
    diferente a cada reserva, empezando por 1. */
    private static int contador = 1;


    /**
     * Constructor que crea una reserva.
     *
     * @param socio Socio que realiza la reserva.
     * @param pista Pista que se quiere reservar.
     * @param franja Franja horaria de la reserva (0 a 11).
     * @throws IllegalArgumentException Si los datos son incorrectos.
     */
    public Reserva(Socio socio, Pista pista, int franja) {

        /* Se comprueba que exista el socio. */
        if (socio == null) {
            throw new IllegalArgumentException("Error: Socio incorrecto");
        }

        /* Se comprueba que exista la pista. */
        if (pista == null) {
            throw new IllegalArgumentException("Error: Pista incorrecta");
        }

        /* Se comprueba que la franja este entre 0 y 11.
        El polideportivo tiene 12 franjas de una hora. */
        if (franja < 0 || franja > 11) {
            throw new IllegalArgumentException("Error: Franja incorrecta");
        }

        /* Fin de las comprobaciones. */

        /* Se asigna el ID actual a la reserva. */
        this.id = contador;

        /* Se incrementa el contador para la siguiente reserva. */
        contador++;

        /* Se guardan los datos de la reserva. */
        this.socio = socio;
        this.pista = pista;
        this.franja = franja;

        /* Se calcula el precio y se guarda en el atributo precio. */
        this.precio = calcularPrecio();
    }


    /**
     * Calcula el precio de la reserva.
     *
     * @return Precio final de la reserva.
     */
    private double calcularPrecio() {

        /* Se obtiene el precio por hora de la pista. */
        double precioFinal = pista.getPrecioHora();

        /* Si el socio tiene descuento,
        se resta el 20% del precio de la pista. */
        if (socio.tieneDescuento()) {
            precioFinal = precioFinal * 0.80;
        }

        /* Se calcula la hora de inicio de la reserva.
        La franja 0 empieza a las 9:00,
        la franja 10 empieza a las 19:00. */
        int horaInicio = 9 + franja;

        /* Si la pista es descubierta y la reserva
        empieza a las 19:00 o despues,
        se suman 3 euros por iluminacion. */
        if (pista.isCubierta() == false && horaInicio >= 19) {
            precioFinal = precioFinal + 3;
        }

        /* Se devuelve el precio calculado. */
        return precioFinal;
    }


    // Getters

    /**
     * Devuelve el ID de la reserva.
     *
     * @return ID de la reserva.
     */
    public int getId() {
        return id;
    }

    /**
     * Devuelve el socio de la reserva.
     *
     * @return Socio que ha realizado la reserva.
     */
    public Socio getSocio() {
        return socio;
    }

    /**
     * Devuelve la pista reservada.
     *
     * @return Pista de la reserva.
     */
    public Pista getPista() {
        return pista;
    }

    /**
     * Devuelve la franja de la reserva.
     *
     * @return Numero de franja.
     */
    public int getFranja() {
        return franja;
    }

    /**
     * Devuelve el precio de la reserva.
     *
     * @return Precio final.
     */
    public double getPrecio() {
        return precio;
    }


    /**
     * Devuelve la hora de la reserva en formato de texto.
     *
     * @return Hora de inicio y fin de la reserva.
     */
    public String getHoraTexto() {

        /* Se calcula la hora de inicio sumando
        la franja a la hora de apertura. */
        int horaInicio = 9 + franja;

        /* Cada reserva dura una hora. */
        int horaFin = horaInicio + 1;

        /* Se devuelve el horario como texto.
        Por ejemplo: 19:00-20:00. */
        return horaInicio + ":00-" + horaFin + ":00";
    }


    /**
     * Devuelve los datos de la reserva en una linea.
     *
     * @return String con los datos de la reserva.
     */
    @Override
    public String toString() {

        return "ID: " + id
                + " | Socio: " + socio.getNombre()
                + " | Pista: " + pista.getCodigo()
                + " | Hora: " + getHoraTexto()
                + " | Precio: " + precio;
    }
}
