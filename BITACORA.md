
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
    

>05/12/2026 - 5 hrs
    · Tarea realizada: 
He revisado la clase Socio y he corregido algunos detalles de los métodos.

En validarDni() añadí un for para comprobar que los ocho primeros caracteres fueran números. También simplifiqué la comparación de las letras utilizando directamente return.

En tieneDescuento() cambié el if/else por un return con las dos condiciones, porque VS Code me indicaba que el if era redundante.

He revisado los comentarios del código y he empezado a añadir Javadoc porque es un requisito de la rúbrica.

También he avanzado con las clases Pista, Reserva, ReservaException y Polideportivo. He realizado pruebas para comprobar que funcionan las operaciones de socios, pistas y reservas.

En las reservas he comprobado que no se pueda reservar una pista ocupada, que el socio esté activo y tenga la edad permitida, que la pista esté operativa y que un socio no pueda tener más de dos reservas ni dos pistas reservadas a la misma hora.

He probado también la cancelación de reservas y he creado el cuadrante diario utilizando una matriz de cinco filas, una por cada pista, y doce columnas, una por cada franja horaria.

Después he terminado los métodos de estadísticas para calcular el porcentaje de ocupación, la recaudación total, la franja con más reservas y el socio con más reservas. He comprobado que los resultados de las pruebas eran correctos.

He empezado a desarrollar App.java, creando el menú principal con do-while y switch. He utilizado Scanner sc para leer los datos y he creado el método leerEntero() con try-catch para evitar que el programa se cierre si el usuario introduce letras en lugar de números.

También he creado el submenú de socios y he conectado las opciones para dar de alta, listar, buscar por DNI, modificar el teléfono y desactivar un socio. He probado estas operaciones y he comprobado que los cambios se muestran correctamente en el listado.

Por último, he creado el submenú de pistas, donde se pueden listar las cinco pistas y cambiar su estado operativo. También he probado qué ocurre cuando se introduce un código de pista que no existe.
    · Dificultades: 
Al principio no entendía por qué VS Code indicaba que algunos if eran redundantes. Después comprendí que una comparación ya devuelve true o false.

También me costó entender cómo funciona la matriz de reservas y por qué utilizamos -1 cuando buscamos una posición que todavía no hemos encontrado. Ahora entiendo que -1 es un valor que elegimos para indicar que no se ha encontrado ninguna posición válida.

Otra dificultad fue comprender cómo recorrer la matriz con dos for, especialmente cuando necesitábamos contar las reservas de cada franja horaria.

Al trabajar con App.java apareció un error porque estaba llamando al método modificarTelefono(), pero en Polideportivo.java se llamaba modificarTelefonoSocio(). Lo solucioné utilizando el nombre correcto.

También he aprendido a pasar Scanner sc y el objeto Polideportivo como parámetros a otros métodos, para poder utilizar el mismo objeto desde los distintos menús.

    · Pendiente:

Me falta crear el submenú de reservas, conectar las estadísticas al menú, añadir los socios y las reservas iniciales que pide el enunciado y realizar las pruebas finales.

También tengo pendiente revisar los avisos de VS Code, comprobar que se cumplen todos los requisitos de la rúbrica y actualizar la documentación antes de entregar la práctica.


