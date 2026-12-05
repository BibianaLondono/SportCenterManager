
public class PruebaPista {

    public static void main(String[] args) {

        /* Se crea una pista con los datos de PAD-1.
        Es una pista de pádel, cuesta 12 euros por hora,
        es cubierta y está operativa. */
        Pista pista1 = new Pista("PAD-1", "Pádel", 12.0, true, true);

        /* Se muestran todos los datos de la pista. */
        System.out.println(pista1);

        /* Se cambia el estado de la pista a false.
        Esto significa que queda fuera de servicio. */
        pista1.setOperativa(false);

        /* Se comprueba que el estado haya cambiado. */
        System.out.println("Pista operativa: " + pista1.isOperativa());
    }
}
