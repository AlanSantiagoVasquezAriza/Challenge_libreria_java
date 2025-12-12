# Literalura - Catálogo de Libros

Proyecto de catálogo de libros desarrollado con Java, Spring Boot y PostgreSQL.

## Descripción

Literalura es una aplicación de consola que permite registrar libros en una base de datos y obtener información sobre los libros registrados. La aplicación consume la API de Gutendex para obtener información de libros.

## Tecnologías

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL**
- **Jackson** (para procesamiento JSON)

## Requisitos Previos

1. Java 17 o superior instalado
2. PostgreSQL instalado y ejecutándose
3. Maven instalado

## Configuración

### 1. Base de Datos PostgreSQL

Crea una base de datos en PostgreSQL:

```sql
CREATE DATABASE literalura_db;
```

### 2. Configuración de la Aplicación

Edita el archivo `src/main/resources/application.properties` con tus credenciales de PostgreSQL:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

## Ejecución

1. Compila el proyecto:
```bash
mvn clean install
```

2. Ejecuta la aplicación:
```bash
mvn spring-boot:run
```

O ejecuta directamente la clase `LiteraluraApplication`.

## Funcionalidades

La aplicación de consola ofrece las siguientes opciones:

1. **Buscar libro por título**: Busca un libro en la API de Gutendex y lo registra en la base de datos
2. **Listar libros registrados**: Muestra todos los libros guardados en la base de datos
3. **Listar autores registrados**: Muestra todos los autores guardados en la base de datos
4. **Listar autores vivos en un determinado año**: Busca autores que estaban vivos en un año específico
5. **Listar libros por idioma**: Filtra libros por idioma (es, en, fr, pt, etc.)
6. **Salir**: Cierra la aplicación

## Estructura del Proyecto

```
src/main/java/com/literalura/
├── model/          # Entidades JPA (Book, Author)
├── repository/     # Repositorios Spring Data JPA
├── dto/            # Objetos de transferencia de datos para la API
├── service/        # Lógica de negocio y consumo de API
├── principal/      # Aplicación de consola con menú interactivo
└── LiteraluraApplication.java
```

## API Externa

La aplicación consume la API pública de [Gutendex](https://gutendex.com/) para obtener información sobre libros.

## Notas

- La aplicación crea automáticamente las tablas en la base de datos al iniciar
- Los libros y autores se guardan automáticamente cuando se buscan por primera vez
- La búsqueda de libros es case-insensitive

