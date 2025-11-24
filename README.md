Descripción del Proyecto
 Sistema desarrollado en Java para la gestión de préstamos de libros en una biblioteca universitaria. Implementa un manejo robusto de excepciones tanto predefinidas por Java como personalizadas, siguiendo las mejores prácticas de programación orientada a objetos.

Características Principales
 Gestión completa de libros (registro, búsqueda, control de inventario)
 Administración de usuarios universitarios
 Sistema de préstamos con control de copias disponibles
 Reportes detallados de libros disponibles y prestados
 Manejo robusto de excepciones con mensajes descriptivos
 Validaciones de datos integrales
 Documentación Javadoc completa

biblioteca-LibrosApp/
│
├── src/
│   ├── LibroNotFoundException.java
│   ├── Libro.java
│   ├── Usuario.java
│   ├── Prestamo.java
│   ├── Sistema.java
│   └── LibrosApp.java
│
├── bin/
└── README.md


Clases del Sistema
1.LibroNotFoundException
 Excepción personalizada para manejar libros no encontrados o sin copias disponibles.

2.Libro
 Representa un libro con ISBN, título, autor y control de copias disponibles.

3.Usuario
 Gestiona información de usuarios universitarios (clave, nombre, licenciatura, semestre).

4.Prestamo
 Controla los préstamos de libros con fechas de préstamo y devolución.

5.Sistema
 Clase principal que orchesta todas las operaciones del sistema.

6.LibrosApp
 Clase de entrada con ejemplos de uso y pruebas de excepciones.


Instrucciones de Compilación y Ejecución
Prerrequisitos
Java JDK 8 o superior

Terminal o línea de comandos

Compilación Manual
Clonar o descargar los archivos fuente (.java)

Compilar todas las clases:
javac -d bin src/*.java

Ejecutar la aplicación:
java -cp bin LibrosApp



Pruebas de Excepciones
El sistema incluye ejemplos que demuestran el manejo de:
 Libros no encontrados
 Usuarios inexistentes
 Copias no disponibles
 Datos inválidos
 Formatos numéricos incorrectos

Funcionalidades Disponibles
 Gestión de Libros
 Registrar nuevos libros
 Validar datos de entrada
 Controlar inventario
 Búsqueda por ISBN

Gestión de Usuarios
 Registrar usuarios universitarios
 Validar información académica
 Búsqueda por clave

Sistema de Préstamos
 Realizar préstamos con validaciones
 Control de copias disponibles
 Registro de fechas
 Prevención de préstamos inválidos

Reportes
 Lista de libros disponibles
 Lista de libros prestados
 Estadísticas del sistema



Notas de Desarrollo
 Desarrollado con Java Standard Edition
 Compatible con JDK 8+
 No requiere dependencias externas
 Código documentado completamente en español
 Implementa patrones de manejo de errores robustos