
/* SOCIO - Datos de un socio */

public class Socio {
    // Atributos
    private int id;
    private String dni;
    private String nombre;
    private String apellidos;
    private String telefono;
    private int edad;
    private boolean activo;

    /* Un contador static queasigna el id automáticamente (1, 2,3…). */
    private static int contador = 1;

    /* Constructor que valida los datosy lanza 
    IllegalArgumentException si alguno no es válido*/ 
    public Socio(String dni, String nombre, String apellidos, String telefono, int edad, boolean activo) {

        /* Se llama al método static booleanvalidarDni(String dni) 
        guardo el resultado en una variable boolean.*/ 
        boolean dniCorrecto = validarDni(dni);

        /* Si el DNI no es correcto, lanzamos una excepción.
        esto hace que constructor se detenga y no crea el socio. */ 
        if (dniCorrecto == false) {
            throw new IllegalArgumentException("Error: DNI inválido");
        }

        /* Se Comprueba que el nombre no sea null ni esté vacío.*/ 
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Nombre inválido");
        }

        /* Se Comprueba que apellidos no sea null ni esté vacío.*/ 
        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Apellidos inválidos");
        }

        /* Se Comprueba que el teléfono tenga 9 caracteres.*/ 
        if (telefono == null || telefono.length() != 9) {
            throw new IllegalArgumentException("Error: Telefono inválido");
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
            throw new IllegalArgumentException("Error: Edad inválida");
        }

        /* Fin de las comprobaciones */

        /* Se asigna el número actual del contador al id del socio.*/
        this.id = contador;

        /* Se incrementa el contador para el próximo socio.*/
        contador++;

        /* Se guardan los datos recibidos en los atributos. */ 
        this.dni = dni.toUpperCase(); //DNI siempre en mayúscula
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.edad = edad;
        this.activo = activo;
    }


    /* Método static booleanvalidarDni(String dni) */ 
    public static boolean validarDni(String dni) {
        /* Se comprueba que no sea null y que tenga exactamente 9 caracteres.*/
        if (dni == null || dni.length() != 9) {
            return false;
        }
        
        /* Letras utilizadas para calcular la letra del DNI, 
        su orden es importante y no se puede cambiar.*/
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";

        /*Variable para guardar los 8 números del DNI.*/
        int numero;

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

        /*Se obtiene la letra introducida en el DNI, charAt(8) obtiene el último carácter.*/
        char letraIntroducida = dni.charAt(8);
        letraIntroducida = Character.toUpperCase(letraIntroducida);

        /*Se compara la letra del DNI correcta con la letra introducida.*/
        if (letraDni == letraIntroducida) {
            return true;
        } else {
            return false;
        }
    }

    //Getters
    public int getId() {
        return id;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public int getEdad() {
        return edad;
    }

    public boolean isActivo() {
        return activo;
    }


    // Setters
    
    public void setNombre(String nombre) {

        /*Se comprueba el nombre antes de guardarlo.*/
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Nombre incorrecto");
        }
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {

        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new IllegalArgumentException("Apellidos incorrectos");
        }
 
        this.apellidos = apellidos;
    }

    public void setTelefono(String telefono) {

        /* Se comprueba que tenga 9 caracteres.*/
        if (telefono == null || telefono.length() != 9) {
            throw new IllegalArgumentException("Error: Telefono inválido");
        }

        /* Se Comprueba que la edad sea válida entre 0 y 120.*/
        for (int i = 0; i < telefono.length(); i++) {

            if (telefono.charAt(i) < '0' ||
                telefono.charAt(i) > '9') {

                throw new IllegalArgumentException("Error: El telefono debe contener solo numeros");
            }
        }

        this.telefono = telefono;
    }

    public void setEdad(int edad) {

        /* Se Comprueba que la edad sea válida entre 0 y 120, antes de hacer un cambio*/
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Error: Edad incorrecta");
        }

        this.edad = edad;
    }

    public void setActivo(boolean activo) {

        this.activo = activo;
    }


    /*Método tieneDescuento()*/

    public boolean tieneDescuento() {

        /* Los menores de 18 años y los socios de 65 años o más, tienen descuento.*/
        if (edad < 18 || edad >= 65) {
            return true;
        } else {
            return false;
        }
    }


    /* Método que de‐ vuelva un String con los datos delsocio en una línea.*/
    @Override
    public String toString() {

        return "ID: " + id +
               " | DNI: " + dni +
               " | Nombre: " + nombre +
               " | Apellidos: " + apellidos +
               " | Telefono: " + telefono +
               " | Edad: " + edad +
               " | Activo: " + activo;
    }
}
