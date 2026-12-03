# AllySafe — Backend API REST y Persistencia (Módulos AED y PGV)

**AllySafe** es una plataforma multiplataforma (Backend REST en Spring Boot, Aplicación Web Progresiva en React y Aplicación Móvil Android en Kotlin) diseñada para la gestión de despensa personal, consulta de información nutricional y control de alérgenos e intolerancias alimentarias.

* **Autor:** Alejandro Rico Hernández — 2º DAM (IES El Rincón)
* **Repositorio Backend (AED + PGV):** `https://github.com/alericohdez/AllySafe-Backend.git`
* **Repositorio Frontend Web & PWA (DAD):** `https://github.com/alericohdez/AllySafe-Proyecto-Interdisciplinar.git`

---

## 1. Descripción del Sistema y Funcionalidades

AllySafe resuelve la necesidad de identificar de forma rápida y segura si un producto alimentario es apto para un usuario según su perfil de alergias o intolerancias.

### Arquitectura General
* **Capa de Persistencia (AED):** Base de datos relacional **MySQL** (`allysafe`) compuesta por 6 tablas normalizadas.
* **Capa de Backend, ORM y API REST (AED + PGV):** Servicio desarrollado en **Java 21 + Spring Boot** bajo arquitectura en capas (`model`, `repository`, `service`, `controller`, `dto`), utilizando **Spring Data JPA (Hibernate)** para el mapeo objeto-relacional, **Jakarta Validation** para la validación de entrada y **Lombok**.
* **Clientes Frontend (DAD + PGL):**
  * **Web & PWA (React + Vite + Tailwind CSS):** Interfaz responsiva con modo oscuro OLED, selector de tamaño de fuente, soporte sin conexión mediante Service Worker y ayuda integrada en HTML5.
  * **Android Nativo (Kotlin + MVVM + Retrofit):** Aplicación móvil híbrida (XML Views + Jetpack Compose) conectada a la misma API REST.

### Funcionalidades Principales
1. **Autenticación y gestión de perfil:** Registro de nuevos usuarios e inicio de sesión con validación de credenciales.
2. **Gestión personalizada de alergias:** Asociación de alérgenos al perfil del usuario (`Usuario_Alergeno`) para resaltarlos automáticamente en las consultas.
3. **Consulta y filtrado avanzado de alimentos:** Búsqueda por nombre, marca o ingredientes, combinada con filtros por categoría alimentaria y exclusión por alérgenos.
4. **Control de alérgenos y trazas (Relación M:N):** Gestión de la relación muchos a muchos entre alimentos y alérgenos (`Alimento_Alergeno`), diferenciando explícitamente entre alérgenos contenidos en la receta y posibles trazas de fabricación (`es_traza`).
5. **Gestión CRUD completa:** Operaciones de alta, lectura, edición y eliminación de alimentos y sus relaciones con alérgenos.

---

## 2. Casos de Uso de la Aplicación (AED)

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
