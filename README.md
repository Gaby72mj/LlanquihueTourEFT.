LlanquihueTourEFT

Sistema modular desarrollado en Java para la agencia de turismo Llanquihue Tour.

Funcionalidades

- Gestion de clientes, guias turisticos y proveedores.
- Validacion de RUT y manejo de excepciones.
- Gestion de tours, paquetes turisticos y reservas.
- Prevencion de registros duplicados y sobreventas.
- Busqueda y filtrado de personas.
- Lectura de archivos TXT.
- Interfaz grafica mediante Swing.

Programacion Orientada a Objetos

El proyecto aplica encapsulamiento, composicion, herencia, polimorfismo, interfaces, sobrecarga de constructores y colecciones ArrayList.

Estructura del proyecto

- app: ejecucion del programa y pruebas.
- model: clases principales del sistema.
- data: lectura de archivos TXT.
- service: gestion de personas y reservas.
- interfaces: interfaz Registrable.
- exceptions: excepciones personalizadas.
- utils: validacion de RUT.
- ui: interfaz grafica.
- resources: archivos de datos.

Instrucciones de ejecucion

1. Clonar el repositorio desde GitHub.
2. Abrir el proyecto en IntelliJ IDEA.
3. Configurar Java JDK 21.
4. Ejecutar Aplicacion.java desde el paquete app.

Pruebas

- Main.java: pruebas de POO y gestion turistica.
- PruebaGestores.java: duplicados y control de reservas.
- PruebaDatos.java: lectura de archivos TXT.

Limitaciones

Las reservas se almacenan en memoria durante la ejecucion del programa.