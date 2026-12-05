
/**
 * Clase Pista.
 * Guarda los datos de una pista del polideportivo.
 */
public class Pista {

    // Atributos
    private String codigo;
    private String tipo;
    private double precioHora;
    private boolean cubierta;
    private boolean operativa;


    /**
     * Constructor que crea una pista con sus datos.
     *
     * @param codigo Codigo de la pista.
     * @param tipo Tipo de deporte de la pista.
     * @param precioHora Precio de la pista por hora.
     * @param cubierta Indica si la pista es cubierta o no.
     * @param operativa Indica si la pista esta operativa.
     */
    public Pista(String codigo, String tipo, double precioHora, boolean cubierta, boolean operativa) {

        /* Se comprueba que el codigo no sea null ni este vacio. */
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Codigo de pista incorrecto");
        }

        /* Se comprueba que el tipo de pista no sea null ni este vacio. */
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Tipo de pista incorrecto");
        }

        /* Se comprueba que el precio por hora sea mayor que 0. */
        if (precioHora <= 0) {
            throw new IllegalArgumentException("Error: Precio de pista incorrecto");
        }

        /* Fin de las comprobaciones. */

        /* Se guardan los datos recibidos en los atributos de la pista. */
        this.codigo = codigo;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.cubierta = cubierta;
        this.operativa = operativa;
    }


    // Getters

    /**
     * Devuelve el codigo de la pista.
     *
     * @return Codigo de la pista.
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Devuelve el tipo de pista.
     *
     * @return Tipo de deporte de la pista.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Devuelve el precio por hora de la pista.
     *
     * @return Precio por hora.
     */
    public double getPrecioHora() {
        return precioHora;
    }

    /**
     * Comprueba si la pista es cubierta.
     *
     * @return true si es cubierta y false si es descubierta.
     */
    public boolean isCubierta() {
        return cubierta;
    }

    /**
     * Comprueba si la pista esta operativa.
     *
     * @return true si esta operativa y false si esta fuera de servicio.
     */
    public boolean isOperativa() {
        return operativa;
    }


    // Setters

    /**
     * Cambia el estado de la pista.
     *
     * @param operativa Nuevo estado de la pista.
     */
    public void setOperativa(boolean operativa) {

        /* Se guarda el nuevo estado de la pista.
        true significa operativa y false fuera de servicio. */
        this.operativa = operativa;
    }


    /**
     * Devuelve los datos de la pista en una sola linea.
     *
     * @return String con los datos de la pista.
     */
    @Override
    public String toString() {

        return "Codigo: " + codigo
                + " | Tipo: " + tipo
                + " | Precio/hora: " + precioHora
                + " | Cubierta: " + cubierta
                + " | Operativa: " + operativa;
    }
}
