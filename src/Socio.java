
/**
 * Clase Socio.
 * Guarda los datos de un socio del polideportivo.
 */
public class Socio {

    // Atributos
    private int id;
    private String dni;
    private String nombre;
    private String apellidos;
    private String telefono;
    private int edad;
    private boolean activo;

    /* Un contador static que asigna el id automáticamente (1, 2, 3...). */
    private static int contador = 1;

    /**
     * Constructor que crea un socio y comprueba que los datos sean válidos.
     *
     * @param dni DNI del socio.
     * @param nombre Nombre del socio.
     * @param apellidos Apellidos del socio.
     * @param telefono Teléfono del socio.
     * @param edad Edad del socio.
     * @param activo Indica si el socio está activo o no.
     * @throws IllegalArgumentException Si alguno de los datos no es válido.
     */
    public Socio(String dni, String nombre, String apellidos, String telefono, int edad, boolean activo) {

        /* Se llama al método static boolean validarDni(String dni)
        guardo el resultado en una variable boolean.*/
        boolean dniCorrecto = validarDni(dni);

        /* Si el DNI no es correcto, lanzamos una excepción.
        esto hace que constructor se detenga y no crea el socio. */
        if (dniCorrecto == false) {
            throw new IllegalArgumentException("Error: DNI incorrecto");
        }

        /* Se Comprueba que el nombre no sea null ni esté vacío.*/
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Nombre incorrecto");
        }

        /* Se Comprueba que apellidos no sea null ni esté vacío.*/
        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Apellidos incorrectos");
        }

        /* Se Comprueba que el teléfono tenga 9 caracteres.*/
        if (telefono == null || telefono.length() != 9) {
            throw new IllegalArgumentException("Error: Telefono incorrecto");
        }

        /* Se recorre el teléfono carácter por carácter.*/
        for (int i = 0; i < telefono.length(); i++) {

            /* Se Comprueba que cada carácter sea un número entre 0 y 9.*/
            if (telefono.charAt(i) < '0' || telefono.charAt(i) > '9') {
                throw new IllegalArgumentException("Error: El telefono debe contener solo numeros");
            }
        }

        /* Se Comprueba que la edad sea válida entre 0 y 120.*/
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Error: Edad incorrecta");
        }

        /* Fin de las comprobaciones */

        /* Se asigna el número actual del contador al id del socio.*/
        this.id = contador;

        /* Se incrementa el contador para el próximo socio.*/
        contador++;

        /* Se guardan los datos recibidos en los atributos. */
        this.dni = dni.toUpperCase(); // DNI siempre en mayúscula
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.edad = edad;
        this.activo = activo;
    }


    /**
     * Comprueba si el DNI tiene 8 números y la letra correcta.
     *
     * @param dni DNI que se quiere comprobar.
     * @return true si el DNI es válido y false si es incorrecto.
     */
    public static boolean validarDni(String dni) {

        /* Se comprueba que no sea null y que tenga exactamente 9 caracteres.*/
        if (dni == null || dni.length() != 9) {
            return false;
        }

        /* Letras utilizadas para calcular la letra del DNI,
        su orden es importante y no se puede cambiar.*/
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";

        /* Variable para guardar los 8 números del DNI.*/
        int numero;

        /* Se recorren los 8 primeros caracteres del DNI,
        para comprobar que sean números.*/
        for (int i = 0; i < 8; i++) {

            /* Si se encuentra un carácter que no es un número,
            sería inválido y devuelve false.*/
            if (dni.charAt(i) < '0' || dni.charAt(i) > '9') {
                return false;
            }
        }

        try {
            numero = Integer.parseInt(dni.substring(0, 8));

        } catch (NumberFormatException e) {
            return false;
        }

        /* Se calcula el resto de dividir el número entre 23,
        el símbolo % devuelve el resto de la división.*/
        int posicion = numero % 23;

        /* Se busca la letra que se encuentre en esa posición.*/
        char letraDni = letras.charAt(posicion);

        /* Se obtiene la letra introducida en el DNI,
        charAt(8) obtiene el último carácter.*/
        char letraIntroducida = dni.charAt(8);
        letraIntroducida = Character.toUpperCase(letraIntroducida);

        /* Se compara la letra del DNI correcta con la letra introducida,
        si son iguales, el DNI es válido y devuelve true,
        sino devuelve false.*/
        return letraDni == letraIntroducida;
    }


    // Getters

    /**
     * Devuelve el identificador del socio.
     *
     * @return ID del socio.
     */
    public int getId() {
        return id;
    }

    /**
     * Devuelve el DNI del socio.
     *
     * @return DNI del socio.
     */
    public String getDni() {
        return dni;
    }

    /**
     * Devuelve el nombre del socio.
     *
     * @return Nombre del socio.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve los apellidos del socio.
     *
     * @return Apellidos del socio.
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Devuelve el teléfono del socio.
     *
     * @return Teléfono del socio.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Devuelve la edad del socio.
     *
     * @return Edad del socio.
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Comprueba si el socio está activo.
     *
     * @return true si está activo y false si está inactivo.
     */
    public boolean isActivo() {
        return activo;
    }


    // Setters

    /**
     * Modifica el nombre del socio.
     *
     * @param nombre Nuevo nombre del socio.
     * @throws IllegalArgumentException Si el nombre está vacío o es null.
     */
    public void setNombre(String nombre) {

        /* Se comprueba el nombre antes de guardarlo.*/
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Nombre incorrecto");
        }

        this.nombre = nombre;
    }

    /**
     * Modifica los apellidos del socio.
     *
     * @param apellidos Nuevos apellidos del socio.
     * @throws IllegalArgumentException Si los apellidos están vacíos o son null.
     */
    public void setApellidos(String apellidos) {

        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new IllegalArgumentException("Apellidos incorrectos");
        }

        this.apellidos = apellidos;
    }

    /**
     * Modifica el teléfono del socio.
     *
     * @param telefono Nuevo teléfono del socio.
     * @throws IllegalArgumentException Si el teléfono no tiene 9 números.
     */
    public void setTelefono(String telefono) {

        /* Se comprueba que tenga 9 caracteres.*/
        if (telefono == null || telefono.length() != 9) {
            throw new IllegalArgumentException("Error: Telefono incorrecto");
        }

        /* Se recorre el string del teléfono para comprobar que todos los
        caracteres sean números.*/
        for (int i = 0; i < telefono.length(); i++) {

            if (telefono.charAt(i) < '0'
                    || telefono.charAt(i) > '9') {

                throw new IllegalArgumentException("Error: El telefono debe contener solo numeros");
            }
        }

        this.telefono = telefono;
    }

    /**
     * Modifica la edad del socio.
     *
     * @param edad Nueva edad del socio.
     * @throws IllegalArgumentException Si la edad es menor de 0 o mayor de 120.
     */
    public void setEdad(int edad) {

        /* Se Comprueba que la edad sea válida entre 0 y 120,
        antes de hacer un cambio.*/
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Error: Edad incorrecta");
        }

        this.edad = edad;
    }

    /**
     * Modifica el estado del socio.
     *
     * @param activo true para activar al socio y false para darlo de baja.
     */
    public void setActivo(boolean activo) {

        this.activo = activo;
    }


    /**
     * Comprueba si el socio tiene derecho a descuento.
     *
     * @return true si es menor de 18 años o tiene 65 años o más,
     * false si no cumple esas condiciones.
     */
    public boolean tieneDescuento() {

        /* Se comprueba si el socio es menor de 18 años o tiene 65 años o más,
        para determinar si tiene descuento.*/
        return edad < 18 || edad >= 65;
    }


    /**
     * Devuelve todos los datos del socio en una sola línea.
     *
     * @return String con los datos del socio.
     */
    @Override
    public String toString() {

        return "ID: " + id
                + " | DNI: " + dni
                + " | Nombre: " + nombre
                + " | Apellidos: " + apellidos
                + " | Telefono: " + telefono
                + " | Edad: " + edad
                + " | Activo: " + activo;
    }
}
