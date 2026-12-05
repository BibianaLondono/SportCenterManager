
public class PruebaPolideportivo {

    public static void main(String[] args) {

        /* Se crea un objeto Polideportivo.
        Su constructor prepara los arrays y las cinco pistas. */
        Polideportivo polideportivo = new Polideportivo();

        /* Se crean dos socios con datos correctos. */
        Socio socio1 = new Socio("12345678Z", "Ana",
                "Garcia", "612345678", 17, true);

        Socio socio2 = new Socio("00000000T", "Luis",
                "Perez", "698765432", 30, true);

        /* Se guardan los socios en el array del polideportivo. */
        polideportivo.altaSocio(socio1);
        polideportivo.altaSocio(socio2);

        /* Se muestra un mensaje para comprobar
        que los dos socios se han guardado sin errores. */
        System.out.println("Los dos socios se han guardado correctamente");


        /* Se crea otro socio con el mismo DNI de Ana,
        pero con un nombre diferente. */
        Socio socio3 = new Socio("12345678Z", "Maria",
                "Lopez", "611222333", 25, true);

        /* Se intenta guardar el socio en el polideportivo. */
        try {
            polideportivo.altaSocio(socio3);

            System.out.println("El tercer socio se ha guardado");

        } catch (IllegalArgumentException e) {

            /* Si el DNI está repetido, se muestra
            el mensaje del error sin cerrar el programa. */
            System.out.println(e.getMessage());
        }

        /* Se busca a Ana utilizando su DNI. */
        Socio encontrado = polideportivo.buscarSocioPorDni("12345678Z");

        if (encontrado != null) {
            System.out.println("Socio encontrado: " + encontrado.getNombre());
        } else {
            System.out.println("No se ha encontrado el socio");
        }

        /* Se busca un DNI que no hemos guardado. */
        Socio noEncontrado = polideportivo.buscarSocioPorDni("11111111H");

        if (noEncontrado == null) {
            System.out.println("No se ha encontrado ningun socio con ese DNI");
        }


        /* Se intenta cambiar el telefono de Ana. */
        boolean modificado = polideportivo.modificarTelefonoSocio(
                "12345678Z", "699888777");

        /* Se comprueba si el telefono se ha modificado. */
        if (modificado) {
            System.out.println("Telefono modificado correctamente");

            /* Buscamos de nuevo a Ana para ver su telefono actual. */
            Socio ana = polideportivo.buscarSocioPorDni("12345678Z");

            System.out.println("Nuevo telefono: " + ana.getTelefono());

        } else {
            System.out.println("No se ha encontrado el socio");
        }

        /* Se intenta modificar el telefono de un socio que no existe. */
        boolean modificado2 = polideportivo.modificarTelefonoSocio(
                "11111111H", "611222333");

        if (modificado2 == false) {
            System.out.println("No se ha encontrado el socio para modificar");
        }


        /* Se intenta desactivar a Ana utilizando su DNI. */
        boolean desactivado = polideportivo.desactivarSocio("12345678Z");

        if (desactivado) {
            System.out.println("Socio desactivado correctamente");

            /* Se busca a Ana para comprobar su estado actual. */
            Socio ana = polideportivo.buscarSocioPorDni("12345678Z");

            System.out.println("Estado activo: " + ana.isActivo());

        } else {
            System.out.println("No se ha encontrado el socio");
        }

        /* Se intenta desactivar un socio que no existe. */
        boolean desactivado2 = polideportivo.desactivarSocio("11111111H");

        if (desactivado2 == false) {
            System.out.println("No se ha encontrado el socio para desactivar");
        }

        /* Se muestran todos los socios guardados. */
        System.out.println("\nLISTADO DE SOCIOS");
        polideportivo.listarSocios();

        /* Se muestran todas las pistas del polideportivo. */
        System.out.println("\nLISTADO DE PISTAS");
        polideportivo.listarPistas();


        /* Se busca una pista que existe. */
        Pista pistaEncontrada = polideportivo.buscarPistaPorCodigo("PAD-1");

        if (pistaEncontrada != null) {
            System.out.println("Pista encontrada: " + pistaEncontrada.getCodigo());
        } else {
            System.out.println("No se ha encontrado la pista");
        }

        /* Se busca una pista que no existe. */
        Pista pistaNoEncontrada = polideportivo.buscarPistaPorCodigo("PAD-9");

        if (pistaNoEncontrada == null) {
            System.out.println("No existe ninguna pista con ese codigo");
        }


        /* Se desactiva la pista PAD-1. */
        boolean cambio = polideportivo.cambiarEstadoPista("PAD-1", false);

        if (cambio) {
            System.out.println("Estado de PAD-1 modificado correctamente");
        }

        /* Se busca la pista para comprobar su nuevo estado. */
        Pista pad1 = polideportivo.buscarPistaPorCodigo("PAD-1");

        System.out.println("PAD-1 operativa: " + pad1.isOperativa());

        /* Se intenta cambiar el estado de una pista inexistente. */
        boolean cambio2 = polideportivo.cambiarEstadoPista("PAD-9", false);

        if (cambio2 == false) {
            System.out.println("No se ha encontrado la pista para modificar");
        }

        System.out.println("\nPISTAS DESPUES DEL CAMBIO");
        polideportivo.listarPistas();

        /* Se consulta PAD-2 de 19:00 a 20:00. */
        Reserva reserva = polideportivo.consultarReserva("PAD-2", 10);

        if (reserva == null) {
            System.out.println("La pista PAD-2 esta libre a las 19:00");
        } else {
            System.out.println("La pista PAD-2 esta ocupada a las 19:00");
        }


        /* Se intenta reservar PAD-2 para Luis a las 19:00.
Luis esta activo y tiene 30 años. */
        try {

            Reserva nuevaReserva = polideportivo.crearReserva(
                    "00000000T", "PAD-2", 10);

            System.out.println("Reserva creada correctamente");
            System.out.println("ID de reserva: " + nuevaReserva.getId());

            /* Se comprueba que la casilla ya esta ocupada. */
            Reserva comprobacion = polideportivo.consultarReserva("PAD-2", 10);

            if (comprobacion != null) {
                System.out.println("La pista PAD-2 ahora esta ocupada");
            }

        } catch (ReservaException e) {

            /* Si alguna condicion falla, mostramos el motivo. */
            System.out.println(e.getMessage());
        }

        /* Se intenta reservar la misma pista y franja otra vez. */
        try {

            polideportivo.crearReserva("00000000T", "PAD-2", 10);

            System.out.println("Segunda reserva creada");

        } catch (ReservaException e) {

            System.out.println(e.getMessage());
        }


        /* PRUEBA 1: Ana intenta reservar estando desactivada. */
        try {

            polideportivo.crearReserva("12345678Z", "TEN-1", 3);

            System.out.println("Reserva creada para Ana");

        } catch (ReservaException e) {

            /* Debe mostrar un error porque Ana no esta activa. */
            System.out.println(e.getMessage());
        }


        /* PRUEBA 2: Luis intenta reservar una pista no operativa. */
        try {

            polideportivo.crearReserva("00000000T", "PAD-1", 4);

            System.out.println("Reserva creada en PAD-1");

        } catch (ReservaException e) {

            /* Debe mostrar un error porque PAD-1 esta desactivada. */
            System.out.println(e.getMessage());
        }


        /* PRUEBA 3: Luis intenta reservar otra pista
        en la misma franja horaria. */
        try {

            polideportivo.crearReserva("00000000T", "TEN-1", 10);

            System.out.println("Reserva creada en TEN-1");

        } catch (ReservaException e) {

            /* Debe mostrar un error porque Luis ya tiene
            otra pista reservada a las 19:00. */
            System.out.println(e.getMessage());
        }


        /* PRUEBA 4: Luis realiza su segunda reserva del dia. */
        try {

            polideportivo.crearReserva("00000000T", "TEN-1", 5);

            System.out.println("Segunda reserva de Luis creada");

        } catch (ReservaException e) {

            System.out.println(e.getMessage());
        }


        /* PRUEBA 5: Luis intenta hacer una tercera reserva. */
        try {

            polideportivo.crearReserva("00000000T", "FUT-1", 7);

            System.out.println("Tercera reserva de Luis creada");

        } catch (ReservaException e) {

            System.out.println(e.getMessage());
        }


        /* PRUEBA 6: Se intenta reservar una franja incorrecta.
        Las franjas validas van de 0 a 11. */
        try {

            polideportivo.crearReserva("00000000T", "TEN-2", 12);

            System.out.println("Reserva creada");

        } catch (ReservaException e) {

            /* Debe mostrar un error porque la franja 12 no existe. */
            System.out.println(e.getMessage());
        }


        /* PRUEBA 7: Se crea un socio de 13 años. */
        Socio socioMenor = new Socio("87654321X", "Pedro",
                "Lopez", "611333444", 13, true);

        /* Se guarda el socio en el polideportivo. */
        polideportivo.altaSocio(socioMenor);

        /* Se intenta crear una reserva para Pedro. */
        try {

            polideportivo.crearReserva("87654321X", "TEN-2", 3);

            System.out.println("Reserva creada para Pedro");

        } catch (ReservaException e) {

            /* Debe mostrar un error porque Pedro tiene menos de 14 años. */
            System.out.println(e.getMessage());
        }


        /* Se cancela la reserva de Luis en PAD-2 a las 19:00. */
        try {

            boolean cancelada = polideportivo.cancelarReserva("PAD-2", 10);

            if (cancelada) {
                System.out.println("Reserva cancelada correctamente");
            } else {
                System.out.println("No habia ninguna reserva para cancelar");
            }

            /* Comprobamos que la casilla ha quedado libre. */
            Reserva comprobacion = polideportivo.consultarReserva("PAD-2", 10);

            if (comprobacion == null) {
                System.out.println("La pista PAD-2 vuelve a estar libre");
            }

        } catch (ReservaException e) {

            System.out.println(e.getMessage());
        }

        /* Se intenta cancelar otra vez la misma reserva. */
        try {

            boolean cancelada2 = polideportivo.cancelarReserva("PAD-2", 10);

            if (cancelada2 == false) {
                System.out.println("No habia ninguna reserva para cancelar");
            }

        } catch (ReservaException e) {

            System.out.println(e.getMessage());
        }

        /* Se muestra el estado actual de todas las reservas. */
        polideportivo.mostrarCuadrante();

        /* Se muestran las reservas actuales de Luis. */
        polideportivo.mostrarReservasSocio("00000000T");

        /* Se muestran las reservas de Ana, que no tiene ninguna. */
        polideportivo.mostrarReservasSocio("12345678Z");

        /* Se intenta consultar un socio que no existe. */
        polideportivo.mostrarReservasSocio("11111111H");

        /* Se calcula y muestra el porcentaje de ocupacion. */
        double ocupacion = polideportivo.calcularOcupacion();

        System.out.printf("Porcentaje de ocupacion: %.2f%%%n", ocupacion);

        /* Se calcula la recaudacion total del polideportivo. */
        double recaudacion = polideportivo.calcularRecaudacion();

        /* Se muestra el resultado con dos decimales. */
        System.out.printf("Recaudacion total: %.2f euros%n", recaudacion);


        /* Se busca la franja con mas reservas. */
        int franjaMasOcupada = polideportivo.calcularFranjaMasOcupada();

        if (franjaMasOcupada == -1) {

            System.out.println("No hay reservas para calcular la franja");

        } else {

            /* Sumamos 9 porque la primera franja empieza a las 9:00. */
            int hora = 9 + franjaMasOcupada;

            System.out.println("Franja con mas reservas: " + hora + ":00");
        }


        /* Se busca al socio que tiene mas reservas. */
        Socio socioMasReservas = polideportivo.buscarSocioConMasReservas();

        if (socioMasReservas == null) {

            System.out.println("No hay socios con reservas");

        } else {

            System.out.println("Socio con mas reservas: "
                    + socioMasReservas.getNombre());
        }

    }

}
