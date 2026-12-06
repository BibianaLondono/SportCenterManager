# SportCenterManager

## ¿De qué va el proyecto?

SportCenterManager es un programa que he hecho en Java para llevar el control de un polideportivo.

Desde un menú en la consola se pueden registrar socios, consultar las pistas, hacer o cancelar reservas y ver algunas estadísticas.

Es una práctica de primero de DAW en la que he trabajado principalmente con clases, métodos, arrays, condiciones y bucles.

## ¿Cómo lo he organizado?

He separado el programa en seis clases:

Socio: guarda los datos de cada socio.
Pista: contiene la información de las pistas.
Reserva: guarda las reservas y calcula su precio.
ReservaException: controla los errores al reservar.
Polideportivo: se encarga de gestionar los datos.
App: muestra los menús y recoge lo que escribe el usuario.

Para guardar las reservas he utilizado una matriz de 5 filas y 12 columnas. Cada fila es una pista y cada columna representa una hora, desde las 9:00 hasta las 20:00.

Al iniciar el programa aparecen seis socios y cuatro reservas de prueba para poder comprobar las opciones sin introducir todos los datos cada vez.

## Cómo ejecutarlo

Hay que tener Java instalado y abrir una terminal en la carpeta del proyecto.

Primero se compila con: javac *.java

Después se ejecuta con: java App

También se puede ejecutar desde Visual Studio Code.

## Lo que he aprendido

Una de las partes que más me ha servido para practicar ha sido trabajar con la matriz de reservas, porque al principio me costaba entender cómo relacionar cada pista con una hora.

También he practicado cómo controlar los datos incorrectos para que el programa no se cierre cuando el usuario se equivoca.