<div align="center">

# 🗂️ Proyecto Optativa MVG

### API REST de Portfolio de Proyectos

Gestiona proyectos de software, sus estados, las tecnologías empleadas y los desarrolladores que han participado, con ranking de desarrolladores y documentación Swagger integrada.

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Wrapper-C71A36?logo=apachemaven&logoColor=white)
![OpenAPI](https://img.shields.io/badge/OpenAPI-Swagger%20UI-85EA2D?logo=swagger&logoColor=black)

</div>

---

## 📑 Tabla de contenidos

1. [Descripción general](#-descripción-general)
2. [Características](#-características)
3. [Stack tecnológico](#-stack-tecnológico)
4. [Arquitectura](#-arquitectura)
5. [Estructura del proyecto](#-estructura-del-proyecto)
6. [Modelo de datos](#-modelo-de-datos)
7. [Requisitos previos](#-requisitos-previos)
8. [Instalación y puesta en marcha](#-instalación-y-puesta-en-marcha)
9. [Configuración](#-configuración)
10. [Base de datos: esquema y datos de ejemplo](#-base-de-datos-esquema-y-datos-de-ejemplo)
11. [Referencia de la API](#-referencia-de-la-api)
12. [Objetos de transferencia (DTO)](#-objetos-de-transferencia-dto)
13. [Lógica de negocio destacada](#-lógica-de-negocio-destacada)
14. [Manejo de errores](#-manejo-de-errores)
15. [Documentación Swagger / OpenAPI](#-documentación-swagger--openapi)
16. [Pruebas](#-pruebas)
17. [Solución de problemas](#-solución-de-problemas)
18. [Limitaciones conocidas y mejoras futuras](#-limitaciones-conocidas-y-mejoras-futuras)
19. [Flujo de trabajo con Git](#-flujo-de-trabajo-con-git)
20. [Autor](#-autor)

---

## 📖 Descripción general

**Proyecto Optativa MVG** es un backend REST construido con **Spring Boot** que sirve como base de datos de un *portfolio de proyectos*. Permite registrar proyectos de software, asociarles un estado (por ejemplo, *En desarrollo* o *Finalizado*), las tecnologías utilizadas y los desarrolladores que han trabajado en ellos, así como consultar esa información de distintas formas (búsqueda por nombre, filtrado por estado, ranking de desarrolladores).

Está pensado para ser consumido por un frontend (la API tiene CORS habilitado) y sigue una arquitectura por capas clásica con separación entre entidades de persistencia y DTOs.

## ✨ Características

- CRUD de **proyectos** (crear, listar, buscar, actualizar y eliminar).
- Búsqueda de proyectos **por palabra** contenida en el nombre (insensible a mayúsculas).
- Filtrado de proyectos **por estado**.
- **Asignación de desarrolladores** a proyectos, evitando duplicados.
- Alta y baja de **desarrolladores** y **tecnologías**.
- **Ranking de desarrolladores** ordenado por número de proyectos.
- Relaciones muchos-a-muchos entre proyectos–tecnologías y proyectos–desarrolladores.
- Capa de **DTOs + conversores** que desacopla la API del modelo de datos.
- **CORS habilitado** en todos los controladores (`@CrossOrigin`).
- Carga optimizada con `@EntityGraph` para evitar consultas innecesarias.
- Documentación interactiva con **Swagger UI** (springdoc-openapi).
- JSON de respuesta con **indentación** para facilitar la lectura.
- **Maven Wrapper** incluido: no hace falta instalar Maven.

## 🛠️ Stack tecnológico

| Categoría | Tecnología | Detalle |
|---|---|---|
| Lenguaje | Java | 17 |
| Framework | Spring Boot | 4.2.0 |
| Web | Spring Web MVC (`spring-boot-starter-webmvc`) | API REST |
| Persistencia | Spring Data JPA + Hibernate | Repositorios `JpaRepository` |
| Base de datos | MySQL | Driver `mysql-connector-j` |
| Productividad | Lombok | `@Getter`, `@Setter`, `@Data`, `@AllArgsConstructor`, `@NoArgsConstructor` |
| Documentación | springdoc-openapi | `springdoc-openapi-starter-webmvc-ui` 3.2.1 |
| Desarrollo | Spring Boot DevTools | Reinicio automático |
| Build | Apache Maven | Wrapper (`mvnw`, `mvnw.cmd`) |
| Testing | JUnit 5 + Spring Boot Test | `spring-boot-starter-data-jpa-test`, `spring-boot-starter-webmvc-test` |

## 🏗️ Arquitectura

La aplicación se organiza en **tres capas** más una capa de conversión:

```mermaid
flowchart LR
    C[Cliente / Frontend / Swagger] -->|HTTP JSON| CT[Controller]
    CT <-->|Entidad ⇄ DTO| CV[Converter]
    CT --> S[Service]
    S --> R[Repository]
    R --> DB[(MySQL<br/>proyectosdb)]
```

| Capa | Responsabilidad |
|---|---|
| **Controller** | Expone los endpoints REST, recibe/devuelve DTOs y fija los códigos HTTP. |
| **Converter** | Transforma entidades JPA en DTOs y viceversa (incluidas las relaciones anidadas). |
| **Service** (interfaz + `impl`) | Lógica de negocio, transacciones y resolución de relaciones. |
| **Repository** | Acceso a datos con Spring Data JPA y consultas derivadas por nombre de método. |
| **Model** | Entidades JPA mapeadas a las tablas de MySQL. |

## 📁 Estructura del proyecto

```
proyectooptativaMVG/
├── pom.xml
├── mvnw / mvnw.cmd                 # Maven Wrapper
├── .mvn/wrapper/
├── .gitignore
├── HELP.md
└── src/
    ├── main/
    │   ├── java/com/example/proyectooptativaMVG/
    │   │   ├── ProyectooptativaMvgApplication.java      # Clase principal
    │   │   ├── controller/
    │   │   │   ├── DevelopersController.java
    │   │   │   ├── ProjectsController.java
    │   │   │   ├── StatusController.java
    │   │   │   ├── TechnologiesController.java
    │   │   │   ├── converter/
    │   │   │   │   ├── DevelopersConverter.java
    │   │   │   │   ├── ProjectsConverter.java
    │   │   │   │   ├── StatusConverter.java
    │   │   │   │   └── TechnologiesConverter.java
    │   │   │   └── dto/
    │   │   │       ├── DevelopersDto.java
    │   │   │       ├── ProjectsDto.java
    │   │   │       ├── StatusDto.java
    │   │   │       └── TechnologiesDto.java
    │   │   ├── service/
    │   │   │   ├── DevelopersService.java
    │   │   │   ├── ProjectsService.java
    │   │   │   ├── StatusService.java
    │   │   │   ├── TechnologiesService.java
    │   │   │   └── impl/
    │   │   │       ├── DevelopersServiceImpl.java
    │   │   │       ├── ProjectsServiceImpl.java
    │   │   │       ├── StatusServiceImpl.java
    │   │   │       └── TechnologiesServiceImpl.java
    │   │   └── persistence/
    │   │       ├── model/
    │   │       │   ├── Developers.java
    │   │       │   ├── Projects.java
    │   │       │   ├── Status.java
    │   │       │   └── Technologies.java
    │   │       └── repository/
    │   │           ├── DevelopersRepository.java
    │   │           ├── ProjectsRepository.java
    │   │           ├── StatusRepository.java
    │   │           └── TechnologiesRepository.java
    │   └── resources/
    │       ├── application.yaml
    │       ├── static/
    │       └── templates/
    └── test/java/com/example/proyectooptativaMVG/
        └── ProyectooptativaMvgApplicationTests.java
```

## 🧩 Modelo de datos

### Diagrama entidad–relación

```mermaid
erDiagram
    STATUS ||--o{ PROJECTS : "clasifica"
    PROJECTS }o--o{ TECHNOLOGIES : "technologies_used_in_projects"
    PROJECTS }o--o{ DEVELOPERS : "developers_worked_on_projects"

    STATUS {
        bigint status_id PK
        varchar status_name
    }
    PROJECTS {
        bigint project_id PK
        varchar project_name
        varchar description
        date start_date
        date end_date
        varchar repository_url
        varchar demo_url
        varchar picture
        bigint status_id FK
    }
    TECHNOLOGIES {
        bigint tech_id PK
        varchar tech_name
    }
    DEVELOPERS {
        bigint dev_id PK
        varchar dev_name
        varchar dev_surname
        varchar email
        varchar linkedin_url
        varchar github_url
    }
```

### Entidades

| Entidad | Tabla | Campos | Relaciones |
|---|---|---|---|
| `Projects` | `projects` | `projectId`, `projectName`, `description`, `startDate`, `endDate`, `repositiryUrl`, `demoUrl`, `picture` | `@ManyToOne` → `Status`; `@ManyToMany` → `Technologies`; `@ManyToMany` → `Developers` |
| `Status` | `status` | `statusId`, `statusName` | `@OneToMany` → `Projects` (lado inverso) |
| `Technologies` | `technologies` | `techId`, `techName` | — |
| `Developers` | `developers` | `devId`, `devName`, `devSurname`, `email`, `linkedinUrl`, `githubUrl` | — |

Todas las claves primarias son autoincrementales (`GenerationType.IDENTITY`) y todas las relaciones usan carga **LAZY**. El lado propietario de las relaciones muchos-a-muchos es `Projects`.

## ✅ Requisitos previos

| Herramienta | Versión mínima | Comprobación |
|---|---|---|
| JDK | 17 | `java -version` |
| MySQL Server | 8.x (recomendado) | `mysql --version` |
| Git | cualquiera reciente | `git --version` |
| Maven | *No necesario* (se usa el wrapper) | — |

> 💡 Opcional: un IDE con soporte de Lombok (IntelliJ IDEA, Eclipse/STS o VS Code con *Extension Pack for Java*). Si el IDE no tiene el plugin de Lombok, verás errores en getters/setters aunque el proyecto compile bien con Maven.

## 🚀 Instalación y puesta en marcha

### 1. Clonar el repositorio

```bash
git clone https://github.com/MarianoVG2006/proyectooptativaMVG.git
cd proyectooptativaMVG
```

### 2. Preparar MySQL

Asegúrate de que MySQL está en ejecución en `localhost:3306` y de que el usuario configurado (por defecto `root` sin contraseña) tiene permisos. Después crea el esquema siguiendo la sección [Base de datos](#-base-de-datos-esquema-y-datos-de-ejemplo).

### 3. Arrancar la aplicación

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows (PowerShell o CMD)
mvnw.cmd spring-boot:run
```

> En Linux/macOS, si recibes *permission denied*, ejecuta antes `chmod +x mvnw`.

La API quedará disponible en **http://localhost:8080**.

### 4. Comprobar que funciona

```bash
curl http://localhost:8080/api/v1/projects
```

Debe devolver `[]` (o la lista de proyectos si ya existen datos). También puedes abrir Swagger UI en <http://localhost:8080/swagger-ui.html>.

### Generar y ejecutar el JAR

```bash
./mvnw clean package
java -jar target/proyectooptativaMVG-0.0.1-SNAPSHOT.jar
```

### Comandos Maven útiles

| Comando | Acción |
|---|---|
| `./mvnw clean` | Elimina la carpeta `target/` |
| `./mvnw compile` | Compila el código fuente |
| `./mvnw test` | Ejecuta los tests |
| `./mvnw package -DskipTests` | Empaqueta sin ejecutar tests |
| `./mvnw spring-boot:run` | Arranca la aplicación |

## ⚙️ Configuración

Fichero `src/main/resources/application.yaml`:

```yaml
spring:
  application:
    name: proyectooptativaMVG
  datasource:
    url: jdbc:mysql://localhost:3306/proyectosdb?createDatabaseIfNotExist=true&useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC
    username: root
    password:
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: none
  jackson:
    serialization:
      indent-output: true
```

| Propiedad | Valor por defecto | Descripción |
|---|---|---|
| `spring.datasource.url` | `jdbc:mysql://localhost:3306/proyectosdb?...` | Cadena de conexión. La BD `proyectosdb` se crea si no existe. |
| `spring.datasource.username` | `root` | Usuario de MySQL |
| `spring.datasource.password` | *(vacía)* | Contraseña de MySQL |
| `spring.jpa.hibernate.ddl-auto` | `none` | Hibernate **no** genera ni modifica tablas |
| `spring.jackson.serialization.indent-output` | `true` | JSON con formato legible |
| `server.port` | `8080` *(implícito)* | Puerto del servidor |

### Sobrescribir la configuración sin tocar el fichero

Spring Boot permite usar variables de entorno o argumentos de línea de comandos:

```bash
# Variables de entorno
export SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/proyectosdb?serverTimezone=UTC"
export SPRING_DATASOURCE_USERNAME="mi_usuario"
export SPRING_DATASOURCE_PASSWORD="mi_password"
./mvnw spring-boot:run

# Argumentos al ejecutar el JAR (por ejemplo, cambiar el puerto)
java -jar target/proyectooptativaMVG-0.0.1-SNAPSHOT.jar --server.port=9090
```

> ⚠️ **Seguridad:** no publiques contraseñas reales en el repositorio. Usa variables de entorno o un perfil de Spring (`application-local.yaml`) excluido de Git.

## 🗄️ Base de datos: esquema y datos de ejemplo

Como `ddl-auto` está en `none`, **las tablas deben existir antes de arrancar la aplicación**. El siguiente script está deducido de las entidades JPA:

```sql
CREATE DATABASE IF NOT EXISTS proyectosdb
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE proyectosdb;

CREATE TABLE status (
  status_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
  status_name VARCHAR(255)
);

CREATE TABLE technologies (
  tech_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
  tech_name VARCHAR(255)
);

CREATE TABLE developers (
  dev_id       BIGINT AUTO_INCREMENT PRIMARY KEY,
  dev_name     VARCHAR(255),
  dev_surname  VARCHAR(255),
  email        VARCHAR(255),
  linkedin_url VARCHAR(255),
  github_url   VARCHAR(255)
);

CREATE TABLE projects (
  project_id     BIGINT AUTO_INCREMENT PRIMARY KEY,
  project_name   VARCHAR(255),
  description    VARCHAR(255),
  start_date     DATE,
  end_date       DATE,
  repository_url VARCHAR(255),
  demo_url       VARCHAR(255),
  picture        VARCHAR(255),
  status_id      BIGINT,
  CONSTRAINT fk_projects_status
    FOREIGN KEY (status_id) REFERENCES status (status_id)
);

CREATE TABLE technologies_used_in_projects (
  projects_project_id  BIGINT NOT NULL,
  technologies_tech_id BIGINT NOT NULL,
  PRIMARY KEY (projects_project_id, technologies_tech_id),
  FOREIGN KEY (projects_project_id)  REFERENCES projects (project_id),
  FOREIGN KEY (technologies_tech_id) REFERENCES technologies (tech_id)
);

CREATE TABLE developers_worked_on_projects (
  projects_project_id BIGINT NOT NULL,
  developers_dev_id   BIGINT NOT NULL,
  PRIMARY KEY (projects_project_id, developers_dev_id),
  FOREIGN KEY (projects_project_id) REFERENCES projects (project_id),
  FOREIGN KEY (developers_dev_id)   REFERENCES developers (dev_id)
);
```

### Datos iniciales recomendados

No existe endpoint para crear **estados**, así que hay que insertarlos manualmente:

```sql
INSERT INTO status (status_name) VALUES
  ('Planificado'),
  ('En desarrollo'),
  ('Finalizado'),
  ('Pausado');

INSERT INTO technologies (tech_name) VALUES
  ('Java'), ('Spring Boot'), ('MySQL'), ('Angular'), ('React'), ('Docker');
```

Los desarrolladores, el resto de tecnologías y los proyectos pueden crearse después vía API.

## 📡 Referencia de la API

**URL base:** `http://localhost:8080/api/v1`
**Formato:** JSON (`Content-Type: application/json`)
**Autenticación:** ninguna (API abierta)

### Resumen de endpoints

| Recurso | Método | Ruta | Descripción | Éxito |
|---|---|---|---|---|
| Projects | `GET` | `/projects` | Listar todos los proyectos | `200` |
| Projects | `GET` | `/projects/{word}` | Buscar por palabra en el nombre | `200` |
| Projects | `GET` | `/projects/status/{statusId}` | Listar proyectos por estado | `200` |
| Projects | `POST` | `/projects` | Crear proyecto | `201` |
| Projects | `PUT` | `/projects/{id}` | Actualizar proyecto | `200` |
| Projects | `DELETE` | `/projects/{id}` | Eliminar proyecto | `204` |
| Projects | `POST` | `/projects/{projectId}/developers/{devId}` | Asignar desarrollador a proyecto | `201` |
| Developers | `POST` | `/developers` | Crear desarrollador | `201` |
| Developers | `DELETE` | `/developers/{id}` | Eliminar desarrollador | `204` |
| Developers | `GET` | `/developers/ranking` | Ranking por nº de proyectos | `200` |
| Technologies | `POST` | `/technologies` | Crear tecnología | `201` |
| Technologies | `DELETE` | `/technologies/{id}` | Eliminar tecnología | `204` |
| Status | — | `/status` | Controlador sin endpoints (reservado) | — |

---

### 🔹 Projects

#### `GET /api/v1/projects` — Listar proyectos

```bash
curl http://localhost:8080/api/v1/projects
```

**Respuesta `200 OK`**

```json
[
  {
    "projectId": 1,
    "projectName": "Mi portfolio",
    "description": "Aplicación web personal",
    "startDate": "2026-01-15",
    "endDate": "2026-06-30",
    "picture": "https://example.com/portfolio.png",
    "statusdto": { "statusId": 2, "statusName": "En desarrollo" },
    "technologies": [
      { "techId": 1, "techName": "Java" },
      { "techId": 2, "techName": "Spring Boot" }
    ],
    "developers": [
      {
        "devId": 1,
        "devName": "Ana",
        "devSurname": "García",
        "email": "ana@example.com",
        "linkedinUrl": "https://linkedin.com/in/ana",
        "githubUrl": "https://github.com/ana",
        "projectCount": null
      }
    ]
  }
]
```

#### `GET /api/v1/projects/{word}` — Buscar por nombre

Devuelve los proyectos cuyo nombre **contiene** la palabra indicada, sin distinguir mayúsculas de minúsculas.

```bash
curl http://localhost:8080/api/v1/projects/portfolio
```

Respuesta `200 OK` con la misma estructura que el listado (lista vacía si no hay coincidencias).

#### `GET /api/v1/projects/status/{statusId}` — Filtrar por estado

```bash
curl http://localhost:8080/api/v1/projects/status/2
```

| Respuesta | Cuándo |
|---|---|
| `200 OK` | El estado existe (la lista puede estar vacía) |
| `404 Not Found` | No existe un estado con ese id |

#### `POST /api/v1/projects` — Crear proyecto

El estado, las tecnologías y los desarrolladores **deben existir previamente**; basta con enviar su `id`.

```bash
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "projectName": "Mi portfolio",
    "description": "Aplicación web personal",
    "startDate": "2026-01-15",
    "endDate": "2026-06-30",
    "picture": "https://example.com/portfolio.png",
    "statusdto": { "statusId": 2 },
    "technologies": [ { "techId": 1 }, { "techId": 2 } ],
    "developers": [ { "devId": 1 } ]
  }'
```

Respuesta `201 Created` con el proyecto creado (incluyendo `projectId` y las relaciones resueltas).

#### `PUT /api/v1/projects/{id}` — Actualizar proyecto

Actualiza nombre, descripción, fechas e imagen. El estado, las tecnologías y los desarrolladores **solo se reemplazan si se incluyen** en el cuerpo de la petición.

```bash
curl -X PUT http://localhost:8080/api/v1/projects/1 \
  -H "Content-Type: application/json" \
  -d '{
    "projectName": "Mi portfolio v2",
    "description": "Versión renovada",
    "startDate": "2026-01-15",
    "endDate": "2026-09-30",
    "picture": "https://example.com/portfolio-v2.png",
    "statusdto": { "statusId": 3 }
  }'
```

> ⚠️ Los campos simples (`projectName`, `description`, fechas, `picture`) se sobrescriben siempre: si no los envías, quedarán a `null`.

#### `DELETE /api/v1/projects/{id}` — Eliminar proyecto

```bash
curl -X DELETE http://localhost:8080/api/v1/projects/1
```

Respuesta `204 No Content`. Las filas de las tablas intermedias asociadas al proyecto se eliminan automáticamente.

#### `POST /api/v1/projects/{projectId}/developers/{devId}` — Asignar desarrollador

Añade un desarrollador existente a un proyecto existente. Si ya estaba asignado, la operación **no duplica** la relación.

```bash
curl -X POST http://localhost:8080/api/v1/projects/1/developers/2
```

| Respuesta | Cuándo |
|---|---|
| `201 Created` | Asignado correctamente (o ya lo estaba). Devuelve el proyecto actualizado. |
| `404 Not Found` | El proyecto o el desarrollador no existen |

---

### 🔹 Developers

#### `POST /api/v1/developers` — Crear desarrollador

```bash
curl -X POST http://localhost:8080/api/v1/developers \
  -H "Content-Type: application/json" \
  -d '{
    "devName": "Ana",
    "devSurname": "García",
    "email": "ana@example.com",
    "linkedinUrl": "https://linkedin.com/in/ana",
    "githubUrl": "https://github.com/ana"
  }'
```

**Respuesta `201 Created`**

```json
{
  "devId": 1,
  "devName": "Ana",
  "devSurname": "García",
  "email": "ana@example.com",
  "linkedinUrl": "https://linkedin.com/in/ana",
  "githubUrl": "https://github.com/ana",
  "projectCount": null
}
```

#### `DELETE /api/v1/developers/{id}` — Eliminar desarrollador

```bash
curl -X DELETE http://localhost:8080/api/v1/developers/1
```

Respuesta `204 No Content`.

#### `GET /api/v1/developers/ranking` — Ranking de desarrolladores

Devuelve todos los desarrolladores con el campo `projectCount` (número de proyectos en los que participan), **ordenados de mayor a menor**.

```bash
curl http://localhost:8080/api/v1/developers/ranking
```

**Respuesta `200 OK`**

```json
[
  { "devId": 2, "devName": "Luis", "devSurname": "Pérez", "email": "luis@example.com",
    "linkedinUrl": null, "githubUrl": null, "projectCount": 5 },
  { "devId": 1, "devName": "Ana", "devSurname": "García", "email": "ana@example.com",
    "linkedinUrl": "https://linkedin.com/in/ana", "githubUrl": "https://github.com/ana", "projectCount": 3 }
]
```

---

### 🔹 Technologies

#### `POST /api/v1/technologies` — Crear tecnología

```bash
curl -X POST http://localhost:8080/api/v1/technologies \
  -H "Content-Type: application/json" \
  -d '{ "techName": "PostgreSQL" }'
```

**Respuesta `201 Created`**

```json
{ "techId": 7, "techName": "PostgreSQL" }
```

#### `DELETE /api/v1/technologies/{id}` — Eliminar tecnología

```bash
curl -X DELETE http://localhost:8080/api/v1/technologies/7
```

Respuesta `204 No Content`.

---

### 🔹 Status

`StatusController` está declarado en `/api/v1/status`, pero **todavía no expone endpoints**. Los estados se gestionan directamente en la base de datos. Internamente, `StatusService.getStatusById(id)` se usa para validar el estado al crear o actualizar proyectos.

## 📦 Objetos de transferencia (DTO)

### `ProjectsDto`

| Campo | Tipo | Descripción |
|---|---|---|
| `projectId` | `Long` | Identificador (lo asigna la BD) |
| `projectName` | `String` | Nombre del proyecto |
| `description` | `String` | Descripción |
| `startDate` | `LocalDate` (`yyyy-MM-dd`) | Fecha de inicio |
| `endDate` | `LocalDate` (`yyyy-MM-dd`) | Fecha de fin |
| `picture` | `String` | URL de la imagen |
| `statusdto` | `StatusDto` | Estado del proyecto |
| `technologies` | `List<TechnologiesDto>` | Tecnologías utilizadas |
| `developers` | `List<DevelopersDto>` | Desarrolladores participantes |

### `DevelopersDto`

| Campo | Tipo | Descripción |
|---|---|---|
| `devId` | `Long` | Identificador |
| `devName` | `String` | Nombre |
| `devSurname` | `String` | Apellidos |
| `email` | `String` | Correo electrónico |
| `linkedinUrl` | `String` | Perfil de LinkedIn |
| `githubUrl` | `String` | Perfil de GitHub |
| `projectCount` | `Long` | Nº de proyectos (solo se rellena en el ranking) |

### `StatusDto`

| Campo | Tipo |
|---|---|
| `statusId` | `Long` |
| `statusName` | `String` |

### `TechnologiesDto`

| Campo | Tipo |
|---|---|
| `techId` | `Long` |
| `techName` | `String` |

## 🧠 Lógica de negocio destacada

- **Resolución de relaciones** (`resolveRelations`): al crear o actualizar un proyecto, el estado, las tecnologías y los desarrolladores recibidos en el JSON se sustituyen por las entidades reales cargadas de la BD a partir de su `id`. Así se evita insertar entidades duplicadas o inconsistentes.
- **Transacciones**: las consultas están marcadas como `@Transactional(readOnly = true)` y las operaciones de escritura como `@Transactional`.
- **Optimización de carga** (`@EntityGraph`): `findAll()` y la búsqueda por nombre cargan junto al proyecto sus `developers` y `status`; la búsqueda por estado carga `status` y `technologies`.
- **Asignación idempotente**: `assignDeveloperToProject` comprueba si el desarrollador ya está asignado antes de añadirlo.
- **Ranking**: para cada desarrollador se ejecuta `countByDevelopers_DevId` y el resultado se ordena de forma descendente por `projectCount`.
- **Validación de estado**: `getProjectsByStatus` responde `404` si el estado no existe, en lugar de devolver una lista vacía engañosa.

## 🚦 Manejo de errores

| Código | Situación |
|---|---|
| `200 OK` | Consulta o actualización correcta |
| `201 Created` | Recurso creado / desarrollador asignado |
| `204 No Content` | Eliminación correcta |
| `404 Not Found` | Estado inexistente (`GET /projects/status/{id}`) o proyecto/desarrollador inexistente (`POST /projects/{projectId}/developers/{devId}`) |
| `500 Internal Server Error` | Ver [limitaciones conocidas](#-limitaciones-conocidas-y-mejoras-futuras): id inexistente en crear/actualizar proyecto, borrados que violan integridad referencial, etc. |

## 📚 Documentación Swagger / OpenAPI

Con la aplicación en marcha:

| Recurso | URL |
|---|---|
| Swagger UI | <http://localhost:8080/swagger-ui.html> |
| Especificación OpenAPI (JSON) | <http://localhost:8080/v3/api-docs> |

Desde Swagger UI puedes probar todos los endpoints directamente desde el navegador, sin necesidad de `curl` ni Postman.

## 🧪 Pruebas

```bash
./mvnw test
```

Actualmente el proyecto incluye `ProyectooptativaMvgApplicationTests`, un test de **carga de contexto** (`@SpringBootTest`) que verifica que la aplicación arranca correctamente. Necesita que MySQL esté accesible con la configuración de `application.yaml`.

Para probar la API manualmente puedes usar **Swagger UI**, **Postman**, **Insomnia** o `curl`.

## 🩺 Solución de problemas

| Problema | Causa probable | Solución |
|---|---|---|
| `Communications link failure` / `Connection refused` | MySQL no está arrancado o el puerto es otro | Inicia MySQL y verifica `localhost:3306` |
| `Access denied for user 'root'@'localhost'` | Usuario o contraseña incorrectos | Ajusta `username`/`password` en `application.yaml` o usa variables de entorno |
| `Table 'proyectosdb.projects' doesn't exist` | `ddl-auto: none` y no se creó el esquema | Ejecuta el [script SQL](#-base-de-datos-esquema-y-datos-de-ejemplo) |
| `Status not found with id: X` (500) | El estado no existe en la BD | Inserta los estados iniciales |
| `Port 8080 was already in use` | Otro proceso usa el puerto | Cierra el proceso o arranca con `--server.port=9090` |
| Errores de getters/setters en el IDE | Lombok no está habilitado | Instala el plugin de Lombok y activa el *annotation processing* |
| `permission denied: ./mvnw` | El wrapper no tiene permisos de ejecución | `chmod +x mvnw` |
| `Unsupported class file major version` | JDK distinto de 17+ | Instala JDK 17 o superior y revisa `JAVA_HOME` |

## ⚠️ Limitaciones conocidas y mejoras futuras

Estado actual del proyecto, para tenerlo presente al ampliarlo:

**Limitaciones**

- `repositoryUrl` y `demoUrl` existen en la entidad y la tabla, pero **no se exponen** en `ProjectsDto`, por lo que no se pueden leer ni escribir vía API. Además, en la entidad el campo se llama `repositiryUrl` (errata).
- Los errores de negocio en crear/actualizar proyecto (estado, tecnología, desarrollador o proyecto inexistentes) lanzan `RuntimeException`, lo que produce un **`500`** en lugar de un `404`.
- No hay un manejador global de excepciones (`@ControllerAdvice`) ni validación de entrada (`@Valid`, Bean Validation).
- Eliminar un desarrollador o una tecnología que esté asociado a algún proyecto puede **fallar por integridad referencial**, ya que las tablas intermedias pertenecen a `Projects`.
- No hay endpoints de consulta ni de alta para **Status**; hay que gestionarlo directamente en la BD.
- No hay endpoints `GET` ni `PUT` para desarrolladores y tecnologías (solo crear y borrar).
- El ranking ejecuta una consulta `COUNT` por cada desarrollador (patrón N+1).
- Sin autenticación ni autorización; `@CrossOrigin` sin restricciones permite cualquier origen.
- Solo existe un test de carga de contexto.
- Las credenciales de BD están en claro en `application.yaml`.

**Ideas de mejora**

- [ ] Exponer `repositoryUrl` y `demoUrl` en el DTO y corregir la errata.
- [ ] Añadir `@ControllerAdvice` con excepciones propias y respuestas `404`/`400` consistentes.
- [ ] Añadir validación con `jakarta.validation` (`@NotBlank`, `@Email`, etc.).
- [ ] Completar el CRUD de `Status`, `Developers` y `Technologies`.
- [ ] Paginación y ordenación en el listado de proyectos.
- [ ] Ranking con una única consulta `GROUP BY`.
- [ ] Migraciones de esquema con Flyway o Liquibase en lugar de `ddl-auto: none`.
- [ ] Tests unitarios (Mockito) y de integración (`@DataJpaTest`, `MockMvc`, Testcontainers).
- [ ] Perfiles de Spring (`dev`, `prod`) y secretos fuera del repositorio.
- [ ] `Dockerfile` y `docker-compose.yml` con la app y MySQL.
- [ ] Seguridad con Spring Security (JWT) y CORS restringido.
- [ ] Pipeline de CI con GitHub Actions.

## 🌿 Flujo de trabajo con Git

El repositorio utiliza un flujo de ramas tipo *Git Flow* simplificado:

```mermaid
gitGraph
    commit id: "integrado"
    branch develop
    checkout develop
    branch feature/status
    commit id: "status hecho"
    checkout develop
    merge feature/status
    branch feature/project
    commit id: "projects"
    checkout develop
    merge feature/project
    branch feature/developer
    commit id: "developer"
    checkout develop
    merge feature/developer
    branch feature/technologies
    commit id: "technologies"
    checkout develop
    merge feature/technologies
    branch feature/extra-endpoint
    commit id: "endpoints extra"
    checkout develop
    merge feature/extra-endpoint
```

| Rama | Propósito |
|---|---|
| `main` | Código estable |
| `develop` | Integración de funcionalidades |
| `feature/status` | Entidad, repositorio y servicio de estados |
| `feature/project` | CRUD de proyectos |
| `feature/developer` | Gestión de desarrolladores |
| `feature/technologies` | Gestión de tecnologías |
| `feature/extra-endpoint` | Endpoints adicionales (filtro por estado, asignación de desarrolladores, ranking) |

**Cómo contribuir**

```bash
git checkout develop
git pull origin develop
git checkout -b feature/mi-funcionalidad
# ... cambios y commits ...
git push origin feature/mi-funcionalidad
# Abrir Pull Request hacia develop
```

## 👤 Autor

**Mariano Verdugo González**
Proyecto de la asignatura optativa MVG.

- GitHub: [@MarianoVG2006](https://github.com/MarianoVG2006)
- Repositorio: <https://github.com/MarianoVG2006/proyectooptativaMVG>

---

<div align="center">

Hecho con ☕ y Spring Boot

</div>
