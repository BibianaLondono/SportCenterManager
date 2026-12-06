
import java.util.Scanner;

/**
 * Clase principal del programa SportCenterManager. Permite utilizar el
 * polideportivo mediante un menu.
 */
public class App {

    /**
     * Metodo principal del programa.
     *
     * @param args Argumentos de la linea de comandos.
     */
    public static void main(String[] args) {

        /* Creamos el objeto que gestiona el polideportivo. */
        Polideportivo polideportivo = new Polideportivo();

        /* Cargamos los socios y las reservas de prueba. */
        cargarDatosIniciales(polideportivo);

        /* Creamos el Scanner para leer los datos del usuario. */
        Scanner sc = new Scanner(System.in);

        /* Variable donde guardaremos la opcion elegida. */
        int opcion;

        /* El menu se repite hasta que el usuario elige salir. */
        do {

            System.out.println("\n===== SPORT CENTER MANAGER =====");
            System.out.println("1. Gestion de socios");
            System.out.println("2. Gestion de pistas");
            System.out.println("3. Gestion de reservas");
            System.out.println("4. Estadisticas");
            System.out.println("0. Salir");

            System.out.print("Elige una opcion: ");

            /* Llamamos al metodo que lee un numero entero
            y controla si el usuario escribe algo incorrecto. */
            opcion = leerEntero(sc);

            /* Segun la opcion elegida, entramos en el menu correspondiente. */
            switch (opcion) {

                case 1:
                    /* Abrimos el menu de gestion de socios. */
                    menuSocios(sc, polideportivo);
                    break;

                case 2:
                    /* Abrimos el menu de gestion de pistas. */
                    menuPistas(sc, polideportivo);
                    break;

                case 3:
                    /* Abrimos el menu de gestion de reservas. */
                    menuReservas(sc, polideportivo);
                    break;

                case 4:
                    /* Entramos en el menu de estadisticas. */
                    menuEstadisticas(sc, polideportivo);
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Error: Opcion no valida");
                    break;
            }

        } while (opcion != 0);

        /* Cerramos el Scanner al finalizar el programa. */
        sc.close();
    }

    /**
     * Lee un numero entero introducido por el usuario. Si escribe algo
     * incorrecto, vuelve a pedirlo.
     *
     * @param sc Scanner utilizado para leer.
     * @return El numero entero introducido.
     */
    public static int leerEntero(Scanner sc) {

        /* Variable donde guardaremos el numero. */
        int numero = 0;

        /* Indica si hemos conseguido leer un numero valido. */
        boolean correcto = false;

        /* Repetimos hasta que el usuario escriba un entero. */
        while (!correcto) {

            try {

                /* Leemos una linea completa de texto. */
                String texto = sc.nextLine();

                /* Intentamos convertir el texto en un entero. */
                numero = Integer.parseInt(texto);

                /* Si no hay error, la conversion ha funcionado. */
                correcto = true;

            } catch (NumberFormatException e) {

                /* Si el usuario escribe letras u otro valor
                incorrecto, mostramos el error y repetimos. */
                System.out.print("Error: Introduce un numero entero: ");
            }
        }

        /* Devolvemos el numero que ha escrito el usuario. */
        return numero;
    }

    /**
     * Muestra el menu de gestion de socios.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto que gestiona los socios.
     */
    public static void menuSocios(Scanner sc, Polideportivo polideportivo) {

        /* Variable para guardar la opcion elegida. */
        int opcion;

        /* Repetimos el menu hasta elegir volver. */
        do {

            System.out.println("\n===== GESTION DE SOCIOS =====");
            System.out.println("1. Dar de alta un socio");
            System.out.println("2. Listar socios");
            System.out.println("3. Buscar socio por DNI");
            System.out.println("4. Modificar telefono");
            System.out.println("5. Desactivar socio");
            System.out.println("0. Volver al menu principal");

            System.out.print("Elige una opcion: ");
            opcion = leerEntero(sc);

            switch (opcion) {

                case 1:
                    /* Pedimos los datos y damos de alta un socio. */
                    darAltaSocio(sc, polideportivo);
                    break;

                case 2:
                    /* Mostramos los socios guardados en el polideportivo. */
                    polideportivo.listarSocios();
                    break;

                case 3:
                    /* Buscar un socio por DNI. */
                    buscarSocio(sc, polideportivo);
                    break;

                case 4:
                    /* Modificar el telefono de un socio. */
                    modificarTelefonoSocio(sc, polideportivo);
                    break;

                case 5:
                    /* Desactivamos un socio utilizando su DNI. */
                    desactivarSocio(sc, polideportivo);
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Error: Opcion no valida");
                    break;
            }

        } while (opcion != 0);
    }

    /**
     * Pide los datos de un socio y lo guarda en el polideportivo.
     *
     * @param sc Scanner utilizado para leer los datos.
     * @param polideportivo Objeto donde se guardan los socios.
     */
    public static void darAltaSocio(Scanner sc, Polideportivo polideportivo) {

        /* Pedimos los datos del nuevo socio. */
        System.out.println("\n===== ALTA DE SOCIO =====");

        System.out.print("Introduce el DNI: ");
        String dni = sc.nextLine();

        System.out.print("Introduce el nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Introduce los apellidos: ");
        String apellidos = sc.nextLine();

        System.out.print("Introduce el telefono: ");
        String telefono = sc.nextLine();

        System.out.print("Introduce la edad: ");
        int edad = leerEntero(sc);

        try {

            /* Creamos el socio con los datos introducidos.
            Al darse de alta, el socio comienza activo. */
            Socio nuevoSocio = new Socio(
                    dni, nombre, apellidos, telefono, edad, true);

            /* Intentamos guardar el socio en el polideportivo. */
            polideportivo.altaSocio(nuevoSocio);

            System.out.println("Socio guardado correctamente");

        } catch (IllegalArgumentException e) {

            /* Si algun dato es incorrecto o el DNI esta repetido,
            mostramos el mensaje sin cerrar el programa. */
            System.out.println(e.getMessage());
        }
    }

    /**
     * Busca un socio utilizando su DNI.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto donde buscamos el socio.
     */
    public static void buscarSocio(Scanner sc, Polideportivo polideportivo) {

        /* Pedimos el DNI del socio que queremos buscar. */
        System.out.println("\n===== BUSCAR SOCIO =====");

        System.out.print("Introduce el DNI: ");
        String dni = sc.nextLine();

        /* Buscamos el socio en el polideportivo. */
        Socio socio = polideportivo.buscarSocioPorDni(dni);

        /* Comprobamos si hemos encontrado al socio. */
        if (socio == null) {

            System.out.println("No se ha encontrado el socio");

        } else {

            /* Mostramos los datos del socio encontrado. */
            System.out.println("Socio encontrado:");
            System.out.println(socio);
        }
    }

    /**
     * Permite modificar el telefono de un socio.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto donde buscamos el socio.
     */
    public static void modificarTelefonoSocio(
            Scanner sc, Polideportivo polideportivo) {

        /* Pedimos el DNI del socio. */
        System.out.println("\n===== MODIFICAR TELEFONO =====");

        System.out.print("Introduce el DNI: ");
        String dni = sc.nextLine();

        /* Pedimos el nuevo telefono. */
        System.out.print("Introduce el nuevo telefono: ");
        String telefono = sc.nextLine();

        try {

            /* Llamamos al metodo que ya tenemos
            programado en Polideportivo. */
            boolean modificado = polideportivo.modificarTelefonoSocio(dni, telefono);

            if (modificado) {

                System.out.println("Telefono modificado correctamente");

            } else {

                System.out.println("No se ha encontrado el socio");
            }

        } catch (IllegalArgumentException e) {

            /* Controlamos si el telefono introducido es incorrecto. */
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permite desactivar un socio buscando su DNI.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto donde buscamos el socio.
     */
    public static void desactivarSocio(Scanner sc, Polideportivo polideportivo) {

        /* Pedimos el DNI del socio que queremos desactivar. */
        System.out.println("\n===== DESACTIVAR SOCIO =====");

        System.out.print("Introduce el DNI: ");
        String dni = sc.nextLine();

        /* Llamamos al metodo que ya tenemos en Polideportivo. */
        boolean desactivado = polideportivo.desactivarSocio(dni);

        /* Comprobamos si hemos conseguido desactivar al socio. */
        if (desactivado) {

            System.out.println("Socio desactivado correctamente");

        } else {

            System.out.println("No se ha encontrado el socio");
        }
    }

    /**
     * Muestra el menu de gestion de pistas.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto que gestiona las pistas.
     */
    public static void menuPistas(Scanner sc, Polideportivo polideportivo) {

        /* Variable para guardar la opcion elegida. */
        int opcion;

        /* Repetimos el menu hasta elegir volver. */
        do {

            System.out.println("\n===== GESTION DE PISTAS =====");
            System.out.println("1. Listar pistas");
            System.out.println("2. Cambiar estado de una pista");
            System.out.println("0. Volver al menu principal");

            System.out.print("Elige una opcion: ");
            opcion = leerEntero(sc);

            switch (opcion) {

                case 1:

                    /* Mostramos las pistas del polideportivo. */
                    polideportivo.listarPistas();
                    break;

                case 2:

                    /* Cambiamos el estado operativo de una pista. */
                    modificarEstadoPista(sc, polideportivo);
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Error: Opcion no valida");
                    break;
            }

        } while (opcion != 0);
    }

    /**
     * Permite cambiar el estado operativo de una pista.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto que gestiona las pistas.
     */
    public static void modificarEstadoPista(
            Scanner sc, Polideportivo polideportivo) {

        /* Pedimos el codigo de la pista. */
        System.out.println("\n===== CAMBIAR ESTADO DE PISTA =====");

        System.out.print("Introduce el codigo de la pista: ");
        String codigo = sc.nextLine();

        /* Preguntamos que estado queremos establecer. */
        System.out.println("1. Poner la pista operativa");
        System.out.println("2. Poner la pista no operativa");

        System.out.print("Elige una opcion: ");
        int opcion = leerEntero(sc);

        /* Variable donde guardamos el nuevo estado. */
        boolean operativa;

        if (opcion == 1) {

            operativa = true;

        } else if (opcion == 2) {

            operativa = false;

        } else {
            /* Si la opcion no es valida, salimos sin cambiar la pista. */
            System.out.println("Error: Opcion no valida");
            return;
        }

        /* Intentamos cambiar el estado de la pista. */
        boolean modificada = polideportivo.cambiarEstadoPista(
                codigo, operativa);

        if (modificada) {

            System.out.println("Estado de la pista modificado correctamente");

        } else {

            System.out.println("Error: No se ha encontrado la pista");
        }

    }

    /**
     * Muestra el menu de gestion de reservas.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto que gestiona las reservas.
     */
    public static void menuReservas(Scanner sc, Polideportivo polideportivo) {

        /* Variable para guardar la opcion elegida. */
        int opcion;

        /* Repetimos el menu hasta que el usuario elija volver. */
        do {

            System.out.println("\n===== GESTION DE RESERVAS =====");
            System.out.println("1. Mostrar cuadrante de reservas");
            System.out.println("2. Consultar disponibilidad");
            System.out.println("3. Crear reserva");
            System.out.println("4. Cancelar reserva");
            System.out.println("5. Mostrar reservas de un socio");
            System.out.println("0. Volver al menu principal");

            System.out.print("Elige una opcion: ");
            opcion = leerEntero(sc);

            switch (opcion) {

                case 1:
                    /* Mostramos el cuadrante de todas las pistas. */
                    polideportivo.mostrarCuadrante();
                    break;

                case 2:
                    /* Consultamos si una pista esta libre. */
                    consultarDisponibilidad(sc, polideportivo);
                    break;

                case 3:
                    /* Creamos una nueva reserva. */
                    hacerReserva(sc, polideportivo);
                    break;

                case 4:
                    /* Cancelamos una reserva. */
                    cancelarReserva(sc, polideportivo);
                    break;

                case 5:
                    /* Mostramos las reservas de un socio. */
                    consultarReservasSocio(sc, polideportivo);
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Error: Opcion no valida");
                    break;
            }

        } while (opcion != 0);
    }

    /**
     * Consulta si una pista tiene una reserva en una franja.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto que gestiona las reservas.
     */
    public static void consultarDisponibilidad(
            Scanner sc, Polideportivo polideportivo) {

        System.out.println("\n===== CONSULTAR DISPONIBILIDAD =====");

        /* Pedimos el codigo de la pista. */
        System.out.print("Introduce el codigo de la pista: ");
        String codigo = sc.nextLine();

        /* Pedimos la hora de inicio, entre las 9 y las 20. */
        System.out.print("Introduce la hora (9 a 20): ");
        int hora = leerEntero(sc);

        /* Comprobamos que la hora sea valida. */
        if (hora < 9 || hora > 20) {
            System.out.println("Error: Hora no valida");
            return;
        }

        /* Comprobamos que la pista exista. */
        Pista pista = polideportivo.buscarPistaPorCodigo(codigo);

        if (pista == null) {
            System.out.println("Error: La pista no existe");
            return;
        }

        /* Convertimos la hora en una posicion del array. */
        int franja = hora - 9;

        /* Si devuelve null, no hay reserva en esa posicion. */
        Reserva reserva = polideportivo.consultarReserva(codigo, franja);

        if (reserva == null) {
            System.out.println("La pista esta libre a las " + hora + ":00");
        } else {
            System.out.println("La pista ya esta reservada a las " + hora + ":00");
        }
    }

    /**
     * Permite crear una reserva desde el menu.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto que gestiona las reservas.
     */
    public static void hacerReserva(
            Scanner sc, Polideportivo polideportivo) {

        System.out.println("\n===== CREAR RESERVA =====");

        /* Pedimos los datos necesarios para reservar. */
        System.out.print("Introduce el DNI del socio: ");
        String dni = sc.nextLine();

        System.out.print("Introduce el codigo de la pista: ");
        String codigo = sc.nextLine();

        System.out.print("Introduce la hora (9 a 20): ");
        int hora = leerEntero(sc);

        /* Comprobamos que la hora este dentro del horario. */
        if (hora < 9 || hora > 20) {
            System.out.println("Error: Hora no valida");
            return;
        }

        /* Convertimos la hora en la franja correspondiente. */
        int franja = hora - 9;

        try {

            /* Polideportivo comprueba todas las condiciones. */
            Reserva reserva = polideportivo.crearReserva(dni, codigo, franja);

            /* Mostramos los datos de la reserva creada. */
            System.out.println("Reserva creada correctamente");
            System.out.println("ID de reserva: " + reserva.getId());

            System.out.printf("Precio: %.2f euros%n", reserva.getPrecio());

        } catch (ReservaException e) {

            /* Mostramos el motivo por el que no se pudo reservar. */
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permite cancelar una reserva indicando la pista y la hora.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto que gestiona las reservas.
     */
    public static void cancelarReserva(Scanner sc, Polideportivo polideportivo) {

        System.out.println("\n===== CANCELAR RESERVA =====");

        /* Pedimos el codigo de la pista. */
        System.out.print("Introduce el codigo de la pista: ");
        String codigo = sc.nextLine();

        /* Pedimos la hora de la reserva. */
        System.out.print("Introduce la hora (9 a 20): ");
        int hora = leerEntero(sc);

        /* Comprobamos que la hora sea valida. */
        if (hora < 9 || hora > 20) {
            System.out.println("Error: Hora no valida");
            return;
        }

        /* Convertimos la hora en una posicion de la matriz. */
        int franja = hora - 9;

        try {

            /* Intentamos cancelar la reserva. */
            boolean cancelada = polideportivo.cancelarReserva(codigo, franja);

            if (cancelada) {

                System.out.println("Reserva cancelada correctamente");

            } else {

                System.out.println("No se ha encontrado ninguna reserva para cancelar");
            }

        } catch (ReservaException e) {

            /* Mostramos el error sin cerrar el programa. */
            System.out.println(e.getMessage());
        }
    }

    /**
     * Muestra todas las reservas de un socio buscando su DNI.
     *
     * @param sc Scanner utilizado para leer.
     * @param polideportivo Objeto que gestiona las reservas.
     */
    public static void consultarReservasSocio(
            Scanner sc, Polideportivo polideportivo) {

        System.out.println("\n===== RESERVAS DE UN SOCIO =====");

        /* Pedimos el DNI del socio. */
        System.out.print("Introduce el DNI del socio: ");
        String dni = sc.nextLine();

        /* Comprobamos primero que el socio exista. */
        Socio socio = polideportivo.buscarSocioPorDni(dni);

        if (socio == null) {
            System.out.println("Error: No se ha encontrado el socio");
            return;
        }

        /* Mostramos las reservas utilizando el metodo
        que ya tenemos programado en Polideportivo. */
        polideportivo.mostrarReservasSocio(dni);
    }

    /**
     * Muestra el menu de estadisticas del polideportivo.
     *
     * @param sc Scanner utilizado para leer las opciones.
     * @param polideportivo Objeto que gestiona el polideportivo.
     */
    public static void menuEstadisticas(Scanner sc, Polideportivo polideportivo) {

        int opcion;

        do {

            /* Mostramos las opciones del menu. */
            System.out.println("\n===== ESTADISTICAS =====");
            System.out.println("1. Porcentaje de ocupacion");
            System.out.println("2. Recaudacion total");
            System.out.println("3. Franja con mas reservas");
            System.out.println("4. Socio con mas reservas");
            System.out.println("0. Volver al menu principal");

            System.out.print("Elige una opcion: ");
            opcion = leerEntero(sc);

            switch (opcion) {

                case 1:
                    /* Calculamos el porcentaje de ocupacion. */
                    double ocupacion = polideportivo.calcularOcupacion();

                    System.out.printf("Porcentaje de ocupacion: %.2f%%%n", ocupacion);
                    break;

                case 2:
                    /* Calculamos el dinero recaudado. */
                    double recaudacion = polideportivo.calcularRecaudacion();

                    System.out.printf("Recaudacion total: %.2f euros%n", recaudacion);
                    break;

                case 3:
                    /* Buscamos la hora que tiene mas reservas. */
                    int franja = polideportivo.calcularFranjaMasOcupada();

                    if (franja == -1) {
                        System.out.println("Todavia no hay reservas");
                    } else {
                        int hora = 9 + franja;
                        System.out.printf("Franja con mas reservas: %02d:00%n", hora);
                    }
                    break;

                case 4:
                    /* Buscamos al socio con mas reservas. */
                    Socio socio = polideportivo.buscarSocioConMasReservas();

                    if (socio == null) {
                        System.out.println("Todavia no hay reservas");
                    } else {
                        System.out.println("Socio con mas reservas: " + socio.getNombre());
                    }
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Error: Opcion no valida");
            }

        } while (opcion != 0);
    }

    /**
     * Carga seis socios y cuatro reservas de prueba al iniciar el programa.
     *
     * @param polideportivo Objeto donde guardamos los datos.
     */
    public static void cargarDatosIniciales(Polideportivo polideportivo) {

        try {

            /* Creamos los seis socios con datos de prueba. */
            Socio socio1 = new Socio("12345678Z", "Bibiana", "Agudelo", "600000001", 25, true);
            Socio socio2 = new Socio("00000000T", "Marcos", "Pedroza", "600000002", 30, true);
            Socio socio3 = new Socio("11111111H", "Sebastian", "Sanz", "600000003", 17, true);
            Socio socio4 = new Socio("22222222J", "Maria", "Pelaez", "600000004", 67, true);
            Socio socio5 = new Socio("33333333P", "Emanuel", "Rodriguez", "600000005", 22, true);
            Socio socio6 = new Socio("44444444A", "Aaron", "Londoño", "600000006", 14, true);

            /* Guardamos los socios en el polideportivo. */
            polideportivo.altaSocio(socio1);
            polideportivo.altaSocio(socio2);
            polideportivo.altaSocio(socio3);
            polideportivo.altaSocio(socio4);
            polideportivo.altaSocio(socio5);
            polideportivo.altaSocio(socio6);

            /* Creamos cuatro reservas de prueba. */
            // La franja 0 corresponde a las 09:00.
            // La franja 5 corresponde a las 14:00.
            // La franja 10 corresponde a las 19:00.
            // La franja 11 corresponde a las 20:00.
            polideportivo.crearReserva("12345678Z", "PAD-1", 0);
            polideportivo.crearReserva("00000000T", "PAD-2", 10);
            polideportivo.crearReserva("11111111H", "TEN-1", 5);
            polideportivo.crearReserva("22222222J", "TEN-2", 11);

            System.out.println("Datos iniciales cargados correctamente");

        } catch (IllegalArgumentException e) {

            /* Mostramos el error si algun dato de socio es incorrecto. */
            System.out.println("Error al cargar los socios: " + e.getMessage());

        } catch (ReservaException e) {

            /* Mostramos el error si alguna reserva no se puede crear. */
            System.out.println("Error al cargar las reservas: " + e.getMessage());
        }
    }

}
