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

## Tabla de contenido

- [Demo](#demo)
- [Funcionalidades](#funcionalidades)
- [Arquitectura](#arquitectura)
- [Modelo de datos](#modelo-de-datos)
- [Tecnologías](#tecnologías)
- [Configuración del entorno](#configuración-del-entorno)
- [Ejecución](#ejecución)
- [Flujos de prueba](#flujos-de-prueba)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Checklist del desafío](#checklist-del-desafío)
- [Publicar en GitHub](#publicar-en-github)

## Demo

> Puedes reemplazar estas rutas por tus capturas reales cuando subas el proyecto.

![Menu principal](docs/images/menu-principal.png)
![Busqueda por titulo](docs/images/busqueda-libro.png)
![Listado autores vivos](docs/images/autores-vivos.png)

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

### 3. Variables de entorno (recomendado)

PowerShell:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/literalura"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="TU_PASSWORD_REAL"
```

El proyecto ya está preparado para leer estas variables desde `application.properties`.

## Ejecución

```bash
mvn clean compile
mvn spring-boot:run
```

## Flujos de prueba

- Buscar `Don Quixote`.
- Repetir la búsqueda para validar que no se duplique por `gutendexId`.
- Listar autores vivos en `1605` y `1950`.
- Filtrar idioma `en` y luego `es`.
- Probar opciones inválidas en menú y validar mensajes.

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

## Checklist del desafío

- [x] Configuración del proyecto Spring Boot
- [x] Consumo de API con `HttpClient`
- [x] Parseo JSON con Jackson (`@JsonAlias`, `@JsonIgnoreProperties`)
- [x] Persistencia con Spring Data JPA + PostgreSQL
- [x] Menú por consola con 5+ opciones
- [x] Búsqueda por título y listado de libros
- [x] Listado de autores y autores vivos por año
- [x] Estadísticas por idioma con derived queries

## Publicar en GitHub

```bash
git add .
git commit -m "docs: improve readme for final delivery"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/TU_REPO.git
git push -u origin main
```
