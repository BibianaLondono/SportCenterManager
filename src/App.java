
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

        /* Creamos el Scanner para leer los datos del usuario. */
        Scanner sc = new Scanner(System.in);

        /* Variable donde guardaremos la opcion elegida. */
        int opcion = -1;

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

            /* Segun la opcion elegida, mostramos un mensaje. */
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
                    System.out.println("Has elegido Gestion de reservas");
                    break;

                case 4:
                    System.out.println("Has elegido Estadisticas");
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
        int opcion = -1;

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
        int opcion = -1;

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

}
