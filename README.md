# LiterAlura

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring_Boot-3.2.3-6DB33F?style=for-the-badge&logo=springboot&logoColor=white">
  <img alt="PostgreSQL" src="https://img.shields.io/badge/PostgreSQL-16%2B-336791?style=for-the-badge&logo=postgresql&logoColor=white">
  <img alt="Maven" src="https://img.shields.io/badge/Maven-3.9%2B-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white">
</p>

<p align="center">
  <img alt="API" src="https://img.shields.io/badge/API-Gutendex-222?style=flat-square">
  <img alt="Data" src="https://img.shields.io/badge/JSON-Jackson-000?style=flat-square">
  <img alt="ORM" src="https://img.shields.io/badge/ORM-Spring_Data_JPA-0A0A0A?style=flat-square">
  <img alt="CLI" src="https://img.shields.io/badge/UI-Consola-1f6feb?style=flat-square">
</p>

Aplicación de consola desarrollada con Spring Boot para construir un catálogo de libros y autores consumiendo la API **Gutendex**, transformando la respuesta JSON y persistiendo datos en **PostgreSQL**.


## Funcionalidades

1. Buscar libro por título en Gutendex y guardarlo en la base.
2. Listar todos los libros registrados.
3. Listar todos los autores registrados.
4. Listar autores vivos en un año específico.
5. Listar libros por idioma.
6. Mostrar estadísticas de cantidad de libros por idioma (`en` y `es`).
7. Manejo básico de errores de entrada en consola.

## Arquitectura

```text
CommandLineRunner (consola)
          |
          v
  ConsoleMenuService
          |
          v
     CatalogService
      /         \
     v           v
GutendexClient   Repositories (JPA)
                 |
                 v
             PostgreSQL
```

## Modelo de datos

### `Author`

- `id`
- `name` (único)
- `birthYear`
- `deathYear`

### `Book`

- `id`
- `gutendexId` (único)
- `title`
- `language` (solo primer idioma recibido)
- `downloadCount`
- `author` (`ManyToOne`)

## Tecnologías

- Java 17+
- Spring Boot 3.2.3
- Spring Data JPA
- PostgreSQL Driver
- Jackson Databind 2.16.2
- Maven 3.9+

## Configuración del entorno

### 1. Requisitos

- JDK 17 o superior
- Maven 3.9+
- PostgreSQL 16+

### 2. Crear base de datos

```sql
CREATE DATABASE literalura;

```
## Ejecución

```bash
mvn clean compile
mvn spring-boot:run
```

## Estructura del proyecto

```text
src/main/java/com/literalura
├── LiterAluraApplication.java
├── api
│   └── GutendexClient.java
├── dto
│   ├── GutendexAuthorDTO.java
│   ├── GutendexBookDTO.java
│   └── GutendexResponseDTO.java
├── model
│   ├── Author.java
│   └── Book.java
├── repository
│   ├── AuthorRepository.java
│   └── BookRepository.java
└── service
    ├── CatalogService.java
    └── ConsoleMenuService.java
```
## Demo

> Puedes reemplazar estas rutas por tus capturas reales cuando subas el proyecto.

![Menu principal](docs/images/pantalla_principal.png)



