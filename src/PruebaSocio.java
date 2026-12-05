
public class PruebaSocio {

    public static void main(String[] args) {

        // Se crea un socio con datos correctos.
        Socio socio1 = new Socio("12345678Z", "Ana",
                "Garcia", "612345678", 17, true);

        // Se muestran los datos del socio.
        System.out.println(socio1);

        // Se comprueba si el socio tiene descuento.
        System.out.println("Tiene descuento: "
                + socio1.tieneDescuento());

        // Se crea otro socio para comprobar que el ID aumenta.
        Socio socio2 = new Socio("87654321X", "Luis",
                "Perez", "698765432", 30, true);

        // Se muestra el ID de los dos socios.
        System.out.println("ID del primer socio: " + socio1.getId());
        System.out.println("ID del segundo socio: " + socio2.getId());

        // Se intenta crear un socio con un DNI incorrecto.
        try {
            Socio socio3 = new Socio("12345678A", "Maria",
                    "Lopez", "611222333", 25, true);

            System.out.println(socio3);

        } catch (IllegalArgumentException e) {

            // Se muestra el mensaje de error del constructor.
            System.out.println(e.getMessage());
        }

    }
}
