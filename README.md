# Tasca S4.01 Spring Boot - Nivel 2: Gestión de Usuarios en Memoria

## Descripción - Enunciado del ejercicio
Este proyecto amplía el Nivel 1 introduciendo la gestión de datos en memoria mediante una API REST más completa.  
El objetivo principal es **gestionar una lista de usuarios sin usar base de datos**, simulando un repositorio en memoria con una lista estática dentro del controlador, que posteriormente podrá ser refactorizada a capas de servicio y persistencia.

El sistema permite:

- **Gestión de usuarios en memoria** mediante una lista estática.
- **Endpoints REST CRUD básicos (parciales)**.
- **Recepción y envío de datos en formato JSON**.
- **Generación de identificadores únicos con UUID**.
- **Búsqueda de usuarios por ID y filtrado por nombre**.
- **Manejo de errores con códigos HTTP adecuados (404)**.
- **Pruebas automatizadas de la capa web** usando MockMvc.

El ejercicio demuestra:

- Uso de `@RequestBody`, `@PathVariable` y `@RequestParam`.
- Manejo de colecciones en memoria como simulación de base de datos.
- Uso de UUID como identificador único.
- Creación de excepciones personalizadas con `@ResponseStatus`.
- Pruebas automatizadas con JUnit 5, MockMvc y ObjectMapper.
- Buenas prácticas de control de estado en tests (`@BeforeEach`).

---

## Tecnologías Utilizadas

- Java 17+
- Spring Boot 3.x
- Maven
- Lombok
- JUnit 5
- MockMvc
- Jackson (ObjectMapper)

---

## Requisitos

- **Java JDK 17 o superior**
- Maven o Maven Wrapper
- IDE o terminal para ejecutar proyectos Java

---

## Estructura del Proyecto

sprint4Tasca_S401Nivel2/
├── controller/
│ └── UserController.java → Controlador REST de usuarios
├── entities/
│ └── User.java → Modelo User con UUID, name y email
├── exception/
│ └── UserNotFoundException.java → Excepción personalizada (404)
├── JavaSprint41IntroduccioSpringApplication.java → Clase principal
└── src/test/
└── UserControllerTest.java → Tests de la capa Web

yaml
Copiar código

---

## Instalación

Clona o descarga el proyecto:

```
git clone https://github.com/tu-usuario/JavaSprint4_1IntroduccioSpring.git
cd JavaSprint4_1IntroduccioSpring

```
Abre el proyecto en tu IDE o utiliza la terminal.

## Ejecución
Opción 1: Desde terminal (Maven)

```
Copiar código
mvn spring-boot:run

```

Opción 2: Desde el IDE
Ejecuta la clase

```
JavaSprint41IntroduccioSpringApplication.

```
La aplicación se iniciará en el puerto 9000.

Endpoints Disponibles
GET /users
Devuelve la lista completa de usuarios (JSON).

json
Copiar código
[]
POST /users
Crea un nuevo usuario.

Request Body:

json
Copiar código
{
  "name": "Ada Lovelace",
  "email": "ada@example.com"
}
Response:

json
Copiar código
{
  "id": "UUID-generado",
  "name": "Ada Lovelace",
  "email": "ada@example.com"
}
GET /users/{id}
Obtiene un usuario por su UUID.

200 OK si existe

404 Not Found si no existe

GET /users?name=...
Filtra usuarios cuyo nombre contenga el texto indicado (no sensible a mayúsculas).

Ejemplo:


```
Copiar código
GET /users?name=ada

```

Las pruebas cubren:

Lista vacía inicial

Creación de usuarios con UUID

Búsqueda por ID

Error 404 cuando no existe el usuario

Filtrado por nombre

Despliegue
Para generar el .jar ejecutable:

bash
Copiar código
mvn clean package
java -jar target/userapi-0.0.1-SNAPSHOT.jar
Contribuciones
¡Contribuciones bienvenidas!

Haz un fork

Crea una rama:


```
Copiar código
git checkout -b feature/nueva-funcionalidad

```
Realiza el commit usando Conventional Commits:


```
Copiar código
git commit -m "feat: add in-memory user management"

```
Push y Pull Request 🚀