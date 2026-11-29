**Ruta Austral Excursiones:**

*Descripción del proyecto:*

Ruta Austral Excursiones es una aplicación de escritorio orientada a la gestión de excursiones turísticas de Trekking y Kayak en la Patagonia.

El proyecto corresponde a la Experiencia de Aprendizaje 3 (EA3) de la asignatura Programación Orientada a Objetos (DSY1102) de Duoc UC.

Su objetivo es incorporar persistencia de datos mediante una base de datos relacional, manteniendo la separación de responsabilidades mediante los patrones de diseño MVC y DAO.

**Integrantes:**

Jonathan Perera

Jenniffer Alayo

Joaquin Orellana

**Tecnologías utilizadas:**

IntelliJ IDEA Entorno de desarrollo

Java 21 Lenguaje de programación

JavaFX Interfaz gráfica

FXML Diseño de la interfaz

Oracle Database Persistencia de datos

JDBC Conectividad con la base de datos

Maven Gestión de dependencias y compilación

Git Control de versiones

GitHub Desarrollo colaborativo

SQL Developer Administración y validación de la base de datos

**Funcionalidades:**

Registro de excursiones de Trekking y Kayak.

Consulta de excursiones almacenadas.

Actualización de registros existentes.

Eliminación de excursiones mediante su identificador.

Cálculo del valor por persona y valor total.

Validación de datos ingresados.

Manejo de errores de persistencia.

Almacenamiento de información en Oracle.

**Arquitectura:**

La aplicación utiliza el patrón Modelo-Vista-Controlador (MVC), complementado con el patrón Data Access Object (DAO).

*Modelo:*

Contiene las entidades y reglas de negocio de la aplicación:

Excursion

Trekking

Kayak

Asegurable


*Vista:*

Interfaz gráfica desarrollada mediante JavaFX y FXML.

*Controlador:*

Gestiona la interacción entre el usuario, el modelo y la capa de persistencia.

*Capa DAO:*

Implementa las operaciones de acceso a datos mediante JDBC, utilizando PreparedStatement, sentencias parametrizadas y manejo de excepciones.

**Requisitos previos:**

JDK 21.

Apache Maven o Maven integrado en IntelliJ IDEA.

Oracle Database 19c o superior.

Oracle SQL Developer.

Git.

**Acceso autorizado al repositorio:**

Instalación y configuración

1. Clonar el repositorio

2. Preparar la base de datos

El motor seleccionado para este proyecto es Oracle Database. Las pruebas locales se realizan utilizando Oracle Database 21c XE.

Verificar que Oracle Database y su listener estén activos.

Conectarse mediante SQL Developer con un usuario autorizado.

Abrir el archivo scripts/excursiones_oracle.sql.

Ejecutar el script completo mediante F5.

Verificar la creación de las tablas y los datos iniciales.

SELECT * FROM tipo_excursion;

SELECT * FROM excursion;

3. Configurar la conexión JDBC:

Abrir el archivo:

src/main/java/cl/duoc/excursiones/conexion/ConexionBD.java

Configurar los parámetros correspondientes al entorno Oracle utilizado.

Ejemplo de URL para una instalación local de Oracle XE:

jdbc:oracle:thin:@localhost:1521/XEPDB1

El usuario y la contraseña deben corresponder al entorno autorizado.

No se deben publicar credenciales personales en el repositorio.

4. Compilar el proyecto:

Abrir el proyecto en IntelliJ IDEA y cargar las dependencias de Maven.

Desde la terminal, si Maven está disponible:

mvn clean compile

Alternativamente, utilizar la opción Lifecycle → compile desde el panel Maven de IntelliJ IDEA.

5. Ejecutar la aplicación:

Localizar la clase Launcher.java y ejecutar su método main() desde IntelliJ IDEA.

**Base de datos:**

El esquema relacional está compuesto por dos tablas principales:

Tabla
tipo_excursion
excursion

Cada excursión posee un identificador único generado por la base de datos y una clave foránea asociada a su tipo.

**Desarrollo colaborativo**

El equipo utiliza ramas independientes y Pull Requests para integrar los cambios en la rama principal.

Integración general

La validación completa de las operaciones CRUD desde la interfaz gráfica se encuentra pendiente de finalizar la integración de las ramas.

Buenas prácticas aplicadas

Separación de responsabilidades mediante MVC y DAO.

Sentencias SQL parametrizadas con PreparedStatement.

Cierre automático de recursos JDBC mediante try-with-resources.

Manejo de excepciones mediante PersistenciaException.

Control de versiones con ramas independientes.

Integración mediante Pull Requests y revisión de código.

Exclusión de archivos generados mediante .gitignore.

**Versionamiento:**

La versión final del proyecto será identificada mediante la etiqueta v1.0, una vez completadas las pruebas de integración y fusionadas las ramas correspondientes.

**Contexto académico:**

Duoc UC

Asignatura: Programación Orientada a Objetos.

Seccion: 008D

Experiencia de Aprendizaje 3 — Integración de Aplicaciones de Escritorio con Base de Datos.
