# 27/11/2026 - 3 hrs

## Tarea realizada:
- He empezado a leer el enunciado de SportCenterManager para entender qué tenía que hacer.
- He repasado las partes que debía tener el programa, como los socios, las pistas y las reservas.
- He revisado mis apuntes de Java sobre clases, objetos, constructores y métodos.
- He pensado cómo podía dividir el trabajo para no intentar hacerlo todo a la vez.

## Dificultades:
- Al principio me pareció un proyecto bastante largo.
- No tenía muy claro cómo relacionar las diferentes clases.
- Tenía dudas sobre qué comprobaciones debía hacer cada clase.

## Solución:
- He dividido el proyecto en partes más pequeñas para poder avanzar poco a poco.
- He repasado algunos ejemplos de los apuntes antes de empezar a programar.

# 28/11/2026 - 5 hrs

## Tarea realizada:
- He empezado a preparar la estructura del proyecto.
- He trabajado en la clase Socio.java.
- He creado los atributos privados para guardar los datos de cada socio.
- He añadido el constructor y las primeras comprobaciones de los datos.
- He utilizado un contador static para asignar automáticamente un ID a cada socio.
- He trabajado en los getters y setters para consultar y modificar sus datos.
- He añadido comentarios para entender mejor lo que estaba haciendo.

## Dificultades:
- Me costó entender cuándo debía utilizar this.
- También tuve dudas sobre cómo funcionaba el contador static.
- No sabía muy bien dónde colocar las comprobaciones de los datos.

## Solución:
- He repasado el funcionamiento de los constructores y los atributos.
- He realizado pruebas sencillas para entender cómo se crean los objetos.
- He revisado los métodos poco a poco para comprobar que funcionaban.

# 29/11/2026 - 4 hrs

## Tarea realizada:
- He continuado con la clase Socio.java.
- He trabajado en el método validarDni() para comprobar los números y la letra del DNI.
- He añadido el método tieneDescuento() para comprobar si un socio tiene descuento por su edad.
- He creado el método toString() para mostrar los datos del socio.
- He revisado las comprobaciones del nombre, teléfono y edad.
- He hecho pruebas con datos correctos e incorrectos para comprobar que los métodos funcionaban.

## Dificultades:
- La parte que más me costó fue entender cómo se calcula la letra del DNI.
- También tuve que repasar cómo funcionan las excepciones.
- Al principio me confundía al comprobar varias condiciones dentro de un método.

## Solución:
- He revisado el cálculo del DNI paso a paso.
- He probado distintos números para comprobar el resultado.
- He utilizado IllegalArgumentException para controlar los datos incorrectos.
- He vuelto a ejecutar las pruebas después de hacer cambios.

# 30/11/2026 - 2 hrs

## Tarea realizada:
- He revisado algunos métodos de Socio.java.
- He añadido más comentarios para entender mejor el código.
- He empezado a trabajar en la clase Pista.java.
- He creado los atributos y el constructor de las pistas.
- He añadido los métodos para consultar sus datos y cambiar su estado operativo.
- He realizado una pequeña prueba para comprobar que se podía cambiar el estado de una pista.

## Dificultades:
- Tenía dudas sobre qué atributos debían poder modificarse después de crear una pista.
- También me costó un poco entender cómo utilizar los valores true y false para indicar si una pista estaba operativa.

## Solución:
- He repasado lo que pedía el enunciado.
- He dejado un método para modificar únicamente el estado operativo.
- He probado el cambio de estado y he comprobado el resultado en la consola.

# 01/12/2026 - 2 hrs 30 min

## Tarea realizada:
- He trabajado en la clase Reserva.java.
- He añadido los atributos necesarios para guardar los datos de cada reserva.
- He creado el constructor y los métodos para consultar la información.
- He trabajado en el cálculo del precio según la pista y la edad del socio.
- He añadido el suplemento de luz para las pistas descubiertas a partir de las 19:00.
- He creado ReservaException.java para controlar los errores relacionados con las reservas.
- He realizado pruebas con diferentes pistas, edades y horarios.

## Dificultades:
- Me costó entender en qué orden debía aplicar el descuento y el suplemento.
- También tuve dudas sobre cómo utilizar una excepción creada por mí.
- En una prueba apareció un precio con muchos decimales y no sabía por qué.

## Solución:
- He separado el cálculo del precio en pasos.
- He comprobado que primero se aplicara el descuento y después el suplemento.
- He entendido que algunos cálculos con double pueden mostrar muchos decimales y que después podía utilizar printf para mostrar el precio correctamente.

# 02/12/2026 - 2 hrs

## Tarea realizada:
- He empezado a trabajar en Polideportivo.java.
- He creado el array para guardar los socios y el array con las cinco pistas.
- He preparado la matriz que utilizaría para guardar las reservas.
- He añadido los métodos para dar de alta y buscar socios.
- He empezado a trabajar en la modificación del teléfono y la desactivación de socios.
- He repasado cómo recorrer un array para buscar un dato.

## Dificultades:
- Al principio me costó entender cómo guardar objetos dentro de un array.
- También tuve dudas sobre por qué necesitaba un contador de socios.
- Me confundía un poco al buscar un socio por su DNI.

## Solución:
- He repasado cómo funcionan las posiciones de los arrays.
- He utilizado el contador para saber cuántos socios estaban guardados realmente.
- He probado las búsquedas con socios que existían y otros que no.

# 03/12/2026 - 2 hrs 30 min

## Tarea realizada:
- He continuado con los métodos de Polideportivo.java.
- He trabajado en los listados de socios y pistas.
- He añadido la búsqueda de pistas por código.
- He empezado a utilizar la matriz para consultar las reservas.
- He trabajado en las primeras comprobaciones para evitar reservas incorrectas.
- He repasado cómo relacionar cada pista con una fila y cada hora con una columna.

## Dificultades:
- Me confundía al utilizar dos for para recorrer la matriz.
- No entendía muy bien por qué se utilizaba -1 cuando no se encontraba una posición.
- Me costaba visualizar cómo se guardaban las reservas dentro de la matriz.

## Solución:
- He repasado la diferencia entre las filas y las columnas.
- He comprendido que -1 sirve para indicar que no se ha encontrado ninguna posición válida.
- He utilizado ejemplos con las pistas y las horas para entender mejor la matriz.

# 04/12/2026 - 3 hrs

## Tarea realizada:
- He continuado con las operaciones de reservas de Polideportivo.java.
- He trabajado en la creación y cancelación de reservas.
- He comprobado que un socio no pueda tener dos reservas a la misma hora.
- He añadido el límite de dos reservas por socio.
- He avanzado con el cuadrante diario.
- He trabajado con Visual Studio Code y GitHub Desktop para organizar el proyecto y guardar los cambios.
- He revisado los comentarios del código.
- He realizado pruebas para comprobar que las operaciones funcionaban correctamente.

## Dificultades:
- Me costó entender cómo comprobar las reservas de un socio recorriendo toda la matriz.
- No conocía muy bien GitHub Desktop y tuve dudas al guardar los cambios.
- También tuve que repasar algunas condiciones para comprobar que las reservas fueran válidas.

## Solución:
- He probado las reservas por separado para comprobar las condiciones.
- He revisado cómo guardar los avances en el repositorio.
- He vuelto a ejecutar el programa después de corregir algunos detalles.

# 05/12/2026 - 6 hrs

## Tarea realizada:
- He revisado y corregido algunos detalles de Socio.java.
- He mejorado validarDni() utilizando un for para comprobar los ocho números.
- He simplificado tieneDescuento() después de entender por qué no necesitaba un if.
- He añadido Javadoc a las clases y métodos porque es un requisito de la rúbrica.
- He terminado los métodos de estadísticas de Polideportivo.java.
- He comprobado el porcentaje de ocupación, la recaudación, la franja con más reservas y el socio con más reservas.
- He empezado a desarrollar App.java.
- He creado el menú principal utilizando do-while y switch.
- He añadido el método leerEntero() con try-catch para evitar que el programa se cierre si se introducen letras.
- He conectado el menú de socios con los métodos de Polideportivo.java.
- He creado el menú de pistas y he probado el cambio de estado operativo.
- He comprobado qué ocurre cuando se introduce un código de pista que no existe.

## Dificultades:
- VS Code me mostraba algunos avisos que al principio confundía con errores.
- Tuve un error porque estaba llamando a modificarTelefono(), pero el método se llamaba modificarTelefonoSocio().
- Me costó entender cómo pasar Scanner y Polideportivo como parámetros a otros métodos.
- También tuve dudas sobre cómo organizar los distintos menús sin repetir demasiado código.

## Solución:
- He revisado los avisos y he comprobado cuáles eran sugerencias.
- He corregido el nombre del método.
- He utilizado el mismo Scanner y el mismo objeto Polideportivo desde los diferentes menús.
- He probado las opciones desde la consola para comprobar que funcionaban.

## Pendiente:
- Terminar el menú de reservas.
- Conectar las estadísticas.
- Añadir los socios y las reservas iniciales.
- Realizar las pruebas finales y preparar la documentación.

# 06/12/2026 - 5 hrs

## Tarea realizada:
- He terminado el menú de reservas de App.java.
- He conectado las opciones para consultar disponibilidad, crear y cancelar reservas.
- He añadido la opción para consultar las reservas de un socio.
- He terminado el menú de estadísticas.
- He añadido seis socios y cuatro reservas que se cargan al iniciar el programa.
- He comprobado los descuentos por edad y el suplemento de luz.
- He probado qué ocurre cuando se intenta reservar una pista ocupada o fuera de servicio.
- He comprobado que los socios inactivos y los menores de 14 años no puedan reservar.
- He probado el límite de dos reservas por socio y que no se puedan reservar dos pistas a la misma hora.
- He comprobado las horas incorrectas y la cancelación de reservas que no existen.
- He añadido un aviso cuando una pista tiene reservas y se cambia a no operativa.
- He corregido algunos mensajes de error que aparecían repetidos.
- He revisado los métodos de App.java y Polideportivo.java, junto con sus comentarios y Javadoc.
- He comprobado los resultados de las estadísticas con las reservas iniciales.
- He creado el archivo README.md para explicar brevemente el proyecto y cómo ejecutarlo.
- He actualizado la bitácora para dejar anotadas las tareas, dificultades y soluciones.
- He creado el archivo .gitignore para evitar que se suban los archivos .class a GitHub.
- He guardado y subido los últimos cambios del proyecto utilizando GitHub Desktop.
- He realizado una última prueba del programa y he comprobado que aparecen correctamente los seis socios, las cinco pistas y las cuatro reservas iniciales.
- He comprobado que las estadísticas muestran los resultados esperados.
- He comprobado que el programa se cierra correctamente al seleccionar la opción 0.

## Dificultades:
- En una parte del código utilicé un nombre incorrecto para la matriz de reservas.
- Algunos mensajes de error aparecían duplicados.
- Tenía dudas sobre los avisos amarillos de VS Code.
- No sabía cómo organizar el README sin hacerlo demasiado largo.
- También tuve que comprobar varias situaciones diferentes para asegurarme de que las reservas funcionaban.

## Solución:
- He corregido el nombre de la matriz utilizando cuadrante.
- He cambiado los mensajes para que los errores aparezcan una sola vez.
- He comprobado que algunos avisos de VS Code eran sugerencias y no errores.
- He vuelto a ejecutar el programa después de las correcciones.
- He probado las opciones de los menús con diferentes datos.
- He preparado un README breve y con mis propias palabras.