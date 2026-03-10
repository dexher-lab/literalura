# 📚 LiterAlura — Catálogo de Libros

Aplicación de consola desarrollada como Challenge de la formación Backend con Java del programa **ONE (Oracle Next Education)** de Alura Latam. Permite buscar libros a través de la API pública de Gutendex y gestionar un catálogo local persistido en PostgreSQL.

---

## 💻 Descripción

LiterAlura conecta con la API de [Gutendex](https://gutendex.com/) para buscar libros del Proyecto Gutenberg. Cada libro consultado se almacena localmente junto a su autor, permitiendo realizar consultas, filtros y estadísticas sobre el catálogo guardado. La aplicación demuestra el uso práctico de **lambdas**, **streams**, **Spring Data JPA** y **consultas JPQL** en un proyecto de consola con Spring Boot.

---

## ✅ Funcionalidades

| # | Opción | Descripción |
|---|--------|-------------|
| 1 | Buscar libro por título | Consulta Gutendex, evita duplicados y persiste en BD |
| 2 | Listar libros registrados | Muestra todos los libros ordenados alfabéticamente |
| 3 | Listar autores registrados | Muestra autores con sus libros usando `JOIN FETCH` |
| 4 | Autores vivos en un año | Filtra por rango de nacimiento y fallecimiento |
| 5 | Libros por idioma | Muestra idiomas disponibles en BD y filtra por código |
| 6 | Top 10 más descargados | Ranking por número de descargas con `stream().sorted()` |
| 7 | Estadísticas de descargas | Total, promedio, máximo y mínimo con `IntSummaryStatistics` |
| 0 | Salir | Cierra la aplicación |

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Versión  | Uso |
|---|----------|---|
| Java | 17       | Lenguaje principal |
| Spring Boot | 3.5.11    | Framework base y arranque con `CommandLineRunner` |
| Spring Data JPA | incluido | Persistencia y consultas JPQL |
| Flyway | incluido | Migraciones controladas de base de datos |
| PostgreSQL | 15+      | Base de datos relacional |
| Gson | 2.13.0   | Parseo del JSON de la API |
| Lombok | incluido | Reducción de código repetitivo |
| HttpClient | Java 11+ | Cliente HTTP nativo sin dependencias adicionales |
| Maven | 3.8+     | Gestión de dependencias |

---

## 🗄️ Estructura del proyecto

```
src/main/java/com/literalura/
├── LiterAluraApplication.java     ← Punto de entrada, implementa CommandLineRunner
├── client/
│   └── GutendexClient.java        ← Consume la API REST de Gutendex con HttpClient nativo
├── dto/
│   ├── AutorApiDto.java            ← Record: mapea autor del JSON de la API
│   ├── LibroApiDto.java            ← Record: mapea libro del JSON de la API
│   └── RespuestaApiDto.java        ← Record: mapea la respuesta raíz { count, results }
├── model/
│   ├── Autor.java                  ← Entidad JPA — tabla autores
│   └── Libro.java                  ← Entidad JPA — tabla libros
├── repository/
│   ├── AutorRepository.java        ← JpaRepository con queries JPQL y JOIN FETCH
│   └── LibroRepository.java        ← JpaRepository con queries JPQL
├── service/
│   ├── AutorService.java           ← Lógica de negocio de autores
│   └── LibroService.java           ← Lógica de negocio de libros, streams y lambdas
└── ui/
    └── MenuPrincipal.java          ← Interacción con consola, validación de entrada
```

```
src/main/resources/
├── application.properties          ← Configuración local (no se sube a GitHub)
├── application.properties.example  ← Plantilla de configuración para nuevos clones
└── db/migration/
    ├── V1__crear_tabla_autores.sql
    └── V2__crear_tabla_libros.sql
```

---

## ⚙️ Requisitos previos

- Java 17 o superior
- IntelliJ IDEA Community Edition
- PostgreSQL 15 o superior
- Maven 3.8 o superior

---

## 🚀 Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/dexher-lab/literalura.git
cd literalura
```

### 2. Crear la base de datos en PostgreSQL

```sql
CREATE DATABASE literalura;
```

### 3. Configurar `application.properties`

Copia el archivo de ejemplo y completa con tus datos:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Edita `application.properties` con tu contraseña de PostgreSQL:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=TU_CONTRASEÑA
```

### 4. Ejecutar el proyecto

Abre el proyecto en IntelliJ IDEA y ejecuta la clase `LiterAluraApplication`.

Flyway creará automáticamente las tablas `autores` y `libros` al primer arranque.

---

## 🖥️ Uso de la aplicación

Al ejecutar la aplicación verás el menú principal:

```
╔══════════════════════════════════════╗
║          📖  LiterAlura               ║
╠══════════════════════════════════════╣
║  1 - Buscar libro por título          ║
║  2 - Listar libros registrados        ║
║  3 - Listar autores registrados       ║
║  4 - Autores vivos en un año          ║
║  5 - Libros por idioma                ║
║  6 - Top 10 más descargados           ║
║  7 - Estadísticas de descargas        ║
║  0 - Salir                            ║
╚══════════════════════════════════════╝
```

### Ejemplo — Buscar un libro

```
Ingresa el título del libro a buscar: hamlet

🔍 Buscando en Gutendex...
✅ Libro guardado:
┌─────────────────────────────────────
│ Título     : Hamlet
│ Autor      : Shakespeare, William
│ Idioma     : en
│ Descargas  : 318,957
└─────────────────────────────────────
```

### Ejemplo — Estadísticas de descargas

```
📊 Estadísticas de descargas
─────────────────────────────────────
  Libros analizados : 4
  Total descargas   : 1,245,832
  Promedio          : 311,458
  Máximo            : 318,957
  Mínimo            : 243,781
─────────────────────────────────────
```

---

## 🔍 Conceptos demostrados

### Lambdas y Streams

```java
// Ordenar libros alfabéticamente
libroRepository.findAll()
    .stream()
    .sorted((a, b) -> a.getTitulo().compareToIgnoreCase(b.getTitulo()))
    .toList();

// Estadísticas con IntSummaryStatistics
libroRepository.findAll()
    .stream()
    .mapToInt(l -> l.getNumeroDescargas() != null ? l.getNumeroDescargas() : 0)
    .summaryStatistics();
```

### Records como DTOs (Java moderno)

```java
public record LibroApiDto(
    Integer id,
    String title,
    List<AutorApiDto> authors,
    List<String> languages,
    @SerializedName("download_count") Integer downloadCount
) {}
```

### JOIN FETCH para evitar LazyInitializationException

```java
@Query("SELECT a FROM Autor a LEFT JOIN FETCH a.libros ORDER BY a.nombre ASC")
List<Autor> findAllConLibros();
```

### Consultas JPQL con Spring Data JPA

```java
@Query("""
    SELECT a FROM Autor a
    WHERE a.añoNacimiento <= :año
    AND (a.añoFallecimiento IS NULL OR a.añoFallecimiento >= :año)
    ORDER BY a.nombre ASC
    """)
List<Autor> findAutoresVivosEnAño(@Param("año") Integer año);
```

---

## 🗃️ Modelo de datos

```
autores
├── id                BIGSERIAL PK
├── nombre            VARCHAR(255)
├── año_nacimiento    INTEGER (nullable)
└── año_fallecimiento INTEGER (nullable)

libros
├── id                BIGSERIAL PK
├── gutendex_id       INTEGER UNIQUE  ← evita duplicados
├── titulo            VARCHAR(500)
├── idioma            VARCHAR(10)
├── numero_descargas  INTEGER
└── autor_id          BIGINT FK → autores
```

---

## 👤 Autor

Desarrollado como parte de la formación **Backend con Java — Oracle Next Education (ONE)**

---

## 📄 Licencia

Este proyecto está bajo la licencia MIT.
