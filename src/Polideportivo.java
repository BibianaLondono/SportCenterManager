
/**
 * Clase Polideportivo.
 * Guarda y gestiona los socios, las pistas y las reservas.
 */
public class Polideportivo {

    // Constantes
    private static final int MAX_SOCIOS = 100;
    private static final int NUM_FRANJAS = 12;
    private static final int HORA_APERTURA = 9;
    private static final int MAX_RESERVAS_SOCIO = 2;

    // Atributos
    private final Socio[] socios;
    private int numSocios;
    private final Pista[] pistas;
    private final Reserva[][] cuadrante;

    /**
     * Constructor que prepara los arrays del polideportivo.
     */
    public Polideportivo() {

        /* Se crea un array con espacio para 100 socios.
        Al principio todas las posiciones están vacías (null). */
        socios = new Socio[MAX_SOCIOS];

        /* Se inicia el contador de socios en 0,
        porque todavía no hay ningún socio guardado. */
        numSocios = 0;

        /* Se crea un array para guardar las 5 pistas. */
        pistas = new Pista[5];

        /* Se crean las 5 pistas con los datos de la rúbrica. */
        pistas[0] = new Pista("PAD-1", "Padel", 12.0, true, true);
        pistas[1] = new Pista("PAD-2", "Padel", 10.0, false, true);
        pistas[2] = new Pista("TEN-1", "Tenis", 9.0, false, true);
        pistas[3] = new Pista("TEN-2", "Tenis", 11.0, true, true);
        pistas[4] = new Pista("FUT-1", "Futbol sala", 30.0, true, true);

        /* Se crea una matriz para guardar las reservas.
        Tiene 5 filas (una por pista) y 12 columnas
        (una por cada franja horaria). */
        cuadrante = new Reserva[pistas.length][NUM_FRANJAS];

        /* Al principio todas las posiciones de la matriz
        contienen null, lo que significa que están libres. */
    }

    /**
     * Guarda un socio en el array si hay espacio y si su DNI no está repetido.
     *
     * @param socio Socio que queremos guardar.
     * @throws IllegalArgumentException Si el socio no se puede añadir.
     */
    public void altaSocio(Socio socio) {

        /* Se comprueba que el socio recibido no sea null.
        Si es null, significa que no hemos recibido un socio. */
        if (socio == null) {
            throw new IllegalArgumentException("Error: Socio no valido");
        }

        /* Se comprueba si el array está lleno.
        MAX_SOCIOS es 100 y numSocios indica cuantos hay guardados. */
        if (numSocios >= MAX_SOCIOS) {
            throw new IllegalArgumentException("Error: No hay espacio para mas socios");
        }

        /* Se recorren los socios que ya están guardados.
        Empezamos en 0 y terminamos antes de numSocios. */
        for (int i = 0; i < numSocios; i++) {

            /* Se compara el DNI del socio guardado
            con el DNI del nuevo socio. */
            if (socios[i].getDni().equals(socio.getDni())) {
                throw new IllegalArgumentException("Error: El DNI ya existe");
            }
        }

        /* Si llegamos aquí, significa que hay espacio
        y que el DNI no está repetido.

        Guardamos el nuevo socio en la siguiente posición libre. */
        socios[numSocios] = socio;

        /* Aumentamos el contador porque ahora tenemos
        un socio más guardado en el array. */
        numSocios++;
    }

    /**
     * Busca un socio por su DNI.
     *
     * @param dni DNI del socio que queremos buscar.
     * @return El socio encontrado o null si no existe.
     */
    public Socio buscarSocioPorDni(String dni) {

        /* Se recorren solamente las posiciones del array
        donde tenemos socios guardados. */
        for (int i = 0; i < numSocios; i++) {

            /* Se compara el DNI guardado con el DNI
            que hemos recibido como parametro. */
            if (socios[i].getDni().equals(dni)) {

                /* Si coinciden, devolvemos el socio encontrado. */
                return socios[i];
            }
        }

        /* Si termina el for sin encontrar el DNI,
        devolvemos null porque ese socio no existe. */
        return null;
    }

    /**
     * Modifica el telefono de un socio buscando su DNI.
     *
     * @param dni DNI del socio que queremos modificar.
     * @param nuevoTelefono Nuevo numero de telefono.
     * @return true si se ha modificado o false si el socio no existe.
     */
    public boolean modificarTelefonoSocio(String dni, String nuevoTelefono) {

        /* Se busca al socio utilizando el metodo
        buscarSocioPorDni() que ya hemos creado. */
        Socio socio = buscarSocioPorDni(dni);

        /* Si el socio no existe, el metodo devuelve null.
        En ese caso no podemos modificar su teléfono. */
        if (socio == null) {
            return false;
        }

        /* Si hemos encontrado al socio, utilizamos
        su setter para cambiar el teléfono.
        El setter ya comprueba que el teléfono sea válido. */
        socio.setTelefono(nuevoTelefono);

        /* Devolvemos true porque el teléfono
        se ha modificado correctamente. */
        return true;
    }

    /**
     * Desactiva un socio buscando su DNI.
     *
     * @param dni DNI del socio que queremos desactivar.
     * @return true si se ha encontrado o false si no existe.
     */
    public boolean desactivarSocio(String dni) {

        /* Se busca al socio utilizando el metodo
        buscarSocioPorDni() que ya tenemos creado. */
        Socio socio = buscarSocioPorDni(dni);

        /* Si el socio no existe, no podemos desactivarlo. */
        if (socio == null) {
            return false;
        }

        /* Si existe, cambiamos su estado a false.
        No eliminamos el socio del array. */
        socio.setActivo(false);

        /* Devolvemos true porque hemos encontrado
        al socio y lo hemos desactivado. */
        return true;
    }

    /**
     * Muestra por pantalla todos los socios guardados en una tabla con las
     * columnas alineadas.
     */
    public void listarSocios() {

        /* Si no hay socios guardados, mostramos un mensaje. */
        if (numSocios == 0) {
            System.out.println("No hay socios registrados");
            return;
        }

        /* Se muestran los títulos de las columnas.
        printf permite reservar un ancho para cada dato. */
        System.out.printf("%-4s %-10s %-12s %-15s %-10s %-5s %-8s%n",
                "ID", "DNI", "Nombre", "Apellidos",
                "Telefono", "Edad", "Activo");

        System.out.println("-----------------------------------------------------------------------");

        /* Se recorren todos los socios guardados. */
        for (int i = 0; i < numSocios; i++) {

            /* Guardamos el socio actual en una variable
            para no escribir socios[i] tantas veces. */
            Socio socio = socios[i];

            /* Se muestran sus datos en una fila de la tabla. */
            System.out.printf("%-4d %-10s %-12s %-15s %-10s %-5d %-8s%n",
                    socio.getId(),
                    socio.getDni(),
                    socio.getNombre(),
                    socio.getApellidos(),
                    socio.getTelefono(),
                    socio.getEdad(),
                    /*Se usa una ternaria para mostrar "Si" o "No" según el estado activo del socio.*/
                    socio.isActivo() ? "Si" : "No");
        }
    }

    /**
     * Muestra por pantalla todas las pistas del polideportivo con sus datos y
     * su estado.
     */
    public void listarPistas() {

        /* Se muestran los titulos de las columnas.
        printf permite que los datos queden alineados. */
        System.out.printf("%-8s %-15s %-12s %-10s %-10s%n",
                "Codigo", "Tipo", "Precio/hora", "Cubierta", "Operativa");

        System.out.println("-------------------------------------------------------------");

        /* Se recorren las cinco pistas guardadas en el array. */
        for (int i = 0; i < pistas.length; i++) {

            /* Guardamos la pista actual en una variable
            para escribir menos codigo. */
            Pista pista = pistas[i];

            /* Se muestran los datos de la pista.
            %.2f indica que el precio tendra dos decimales. */
            System.out.printf("%-8s %-15s %-12.2f %-10s %-10s%n",
                    pista.getCodigo(),
                    pista.getTipo(),
                    pista.getPrecioHora(),
                    pista.isCubierta() ? "Si" : "No",
                    pista.isOperativa() ? "Si" : "No");
        }
    }

    /**
     * Busca una pista utilizando su codigo.
     *
     * @param codigo Codigo de la pista que queremos buscar.
     * @return La pista encontrada o null si no existe.
     */
    public Pista buscarPistaPorCodigo(String codigo) {

        /* Se recorren todas las pistas del array. */
        for (int i = 0; i < pistas.length; i++) {

            /* Se compara el código de la pista actual
            con el código que queremos buscar. */
            if (pistas[i].getCodigo().equals(codigo)) {

                /* Si coinciden, devolvemos la pista encontrada. */
                return pistas[i];
            }
        }

        /* Si termina el for y no hemos encontrado
        ninguna pista con ese código, devolvemos null. */
        return null;
    }

    /**
     * Busca la posicion de una pista dentro del array.
     *
     * @param codigo Codigo de la pista que buscamos.
     * @return La posicion de la pista o -1 si no existe.
     */
    private int buscarPosicionPista(String codigo) {

        /* Se recorren todas las posiciones del array de pistas. */
        for (int i = 0; i < pistas.length; i++) {

            /* Si encontramos el codigo, devolvemos
            directamente la posicion donde esta la pista. */
            if (pistas[i].getCodigo().equals(codigo)) {
                return i;
            }
        }

        /* Si termina el for sin encontrar la pista,
        devolvemos -1 porque no es una posición valida. */
        return -1;
    }

    /**
     * Comprueba que un socio no tenga otra reserva a la misma hora y que no
     * haya alcanzado el limite de dos reservas.
     *
     * @param dni DNI del socio que quiere reservar.
     * @param franja Franja horaria solicitada.
     * @throws ReservaException Si el socio no puede reservar.
     */
    private void comprobarReservasSocio(String dni, int franja)
            throws ReservaException {

        /* Contador de reservas que tiene el socio. */
        int reservasSocio = 0;

        /* Se recorren todas las pistas. */
        for (int i = 0; i < pistas.length; i++) {

            /* Se recorren las 12 franjas de cada pista. */
            for (int j = 0; j < NUM_FRANJAS; j++) {

                /* Se consulta la reserva guardada en esa casilla. */
                Reserva reserva = cuadrante[i][j];

                /* Si la casilla no esta vacia y la reserva
                pertenece al socio, aumentamos el contador. */
                if (reserva != null
                        && reserva.getSocio().getDni().equals(dni)) {

                    reservasSocio++;

                    /* Si la franja coincide, el socio ya tiene
                    otra reserva a esa misma hora. */
                    if (j == franja) {
                        throw new ReservaException(
                                "Error: El socio ya tiene una reserva a esa hora");
                    }
                }
            }
        }

        /* Se comprueba que no haya llegado al limite diario. */
        if (reservasSocio >= MAX_RESERVAS_SOCIO) {
            throw new ReservaException(
                    "Error: El socio ya tiene dos reservas");
        }
    }

    /**
     * Cambia el estado de una pista y avisa si tiene reservas cuando se pone
     * fuera de servicio.
     *
     * @param codigo Codigo de la pista.
     * @param operativa Nuevo estado de la pista.
     * @return true si se encuentra la pista, false si no existe.
     */
    public boolean cambiarEstadoPista(String codigo, boolean operativa) {

        /* Buscamos la pista utilizando el metodo que ya tenemos. */
        Pista pista = buscarPistaPorCodigo(codigo);

        /* Si la pista no existe, no podemos cambiar su estado. */
        if (pista == null) {
            return false;
        }

        /* Si vamos a poner la pista no operativa,
        comprobamos si tiene reservas existentes. */
        if (operativa == false) {

            int cantidadReservas = 0;

            /* Recorremos las pistas para encontrar su posicion. */
            for (int i = 0; i < pistas.length; i++) {

                if (pistas[i] == pista) {

                    /* Recorremos las franjas de esa pista. */
                    for (int j = 0; j < NUM_FRANJAS; j++) {

                        if (cuadrante[i][j] != null) {
                            cantidadReservas++;
                        }
                    }
                }
            }

            /* Mostramos el aviso en singular o plural. */
            if (cantidadReservas == 1) {

                System.out.println("Aviso: La pista tiene 1 reserva existente");

            } else if (cantidadReservas > 1) {

                System.out.println("Aviso: La pista tiene "
                        + cantidadReservas + " reservas existentes");
            }
        }

        /* Cambiamos el estado de la pista. */
        pista.setOperativa(operativa);

        /* Devolvemos true porque la pista existe. */
        return true;
    }

    /**
     * Consulta si existe una reserva en una pista y franja.
     *
     * @param codigo Código de la pista que queremos consultar.
     * @param franja Número de franja horaria, de 0 a 11.
     * @return La reserva encontrada o null si la casilla esta libre.
     * @throws IllegalArgumentException Si la pista o la franja no son válidas.
     */
    public Reserva consultarReserva(String codigo, int franja) {

        /* Se comprueba que la franja este entre 0 y 11. */
        if (franja < 0 || franja >= NUM_FRANJAS) {
            throw new IllegalArgumentException("Error: Franja no valida");
        }

        /* Se recorren las pistas para encontrar su posición. */
        for (int i = 0; i < pistas.length; i++) {

            /* Se compara el código de cada pista
            con el código que queremos consultar. */
            if (pistas[i].getCodigo().equals(codigo)) {

                /* Devolvemos lo que hay en esa casilla.
                Sera null si esta libre o una Reserva si esta ocupada. */
                return cuadrante[i][franja];
            }
        }

        /* Si no existe ninguna pista con ese codigo,
        mostramos un error. */
        throw new IllegalArgumentException("Error: La pista no existe");
    }

    /**
     * Crea una reserva si el socio, la pista y la franja cumplen todas las
     * condiciones.
     *
     * @param dni DNI del socio que quiere reservar.
     * @param codigo Codigo de la pista.
     * @param franja Franja horaria de 0 a 11.
     * @return La reserva creada.
     * @throws ReservaException Si no se puede realizar la reserva.
     */
    public Reserva crearReserva(String dni, String codigo, int franja)
            throws ReservaException {

        /* Se busca al socio por su DNI. */
        Socio socio = buscarSocioPorDni(dni);

        if (socio == null) {
            throw new ReservaException("Error: El socio no existe");
        }

        /* El socio debe estar activo y tener al menos 14 años. */
        if (!socio.isActivo() || socio.getEdad() < 14) {
            throw new ReservaException("Error: Socio no autorizado para reservar");
        }

        /* Se busca la pista por su codigo. */
        Pista pista = buscarPistaPorCodigo(codigo);

        if (pista == null) {
            throw new ReservaException("Error: La pista no existe");
        }

        /* No se puede reservar una pista no operativa. */
        if (!pista.isOperativa()) {
            throw new ReservaException("Error: La pista no esta operativa");
        }

        /* Se comprueba que la franja sea valida. */
        if (franja < 0 || franja >= NUM_FRANJAS) {
            throw new ReservaException("Error: Franja no valida");
        }

        /* Se obtiene la posicion de la pista en el array. */
        int posicionPista = buscarPosicionPista(codigo);

        /* Se comprueba que la pista este libre en esa franja. */
        if (cuadrante[posicionPista][franja] != null) {
            throw new ReservaException("Error: La pista ya esta reservada");
        }

        /* Se comprueba que el socio no tenga reservas
        a la misma hora ni haya llegado al limite diario. */
        comprobarReservasSocio(dni, franja);

        /* Si todas las comprobaciones son correctas,
        se crea la reserva y se guarda en la matriz. */
        Reserva nuevaReserva = new Reserva(socio, pista, franja);

        cuadrante[posicionPista][franja] = nuevaReserva;

        return nuevaReserva;
    }

    /**
     * Cancela una reserva utilizando el codigo de la pista y la franja horaria.
     *
     * @param codigo Codigo de la pista.
     * @param franja Franja horaria de 0 a 11.
     * @return true si se cancela o false si no habia reserva.
     * @throws ReservaException Si la pista o la franja no son validas.
     */
    public boolean cancelarReserva(String codigo, int franja)
            throws ReservaException {

        /* Se comprueba que la franja sea valida. */
        if (franja < 0 || franja >= NUM_FRANJAS) {
            throw new ReservaException("Error: Franja no valida");
        }

        /* Se busca la posicion de la pista en el array. */
        int posicionPista = buscarPosicionPista(codigo);

        /* Si devuelve -1, significa que la pista no existe. */
        if (posicionPista == -1) {
            throw new ReservaException("Error: La pista no existe");
        }

        /* Se comprueba si hay una reserva en esa casilla. */
        if (cuadrante[posicionPista][franja] == null) {
            return false;
        }

        /* Se elimina la reserva de la matriz
        dejando la casilla libre otra vez. */
        cuadrante[posicionPista][franja] = null;

        /* Devolvemos true porque la reserva se ha cancelado. */
        return true;
    }

    /**
     * Muestra el cuadrante diario de reservas. Cada fila representa una pista y
     * cada columna una hora.
     */
    public void mostrarCuadrante() {

        /* Se muestra el titulo de la tabla. */
        System.out.println("\nCUADRANTE DE RESERVAS");

        /* Se deja espacio para los codigos de las pistas. */
        System.out.printf("%-8s", "Pista");

        /* Se muestran las 12 horas en la cabecera. */
        for (int j = 0; j < NUM_FRANJAS; j++) {
            System.out.printf("%-6d", HORA_APERTURA + j);
        }

        System.out.println();

        /* Se recorren las cinco pistas (filas). */
        for (int i = 0; i < pistas.length; i++) {

            /* Se muestra el codigo de la pista. */
            System.out.printf("%-8s", pistas[i].getCodigo());

            /* Se recorren las 12 franjas (columnas). */
            for (int j = 0; j < NUM_FRANJAS; j++) {

                /* Se comprueba si la casilla esta libre u ocupada. */
                if (cuadrante[i][j] == null) {
                    System.out.printf("%-6s", "LIBRE");
                } else {
                    System.out.printf("%-6s", "OCUP");
                }
            }

            /* Al terminar una pista, pasamos a la siguiente linea. */
            System.out.println();
        }
    }

    /**
     * Muestra las reservas que tiene un socio.
     *
     * @param dni DNI del socio que queremos consultar.
     */
    public void mostrarReservasSocio(String dni) {

        /* Se busca al socio utilizando su DNI. */
        Socio socio = buscarSocioPorDni(dni);

        /* Si el socio no existe, mostramos un mensaje. */
        if (socio == null) {
            System.out.println("No se ha encontrado el socio");
            return;
        }

        /* Se muestra el nombre del socio. */
        System.out.println("\nRESERVAS DE " + socio.getNombre());

        /* Contador para saber cuantas reservas encontramos. */
        int contador = 0;

        /* Se recorren todas las pistas y franjas. */
        for (int i = 0; i < pistas.length; i++) {
            for (int j = 0; j < NUM_FRANJAS; j++) {

                /* Se consulta la reserva de la casilla actual. */
                Reserva reserva = cuadrante[i][j];

                /* Comprobamos que exista y pertenezca al socio. */
                if (reserva != null
                        && reserva.getSocio().getDni().equals(dni)) {

                    /* Se muestran los datos de la reserva. */
                    System.out.printf("ID: %d | Pista: %s | Hora: %s | Precio: %.2f euros%n",
                            reserva.getId(),
                            reserva.getPista().getCodigo(),
                            reserva.getHoraTexto(),
                            reserva.getPrecio());

                    contador++;
                }
            }
        }

        /* Si no encontramos ninguna reserva, lo indicamos. */
        if (contador == 0) {
            System.out.println("El socio no tiene reservas");
        }
    }

    /**
     * Calcula el porcentaje de ocupacion del polideportivo.
     *
     * @return Porcentaje de franjas que estan reservadas.
     */
    public double calcularOcupacion() {

        /* Contador de casillas ocupadas. */
        int ocupadas = 0;

        /* Se recorren todas las pistas y sus franjas. */
        for (int i = 0; i < pistas.length; i++) {
            for (int j = 0; j < NUM_FRANJAS; j++) {

                /* Si la casilla contiene una reserva,
                aumentamos el contador. */
                if (cuadrante[i][j] != null) {
                    ocupadas++;
                }
            }
        }

        /* Calculamos el numero total de franjas disponibles. */
        int totalFranjas = pistas.length * NUM_FRANJAS;

        /* Se calcula el porcentaje.
        Utilizamos 100.0 para obtener un resultado decimal. */
        double porcentaje = ocupadas * 100.0 / totalFranjas;

        return porcentaje;
    }

    /**
     * Calcula la recaudacion total de las reservas que estan guardadas en el
     * cuadrante.
     *
     * @return Importe total de las reservas.
     */
    public double calcularRecaudacion() {

        /* Variable donde iremos sumando los precios.
        Empezamos en 0 porque todavia no hemos sumado nada. */
        double total = 0;

        /* Se recorren todas las pistas. */
        for (int i = 0; i < pistas.length; i++) {

            /* Se recorren las 12 franjas de cada pista. */
            for (int j = 0; j < NUM_FRANJAS; j++) {

                /* Se comprueba si hay una reserva
                guardada en la casilla actual. */
                if (cuadrante[i][j] != null) {

                    /* Se suma el precio de esa reserva
                    al total que llevamos acumulado. */
                    total = total + cuadrante[i][j].getPrecio();
                }
            }
        }

        /* Se devuelve la suma de todos los precios. */
        return total;
    }

    /**
     * Busca la franja horaria que tiene mas reservas.
     *
     * @return La franja con mas reservas o -1 si no hay ninguna.
     */
    public int calcularFranjaMasOcupada() {

        /* Guardamos la franja con mas reservas.
        Empezamos en -1 porque todavia no hemos encontrado ninguna. */
        int franjaMasOcupada = -1;

        /* Guardamos el mayor numero de reservas encontrado. */
        int maxReservas = 0;

        /* Primero recorremos las 12 franjas horarias. */
        for (int j = 0; j < NUM_FRANJAS; j++) {

            /* Contador de reservas de la franja actual. */
            int contador = 0;

            /* Recorremos las cinco pistas en esa misma franja. */
            for (int i = 0; i < pistas.length; i++) {

                if (cuadrante[i][j] != null) {
                    contador++;
                }
            }

            /* Si esta franja tiene mas reservas que las anteriores,
            guardamos su posicion y su cantidad de reservas. */
            if (contador > maxReservas) {
                maxReservas = contador;
                franjaMasOcupada = j;
            }
        }

        /* Devolvemos la franja con mas reservas. */
        return franjaMasOcupada;
    }

    /**
     * Busca al socio que tiene mas reservas en el dia.
     *
     * @return El socio con mas reservas o null si no hay reservas.
     */
    public Socio buscarSocioConMasReservas() {

        /* Todavia no hemos encontrado ningun socio con reservas. */
        Socio socioConMasReservas = null;
        int maxReservas = 0;

        /* Recorremos los socios que tenemos guardados. */
        for (int s = 0; s < numSocios; s++) {

            /* Contador de reservas del socio actual. */
            int contador = 0;

            /* Recorremos todas las casillas del cuadrante. */
            for (int i = 0; i < pistas.length; i++) {
                for (int j = 0; j < NUM_FRANJAS; j++) {

                    Reserva reserva = cuadrante[i][j];

                    /* Comprobamos si la reserva pertenece
                    al socio que estamos mirando. */
                    if (reserva != null
                            && reserva.getSocio().getDni().equals(socios[s].getDni())) {
                        contador++;
                    }
                }
            }

            /* Si tiene mas reservas que los anteriores,
            guardamos ese socio y su numero de reservas. */
            if (contador > maxReservas) {
                maxReservas = contador;
                socioConMasReservas = socios[s];
            }
        }

        return socioConMasReservas;
    }

}
