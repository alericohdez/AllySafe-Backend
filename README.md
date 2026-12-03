# AllySafe — Documentación Completa del Proyecto (Módulos AED y PGV)

**AllySafe** es una plataforma multiplataforma (Backend REST en Spring Boot, Aplicación Web Progresiva en React y Aplicación Móvil Android en Kotlin) diseñada para la gestión de despensa personal, consulta de información nutricional y control de alérgenos e intolerancias alimentarias.

* **Autor:** Alejandro Rico Hernández — 2º CFGS Desarrollo de Aplicaciones Multiplataforma (IES El Rincón)
* **Módulos evaluados en este repositorio:** Acceso a Datos (**AED**) y Programación de Servicios y Procesos (**PGV**)
* **Repositorio Backend (AED + PGV):** `https://github.com/alericohdez/AllySafe-Backend.git`
* **Repositorio Frontend Web & PWA (DAD):** `https://github.com/alericohdez/AllySafe-Proyecto-Interdisciplinar.git`

---

## Índice de Contenidos

1. [Descripción del Sistema y Funcionalidades (AED / PGV)](#1-descripción-del-sistema-y-funcionalidades)
2. [Documentación de los Casos de Uso (AED)](#2-documentación-de-los-casos-de-uso)
3. [Documentación del Modelo de Datos (AED)](#3-documentación-del-modelo-de-datos)
4. [Documentación del ORM — Spring Data JPA / Hibernate (AED)](#4-documentación-del-orm--spring-data-jpa--hibernate)
5. [Documentación de la API REST y Endpoints M:N (PGV)](#5-documentación-de-la-api-rest-y-endpoints-mn-pgv)
6. [Manual de Instalación y Despliegue (AED)](#6-manual-de-instalación-y-despliegue)
7. [Manual de Usuario (AED)](#7-manual-de-usuario)

---

## 1. Descripción del Sistema y Funcionalidades

AllySafe resuelve la necesidad de identificar de forma rápida y segura si un producto alimentario es apto para un usuario según su perfil de alergias o intolerancias.

### Arquitectura General
* **Capa de Persistencia (AED):** Base de datos relacional **MySQL** (`allysafe`) compuesta por 6 tablas normalizadas.
* **Capa de Backend, ORM y API REST (AED + PGV):** Servicio desarrollado en **Java 21 + Spring Boot** bajo arquitectura en capas (`model`, `repository`, `service`, `controller`, `dto`), utilizando **Spring Data JPA (Hibernate)** para el mapeo objeto-relacional, **Jakarta Validation** para la integridad de datos de entrada y **Lombok**.
* **Clientes Frontend (DAD + PGL):**
  * **Web & PWA (React + Vite + Tailwind CSS):** Interfaz responsiva con modo oscuro OLED, selector de tamaño de fuente, soporte sin conexión mediante Service Worker y ayuda integrada en HTML5.
  * **Android Nativo (Kotlin + MVVM + Retrofit):** Aplicación móvil híbrida (XML Views + Jetpack Compose) conectada a la misma API REST.

### Funcionalidades Principales
1. **Autenticación y gestión de perfil:** Registro de nuevos usuarios e inicio de sesión con validación de credenciales.
2. **Gestión personalizada de alergias:** Asociación de alérgenos al perfil del usuario (`Usuario_Alergeno`) para resaltarlos automáticamente en las consultas.
3. **Consulta y filtrado avanzado de alimentos:** Búsqueda en tiempo real por nombre, marca o ingredientes, combinada con filtros por categoría alimentaria, límite calórico y exclusión por alérgenos.
4. **Control de alérgenos y trazas (Relación M:N):** Gestión de la relación muchos a muchos entre alimentos y alérgenos (`Alimento_Alergeno`), diferenciando explícitamente entre alérgenos contenidos en la receta y posibles trazas de fabricación (`es_traza`).
5. **Gestión CRUD completa:** Operaciones de alta, lectura, edición y eliminación de alimentos y sus relaciones con alérgenos.

---

## 2. Documentación de los Casos de Uso

### Diagrama de Casos de Uso

```mermaid
flowchart LR
    Usuario((Usuario))

    subgraph AllySafe [Sistema AllySafe]
        CU1([CU-01: Registrarse en el sistema])
        CU2([CU-02: Iniciar y cerrar sesión])
        CU3([CU-03: Configurar perfil de alergias])
        CU4([CU-04: Consultar y filtrar alimentos])
        CU5([CU-05: Ver detalle nutricional y trazas])
        CU6([CU-06: Registrar nuevo alimento])
        CU7([CU-07: Editar o eliminar alimento])
        CU8([CU-08: Gestionar alérgenos y trazas de un alimento])
    end

    Usuario --> CU1
    Usuario --> CU2
    Usuario --> CU3
    Usuario --> CU4
    Usuario --> CU5
    Usuario --> CU6
    Usuario --> CU7
    Usuario --> CU8
```

### Especificación de Casos de Uso

| Código | Caso de Uso | Actor | Descripción | Precondiciones | Flujo Principal |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **CU-01** | **Registrarse** | Usuario | Permite crear una cuenta nueva en la plataforma. | El correo no debe estar registrado previamente. | 1. Accede a `/register`.<br>2. Introduce nombre, correo y contraseña.<br>3. El sistema valida los campos y persiste el usuario (`POST /api/usuarios/registro`). |
| **CU-02** | **Iniciar sesión** | Usuario | Autentica al usuario y habilita el acceso a su despensa. | Tener una cuenta activa en el sistema. | 1. Introduce correo y contraseña en `/login`.<br>2. El backend verifica credenciales (`POST /api/usuarios/login`).<br>3. Se guarda la sesión y redirige a `/home`. |
| **CU-03** | **Gestionar alergias** | Usuario | Configura las intolerancias que deben destacarse en la app. | Sesión iniciada. | 1. Accede a `/ajustes`.<br>2. Selecciona sus alérgenos de la lista maestra.<br>3. El sistema actualiza su perfil de alergias (`Usuario_Alergeno`). |
| **CU-04** | **Consultar y filtrar alimentos** | Usuario | Busca productos seguros aplicando filtros combinados. | Sesión iniciada y catálogo cargado. | 1. Accede a `/home` (`GET /api/alimento/listar`).<br>2. Escribe texto o selecciona categoría/alérgeno/calorías.<br>3. El sistema muestra las tarjetas coincidentes. |
| **CU-05** | **Ver detalle y trazas** | Usuario | Inspecciona ingredientes, calorías, código de barras y alérgenos. | Existir alimentos en el listado. | 1. Pulsa sobre la tarjeta de un alimento.<br>2. Se despliega la ficha completa diferenciando alérgenos directos y trazas (`es_traza`). |
| **CU-06** | **Crear alimento** | Usuario | Añade un producto nuevo a la base de datos. | Sesión iniciada. | 1. Pulsa **+ Añadir alimento** (`/nuevo-alimento`).<br>2. Rellena nombre, marca, calorías, código de barras, categoría e ingredientes.<br>3. Envía mediante `POST /api/alimento/guardar`. |
| **CU-07** | **Editar / Eliminar alimento** | Usuario | Modifica o borra un alimento registrado previamente. | El alimento debe existir en la base de datos. | 1. Pulsa **Editar** (`PUT /api/alimento/{id}`) o **Eliminar** (`DELETE /api/alimento/{id}`).<br>2. El sistema actualiza o borra el registro en MySQL. |
| **CU-08** | **Gestionar alérgenos de alimento** | Usuario | Asocia, consulta, modifica o elimina alérgenos/trazas de un producto. | Existir el alimento y el alérgeno. | 1. Realiza operaciones sobre `/api/alimento-alergeno` (`GET`, `POST`, `PUT`, `DELETE`).<br>2. El sistema actualiza la tabla intermedia `Alimento_Alergeno`. |

---

## 3. Documentación del Modelo de Datos

### 3.1. Diagrama Entidad / Relación (E/R)

```mermaid
erDiagram
    USUARIO ||--o{ ALIMENTO : "crea (1:N)"
    CATEGORIA ||--o{ ALIMENTO : "clasifica (1:N)"
    USUARIO }o--o{ ALERGENO : "padece (M:N)"
    ALIMENTO }o--o{ ALERGENO : "contiene / trazas (M:N)"

    USUARIO {
        int id_usuario PK
        string nombre
        string correo UK
        string contrasena
    }
    CATEGORIA {
        int id_categoria PK
        string nombre
        string icono_url
        text descripcion
    }
    ALERGENO {
        int id_alergeno PK
        string nombre
    }
    ALIMENTO {
        int id_alimento PK
        string nombre
        string marca
        int calorias
        string codigo_barras
        text ingredientes
    }
```

### 3.2. Diagrama de Clases (UML)

```mermaid
classDiagram
    class Usuario {
        -Integer idUsuario
        -String nombre
        -String correo
        -String contrasena
        -Set~Alergeno~ alergenos
    }

    class Categoria {
        -Integer idCategoria
        -String nombre
        -String iconoUrl
        -String descripcion
    }

    class Alergeno {
        -Integer idAlergeno
        -String nombre
    }

    class Alimento {
        -Integer idAlimento
        -String nombre
        -String marca
        -Integer calorias
        -String codigoBarras
        -String ingredientes
        -Usuario usuario
        -Categoria categoria
    }

    class AlimentoAlergeno {
        -Integer idAlimentoAlergeno
        -boolean esTraza
        -Alimento alimento
        -Alergeno alergeno
    }

    Usuario "1" --> "0..*" Alimento : crea
    Categoria "1" --> "0..*" Alimento : agrupa
    Usuario "0..*" -- "0..*" Alergeno : tiene
    Alimento "1" *-- "0..*" AlimentoAlergeno : posee
    Alergeno "1" -- "0..*" AlimentoAlergeno : se asocia
```

### 3.3. Esquema Relacional

La transformación del modelo lógico al modelo relacional da lugar a **6 tablas** (4 entidades principales y 2 tablas intermedias para resolver las relaciones M:N):

* **Usuario** (`id_usuario` [PK], `nombre`, `correo` [UK], `contrasena`)
* **Categoria** (`id_categoria` [PK], `nombre`, `icono_url`, `descripcion`)
* **Alergeno** (`id_alergeno` [PK], `nombre`)
* **Alimento** (`id_alimento` [PK], `id_usuario` [FK -> Usuario], `id_categoria` [FK -> Categoria], `nombre`, `marca`, `calorias`, `codigo_barras`, `ingredientes`)
* **Usuario_Alergeno** (`id_usuario` [PK, FK -> Usuario], `id_alergeno` [PK, FK -> Alergeno])
* **Alimento_Alergeno** (`id_alimento_alergeno` [PK], `id_alimento` [FK -> Alimento, UK], `id_alergeno` [FK -> Alergeno, UK], `es_traza`)

```mermaid
erDiagram
    USUARIO ||--o{ ALIMENTO : "fk_alimento_usuario"
    CATEGORIA ||--o{ ALIMENTO : "fk_alimento_categoria"
    USUARIO ||--o{ USUARIO_ALERGENO : "fk_ua_usuario"
    ALERGENO ||--o{ USUARIO_ALERGENO : "fk_ua_alergeno"
    ALIMENTO ||--o{ ALIMENTO_ALERGENO : "fk_aa_alimento"
    ALERGENO ||--o{ ALIMENTO_ALERGENO : "fk_aa_alergeno"

    USUARIO {
        INT id_usuario PK
        VARCHAR(50) nombre
        VARCHAR(50) correo UK
        VARCHAR(50) contrasena
    }
    CATEGORIA {
        INT id_categoria PK
        VARCHAR(50) nombre
        VARCHAR(255) icono_url
        TEXT descripcion
    }
    ALERGENO {
        INT id_alergeno PK
        VARCHAR(50) nombre
    }
    ALIMENTO {
        INT id_alimento PK
        INT id_usuario FK
        INT id_categoria FK
        VARCHAR(50) nombre
        VARCHAR(50) marca
        INT calorias
        VARCHAR(50) codigo_barras
        TEXT ingredientes
    }
    USUARIO_ALERGENO {
        INT id_usuario PK,FK
        INT id_alergeno PK,FK
    }
    ALIMENTO_ALERGENO {
        INT id_alimento_alergeno PK
        INT id_alimento FK
        INT id_alergeno FK
        BOOLEAN es_traza
    }
```

### 3.4. Descripción de Tablas, Campos, Claves y Relaciones

#### Tabla `Usuario`
| Campo | Tipo SQL | Clave / Restricción | Descripción |
| :--- | :--- | :--- | :--- |
| `id_usuario` | `INT` | **PK**, `AUTO_INCREMENT` | Identificador único del usuario. |
| `nombre` | `VARCHAR(50)` | `NOT NULL` | Nombre completo o alias del usuario. |
| `correo` | `VARCHAR(50)` | `NOT NULL`, `UNIQUE` | Correo electrónico utilizado para el inicio de sesión. |
| `contrasena` | `VARCHAR(50)` | `NOT NULL` | Credencial de acceso del usuario. |

#### Tabla `Categoria`
| Campo | Tipo SQL | Clave / Restricción | Descripción |
| :--- | :--- | :--- | :--- |
| `id_categoria` | `INT` | **PK**, `AUTO_INCREMENT` | Identificador único de la categoría alimentaria. |
| `nombre` | `VARCHAR(50)` | `NOT NULL` | Nombre de la familia de alimentos (Lácteos, Galletas, Panadería, Bebidas...). |
| `icono_url` | `VARCHAR(255)` | `NULL` | Ruta o URL del icono representativo de la categoría. |
| `descripcion` | `TEXT` | `NULL` | Descripción general de los productos incluidos en la categoría. |

#### Tabla `Alergeno`
| Campo | Tipo SQL | Clave / Restricción | Descripción |
| :--- | :--- | :--- | :--- |
| `id_alergeno` | `INT` | **PK**, `AUTO_INCREMENT` | Identificador único del alérgeno. |
| `nombre` | `VARCHAR(50)` | `NOT NULL` | Nombre oficial del alérgeno (Gluten, Leche, Frutos de cáscara, Soja, etc.). |

#### Tabla `Alimento`
| Campo | Tipo SQL | Clave / Restricción | Descripción |
| :--- | :--- | :--- | :--- |
| `id_alimento` | `INT` | **PK**, `AUTO_INCREMENT` | Identificador único del producto alimentario. |
| `id_usuario` | `INT` | **FK** (`Usuario.id_usuario`), `NOT NULL`, `ON DELETE CASCADE` | Usuario que dio de alta el alimento. |
| `id_categoria` | `INT` | **FK** (`Categoria.id_categoria`), `NOT NULL`, `ON DELETE CASCADE` | Categoría a la que pertenece el producto. |
| `nombre` | `VARCHAR(50)` | `NOT NULL` | Denominación comercial o genérica del alimento. |
| `marca` | `VARCHAR(50)` | `NULL` | Fabricante o marca comercial del producto. |
| `calorias` | `INT` | `NULL` | Valor energético expresado en kilocalorías (kcal). |
| `codigo_barras` | `VARCHAR(50)` | `NULL` | Código EAN/UPC del envase. |
| `ingredientes` | `TEXT` | `NULL` | Listado completo de ingredientes del etiquetado. |

#### Tabla `Usuario_Alergeno` (Resolución M:N)
| Campo | Tipo SQL | Clave / Restricción | Descripción |
| :--- | :--- | :--- | :--- |
| `id_usuario` | `INT` | **PK**, **FK** (`Usuario.id_usuario`), `ON DELETE CASCADE` | Referencia al usuario que presenta la alergia. |
| `id_alergeno` | `INT` | **PK**, **FK** (`Alergeno.id_alergeno`), `ON DELETE CASCADE` | Referencia al alérgeno asociado al usuario. |

#### Tabla `Alimento_Alergeno` (Resolución M:N con atributo)
| Campo | Tipo SQL | Clave / Restricción | Descripción |
| :--- | :--- | :--- | :--- |
| `id_alimento_alergeno` | `INT` | **PK**, `AUTO_INCREMENT` | Identificador único de la relación alimento-alérgeno. |
| `id_alimento` | `INT` | **FK** (`Alimento.id_alimento`), `UNIQUE (id_alimento, id_alergeno)`, `NOT NULL` | Alimento analizado. |
| `id_alergeno` | `INT` | **FK** (`Alergeno.id_alergeno`), `UNIQUE (id_alimento, id_alergeno)`, `NOT NULL` | Alérgeno detectado en el producto. |
| `es_traza` | `BOOLEAN` | `DEFAULT FALSE` | Indica si el alérgeno es un ingrediente directo (`false`) o una posible traza (`true`). |

#### Resumen de Relaciones
1. **Usuario — Alimento (`1:N`):** Un usuario puede registrar múltiples alimentos, y cada alimento pertenece a un único usuario creador.
2. **Categoria — Alimento (`1:N`):** Una categoría agrupa múltiples alimentos, y cada alimento pertenece a una única categoría.
3. **Usuario — Alergeno (`M:N`):** Un usuario puede padecer varios alérgenos y un alérgeno puede afectar a múltiples usuarios (materializada en `Usuario_Alergeno`).
4. **Alimento — Alergeno (`M:N` con atributo `es_traza`):** Un alimento puede contener o presentar trazas de varios alérgenos y viceversa (materializada en la entidad intermedia `Alimento_Alergeno`).

---

## 4. Documentación del ORM — Spring Data JPA / Hibernate

El mapeo objeto-relacional se implementa en el paquete `com.ieselrincon.AllySafe.model` utilizando anotaciones estándar de **Jakarta Persistence (`jakarta.persistence`)** y **Jakarta Validation**.

### Clases de Entidad Mapeadas

1. **`Usuario.java` (`@Table(name = "Usuario")`)**
   * **Clave primaria:** `@Id @GeneratedValue(strategy = GenerationType.IDENTITY)` sobre `idUsuario` (`id_usuario`).
   * **Validaciones:** `@NotBlank` en `nombre`, `correo` y `contrasena`; `@Email` y `unique = true` en `correo`.
   * **Relación M:N mapeada:**
     ```java
     @ManyToMany
     @JoinTable(
         name = "Usuario_Alergeno",
         joinColumns = @JoinColumn(name = "id_usuario"),
         inverseJoinColumns = @JoinColumn(name = "id_alergeno")
     )
     private Set<Alergeno> alergenos = new HashSet<>();
     ```

2. **`Categoria.java` (`@Table(name = "Categoria")`)**
   * **Clave primaria:** `idCategoria` (`id_categoria`) con estrategia `GenerationType.IDENTITY`.
   * **Atributos mapeados:** `@NotBlank` en `nombre` (`length = 50, nullable = false`), `iconoUrl` (`@Column(name = "icono_url")`) y `descripcion` (`@Column(columnDefinition = "TEXT")`).

3. **`Alergeno.java` (`@Table(name = "Alergeno")`)**
   * **Clave primaria:** `idAlergeno` (`id_alergeno`) con estrategia `GenerationType.IDENTITY`.
   * **Atributos mapeados:** `nombre` (`@NotBlank`, `length = 50, nullable = false`).

4. **`Alimento.java` (`@Table(name = "Alimento")`)**
   * **Clave primaria:** `idAlimento` (`id_alimento`) con estrategia `GenerationType.IDENTITY`.
   * **Validaciones:** `@NotBlank` en `nombre` y `@PositiveOrZero` en `calorias`.
   * **Relaciones N:1 mapeadas:**
     ```java
     @ManyToOne(optional = false)
     @JoinColumn(name = "id_usuario", nullable = false)
     private Usuario usuario;

     @ManyToOne(optional = false)
     @JoinColumn(name = "id_categoria", nullable = false)
     private Categoria categoria;
     ```

5. **`AlimentoAlergeno.java` (`@Table(name = "Alimento_Alergeno")`)**
   * **Justificación ORM:** Al incorporar el atributo propio `es_traza`, la relación muchos a muchos entre `Alimento` y `Alergeno` se descompone en una entidad intermedia con restricción `@UniqueConstraint(columnNames = {"id_alimento", "id_alergeno"})`.
   * **Relaciones N:1 y validaciones mapeadas:**
     ```java
     @NotNull(message = "El alimento es obligatorio")
     @ManyToOne(optional = false)
     @JoinColumn(name = "id_alimento", nullable = false)
     private Alimento alimento;

     @NotNull(message = "El alérgeno es obligatorio")
     @ManyToOne(optional = false)
     @JoinColumn(name = "id_alergeno", nullable = false)
     private Alergeno alergeno;

     @Column(name = "es_traza")
     private boolean esTraza;
     ```

### Capa de Acceso a Datos (`repository/`)
Las interfaces `UsuarioRepository`, `CategoriaRepository`, `AlergenoRepository`, `AlimentoRepository` y `AlimentoAlergenoRepository` extienden de `JpaRepository<Entidad, Integer>`, delegando en Hibernate la generación automática de consultas SQL y operaciones transaccionales (`findAll`, `findById`, `save`, `deleteById`), además de consultas derivadas como `findByUsuarioIdUsuario`, `findByCategoriaIdCategoria`, `findByAlimentoIdAlimento` y `findByAlergenoIdAlergeno`.

---

## 5. Documentación de la API REST y Endpoints M:N (PGV)

El servicio web RESTful está implementado en `com.ieselrincon.AllySafe.controller` bajo una arquitectura desacoplada **Controller → Service → Repository**, con soporte CORS (`@CrossOrigin(origins = "*")`) y validación automática de cargas útiles JSON mediante `@Valid`.

### 5.1. Endpoints sobre la Relación Muchos a Muchos (`Alimento` ↔ `Alergeno`)
Para cumplir el requisito de gestionar una relación **M:N** con los cuatro verbos HTTP (`GET`, `POST`, `PUT`, `DELETE`) y validaciones de integridad (`@NotNull`), se expone el recurso **`/api/alimento-alergeno`** sobre la entidad intermedia `AlimentoAlergeno`:

| Método HTTP | Ruta del Endpoint | Validación / Parámetros | Descripción | Códigos de Respuesta |
| :--- | :--- | :--- | :--- | :--- |
| **`GET`** | `/api/alimento-alergeno` | — | Lista todas las asociaciones alimento-alérgeno registradas. | `200 OK` |
| **`GET`** | `/api/alimento-alergeno/{id}` | `@PathVariable Integer id` | Obtiene una asociación concreta por su ID. | `200 OK`, `404 Not Found` |
| **`POST`** | `/api/alimento-alergeno` | `@Valid @RequestBody AlimentoAlergeno` (`@NotNull` en `alimento` y `alergeno`) | Asocia un alérgeno (o traza con `esTraza: true`) a un alimento. | `201 Created`, `400 Bad Request` |
| **`PUT`** | `/api/alimento-alergeno/{id}` | `@PathVariable Integer id`, `@Valid @RequestBody AlimentoAlergeno` | Actualiza el alérgeno vinculado o modifica el indicador `esTraza`. | `200 OK`, `404 Not Found`, `400 Bad Request` |
| **`DELETE`** | `/api/alimento-alergeno/{id}` | `@PathVariable Integer id` | Elimina la relación entre el alimento y el alérgeno. | `204 No Content`, `404 Not Found` |

#### Ejemplo de Payload JSON (`POST /api/alimento-alergeno`)
```json
{
  "alimento": { "idAlimento": 1 },
  "alergeno": { "idAlergeno": 7 },
  "esTraza": false
}
```

### 5.2. Resto de Endpoints de la API REST

| Recurso / Controlador | Método HTTP | Ruta | Validaciones | Descripción |
| :--- | :--- | :--- | :--- | :--- |
| **Alimentos** (`AlimentoController`) | `GET` | `/api/alimento/listar` | — | Devuelve el catálogo completo de alimentos. |
| **Alimentos** (`AlimentoController`) | `GET` | `/api/alimento/{id}` | `@PathVariable Integer id` | Consulta el detalle de un alimento por su ID. |
| **Alimentos** (`AlimentoController`) | `POST` | `/api/alimento/guardar` | `@Valid @RequestBody` (`@NotBlank nombre`, `@PositiveOrZero calorias`) | Crea un nuevo alimento vinculado a usuario y categoría (`201 Created`). |
| **Alimentos** (`AlimentoController`) | `PUT` | `/api/alimento/{id}` | `@PathVariable Integer id`, `@Valid @RequestBody` | Actualiza los datos de un alimento existente (`200 OK` / `404 Not Found`). |
| **Alimentos** (`AlimentoController`) | `DELETE` | `/api/alimento/{id}` | `@PathVariable Integer id` | Elimina un alimento por su ID (`204 No Content` / `404 Not Found`). |
| **Usuarios** (`UsuarioController`) | `POST` | `/api/usuarios/registro` | `@Valid @RequestBody Usuario` (`@NotBlank`, `@Email`) | Registra un nuevo usuario en la base de datos. |
| **Usuarios** (`UsuarioController`) | `POST` | `/api/usuarios/login` | `@Valid @RequestBody LoginRequest` | Autentica al usuario y devuelve su perfil. |
| **Categorías** (`CategoriaController`) | `GET` | `/api/categoria/listar` | — | Lista todas las categorías alimentarias disponibles. |
| **Alérgenos** (`AlergenoController`) | `GET` | `/api/alergeno/listar` | — | Lista los 14 alérgenos maestros disponibles. |

---

## 6. Manual de Instalación y Despliegue

> *La versión ilustrada con capturas de pantalla paso a paso se encuentra adjunta en el entregable PDF **`AlejandroRicoHernández-Manual de Instalación - AllySafe.pdf`**.*

Este apartado detalla los requisitos técnicos, la configuración de la base de datos relacional y las instrucciones paso a paso para instalar, compilar y ejecutar en entorno local el ecosistema completo de **AllySafe** (Base de Datos MySQL, API REST en Spring Boot, Cliente Web PWA en React y Aplicación Android en Kotlin).

### 6.1. Requisitos del Sistema

| Capa / Componente | Software Requerido | Observaciones de Configuración |
| :--- | :--- | :--- |
| **Sistema Operativo** | Windows 10/11, macOS o Linux | Permisos de red local para puertos `3306`, `8080` y `5173`. |
| **Base de Datos** | MySQL 8.0+ / MariaDB (XAMPP) | Servicio escuchando en `localhost:3306`. Cliente SQL (DBeaver). |
| **Backend (API & ORM)** | Java JDK 21 + Apache Maven 3.9+ | IntelliJ IDEA con procesamiento de anotaciones activo (Lombok). |
| **Frontend Web & PWA** | Node.js v18+ y npm | Navegador moderno (Chrome, Edge o Firefox) con soporte Service Worker. |
| **Cliente Android** | Android Studio + SDK API 26+ | Emulador Android (accede al backend local vía `10.0.2.2:8080`). |

### 6.2. Paso 1: Configuración de la Base de Datos (MySQL)
1. Abre el panel de control de **XAMPP** (o el gestor de servicios de tu sistema operativo) e inicia el módulo **MySQL** comprobando que el estado pase a color verde en el puerto `3306`.
2. Abre **DBeaver** y crea una nueva conexión MySQL apuntando a `localhost:3306` con el usuario administrador (`root`).
3. No es necesario crear el esquema manualmente: la cadena JDBC del backend incluye `createDatabaseIfNotExist=true`, por lo que creará la base de datos `allysafe` al arrancar.

### 6.3. Paso 2: Instalación y Ejecución del Backend (Spring Boot)
1. Clona el repositorio oficial del servidor en tu equipo local:
   ```bash
   git clone [https://github.com/alericohdez/AllySafe-Backend.git](https://github.com/alericohdez/AllySafe-Backend.git)
   cd AllySafe-Backend
   ```
2. Abre **IntelliJ IDEA**, selecciona `File → Open...` y abre la carpeta raíz que contiene directamente el archivo `pom.xml`.
3. Verifica en `File → Project Structure` que el SDK seleccionado sea **Java 21** y habilita **Enable annotation processing** en `Settings → Build, Execution, Deployment → Compiler → Annotation Processors` para que Lombok genere los métodos de las entidades JPA.
4. Revisa el archivo `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/allysafe?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=
   spring.jpa.hibernate.ddl-auto=update
   ```
5. Ejecuta la clase principal `AllySafeApplication.java`. Hibernate generará automáticamente las 6 tablas (`Usuario`, `Categoria`, `Alergeno`, `Alimento`, `Usuario_Alergeno` y `Alimento_Alergeno`) y el servidor Tomcat quedará escuchando en `http://localhost:8080`.
6. Ejecuta en el editor SQL de DBeaver el script maestro inicial para poblar los alérgenos y categorías:
   ```sql
   USE allysafe;
   SET NAMES utf8mb4;

   INSERT INTO categoria (nombre, descripcion) VALUES
   ('Galletas', 'Galletas, pastas y repostería horneada'),
   ('Lácteos', 'Leche, quesos, yogures y derivados lácteos'),
   ('Panadería', 'Panes, bollería y productos de horno'),
   ('Bebidas', 'Zumos, refrescos, bebidas vegetales y aguas');

   INSERT INTO alergeno (nombre) VALUES
   ('Gluten'), ('Crustáceos'), ('Huevos'), ('Pescado'), ('Cacahuetes'), ('Soja'),
   ('Leche'), ('Frutos de cáscara'), ('Apio'), ('Mostaza'), ('Sésamo'), ('Sulfitos'),
   ('Altramuces'), ('Moluscos');
   ```

### 6.4. Paso 3: Instalación y Ejecución del Frontend Web y PWA (React)
1. Con el backend ya en ejecución en el puerto `8080`, clona el repositorio del cliente web e instala las dependencias con `npm`:
   ```bash
   git clone [https://github.com/alericohdez/AllySafe-Proyecto-Interdisciplinar.git](https://github.com/alericohdez/AllySafe-Proyecto-Interdisciplinar.git)
   cd AllySafe-Proyecto-Interdisciplinar
   npm install
   ```
2. Arranca el servidor de desarrollo de Vite:
   ```bash
   npm run dev
   ```
3. Abre el navegador en `http://localhost:5173` para utilizar la aplicación web completa.
4. **Modo Producción y Prueba PWA (Offline):** Para activar el Service Worker (`public/sw.js`) y probar la instalación como aplicación nativa, compila el proyecto y levanta la vista previa:
   ```bash
   npm run build
   npm run preview
   ```
   Accede a `http://localhost:4173` en una ventana normal del navegador.

### 6.5. Paso 4: Ejecución de la Aplicación Móvil Android (Opcional)
1. Abre el proyecto Android (`com.ieselrincon.allysafe`) en **Android Studio** y espera a que finalice la sincronización de Gradle.
2. Comprueba que el backend Spring Boot esté arrancado en tu equipo: el cliente `RetrofitClient.kt` apunta a `http://10.0.2.2:8080/api/`, dirección puente mediante la cual el emulador Android se comunica con el servidor local.
3. Selecciona un dispositivo virtual (API 26 o superior) y pulsa **Run (Play)** para desplegar la aplicación móvil.

---

## 7. Manual de Usuario

> *La versión ilustrada con capturas de pantalla de cada interfaz se encuentra adjunta en el entregable PDF **`AlejandroRicoHernández-Manual de Usuario - AllySafe.pdf`** y en la ayuda HTML5 integrada dentro de la aplicación (`/ayuda/html/index.html`).*

### 7.1. Introducción a AllySafe
**AllySafe** es una aplicación web progresiva (PWA) y móvil diseñada para gestionar tu despensa personal, consultar información nutricional y controlar de forma rápida y segura los alérgenos e intolerancias de cada producto alimentario:

* Consultar un catálogo de alimentos con sus ingredientes, calorías (kcal), marca, categoría y código de barras.
* Filtrar productos en tiempo real por nombre, ingrediente, categoría o exclusión de alérgenos concretos.
* Visualizar de forma destacada tus propias alergias y distinguir entre alérgenos contenidos y posibles trazas.
* Dar de alta nuevos alimentos, editarlos o eliminarlos de la base de datos.
* Consultar tu despensa incluso sin conexión a Internet desde el teléfono móvil o el ordenador.

> **Aviso de seguridad alimentaria:** La información mostrada en AllySafe sirve como apoyo personal. Comprueba siempre el etiquetado físico del envase antes de consumir cualquier producto, ya que los fabricantes pueden modificar su composición.

### 7.2. Registro e Inicio de Sesión
Para guardar tus alimentos y personalizar tus alertas de intolerancias necesitas acceder con una cuenta de usuario.

#### Crear una cuenta nueva (`/register`)
1. En la pantalla inicial, pulsa el enlace **¿Es tu primera vez? Regístrate**.
2. Introduce tu **Nombre**, **Correo electrónico** y una **Contraseña** segura.
3. Pulsa el botón de registro para crear tu perfil y entrar automáticamente en la aplicación.

#### Iniciar sesión (`/login`)
1. Introduce el correo electrónico y la contraseña asociados a tu cuenta.
2. Pulsa el botón **Iniciar sesión**. La sesión permanecerá activa mientras navegas hasta que la cierres manualmente desde los ajustes.

### 7.3. Consulta de Alimentos y Buscador Avanzado (`/home`)
La pantalla principal es el centro de consulta de tu despensa. En la parte superior muestra el contador de productos disponibles y debajo presenta cada alimento en forma de tarjeta interactiva:

* **Búsqueda y filtros combinados:** Utiliza la barra superior para buscar por nombre, marca o ingrediente, y despliega los selectores de **Alérgenos**, **Categoría** y **Máx. kcal** para acotar los resultados. Cada filtro activo aparece como una etiqueta azul (*chip*) que puedes retirar pulsando su **X**.
* **Despliegue de ficha nutricional:** Pulsa sobre cualquier tarjeta de alimento para desplegar su ficha completa con el listado de ingredientes, aporte calórico (kcal) y código de barras.

### 7.4. Mis Alergias y Control de Trazas
AllySafe cruza los alérgenos configurados en tu perfil con la composición de cada producto para alertarte antes de su consumo:

* **Alérgenos contenidos:** Indica los alérgenos presentes de forma directa en la receta del producto.
* **Posibles trazas:** Diferencia explícitamente aquellos alérgenos que pueden aparecer por contaminación cruzada durante la fabricación.

### 7.5. Añadir, Editar y Eliminar Alimentos (`/nuevo-alimento`)
* **Crear alimento:** Pulsa el botón **+ Añadir alimento** en la parte inferior de `/home`, completa los campos (**Nombre**, **Marca**, **Calorías**, **Código de barras**, **Categoría** e **Ingredientes**) y pulsa **Guardar**.
* **Editar o eliminar:** En las tarjetas de tus alimentos (o desde la sección **Mis alimentos** en Ajustes), pulsa **Editar** para modificar sus datos o **Eliminar** para borrarlo permanentemente.

### 7.6. Perfil, Accesibilidad y Ayuda (`/ajustes`)
Pulsa el icono de controles en la esquina superior derecha para abrir tu panel personal:

| Sección de Ajustes | Funcionalidad Disponible |
| :--- | :--- |
| **Tarjeta de Perfil** | Muestra tus iniciales, nombre de usuario y correo electrónico asociado. |
| **Mis Alergias** | Pulsa **Editar** para marcar o desmarcar tus alergias e intolerancias personales. |
| **Modo Oscuro** | Activa o desactiva el tema oscuro de alto contraste optimizado para lectura nocturna. |
| **Tamaño del Texto** | Permite alternar entre escala **Pequeño**, **Normal** y **Grande** en toda la interfaz. |
| **Ayuda y Cierre de Sesión** | El icono **?** de la cabecera abre la ayuda integrada con índice y buscador; el botón final **Cerrar sesión** desconecta tu cuenta de forma segura. |

### 7.7. Instalación y Uso sin Conexión (PWA)
* **Instalación en el dispositivo:** Abre AllySafe en Chrome, Edge o Safari y pulsa el icono de **Instalar aplicación** en la barra de direcciones (o **Añadir a pantalla de inicio** en móviles) para crear un acceso directo a pantalla completa.
* **Funcionamiento sin conexión (Offline):** Si pierdes la cobertura de red en un supermercado, AllySafe detecta automáticamente la desconexión, muestra un aviso superior y permite seguir consultando la interfaz y los alimentos almacenados localmente.
