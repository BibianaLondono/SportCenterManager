
public class PruebaReserva {

    public static void main(String[] args) {

        /* Se crea un socio de 17 años.
        Como es menor de 18, tiene un descuento del 20 %. */
        Socio socio1 = new Socio("12345678Z", "Ana",
                "Garcia", "612345678", 17, true);

        /* Se crea una pista descubierta que cuesta 10 euros por hora. */
        Pista pista1 = new Pista("PAD-2", "Padel", 10.0, false, true);

        /* Se crea una reserva en la franja 10.
        La franja 10 corresponde a las 19:00-20:00. */
        Reserva reserva1 = new Reserva(socio1, pista1, 10);

        /* Se muestran los datos de la reserva. */
        System.out.println(reserva1);

        /* Se comprueba el horario calculado. */
        System.out.println("Horario: " + reserva1.getHoraTexto());

        /* Se comprueba el precio final de la reserva. */
        System.out.println("Precio final: " + reserva1.getPrecio());


        /* Se crea una pista cubierta que cuesta 12 euros por hora.
        Como es cubierta, no necesita suplemento de iluminacion. */
        Pista pista2 = new Pista("PAD-1", "Padel", 12.0, true, true);

        /* Se crea una segunda reserva para Ana en la franja 11.
        Esta franja corresponde a las 20:00-21:00. */
        Reserva reserva2 = new Reserva(socio1, pista2, 11);

        /* Se muestran los datos de la segunda reserva. */
        System.out.println(reserva2);

        /* Se comprueba el precio de la segunda reserva. */
        System.out.println("Precio segunda reserva: " + reserva2.getPrecio());

    }
}
