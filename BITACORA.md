
>4/12/2026 - 3 hrs
    · Tarea realizada: 
He creado el proyecto, y he conectado con GitHub para configurar el repositorio y actualizarlo        constantemente.
Creación de la clase Socio.java dentro de la carpeta src.
Declaración de los atributos privados: id, dni, nombre, apellidos, telefono, edad y activo.
Creación de un contador static para asignar automáticamente un ID a cada socio.
Creación del constructor con las comprobaciones de los datos y las excepciones IllegalArgumentException.
Creación del método validarDni() para comprobar los números y la letra del DNI.
Añadí los getters y setters para consultar y modificar los datos del socio.
Creación del método tieneDescuento() y del método toString() para devolver los datos del socio.
Añadí comentarios para entender mejor el funcionamiento de cada parte.
    · Dificultades: 
No conozco muy bien GitHub, no lo había usado antes.
Tuve algunas dudas para comprender cómo funcionaba el método validarDni(), especialmente el cálculo de la letra mediante el resto de dividir entre 23. También repasé el funcionamiento de static, this y las excepciones.
    · Solución: 
Investigué sobre el tema para poder ejecutarlo.
Guardé los cambios en el repositorio utilizando GitHub Desktop.
    

>05/12/2026 - 3 hrs
    · Tarea realizada: 
He revisado la clase Socio y he corregido algunos detalles de los métodos.
En validarDni() añadí un for para comprobar que los ocho primeros caracteres fueran números.            
También simplifiqué la comparación de las letras utilizando directamente return.
En tieneDescuento() cambié el if/else por un return con las dos condiciones, porque VS Code me indicaba que el if era redundante.
He revisado los comentarios del código y he empezado a añadir Javadoc porque es un requisito de la rúbrica.
    · Dificultades: 
Al principio no entendía por qué VS Code indicaba que algunos if eran redundantes. Después comprendí que una comparación ya devuelve true o false.


