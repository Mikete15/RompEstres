# Arquitectura de RompEstrés

## Arquitectura de la aplicación

RompEstrés utiliza una arquitectura por capas que
separa la presentación, seguridad, lógica de negocio
y acceso a datos.

```mermaid
flowchart TD
    A[Cliente] --> C[Navegador web]
    B[Administrador] --> C

    subgraph APP[Java 21 - Spring Boot]
        C --> D[Spring Security]
        D --> E[Controladores Spring MVC]
        E --> F[Servicios y logica de negocio]
        E --> G[Thymeleaf HTML CSS]
        G --> C
        F --> H[Spring Data JPA - Hibernate]
        H --> I[(Base de datos H2)]
    end

    H -. Migracion futura .-> J[(MySQL)]
```

## Descripción de las capas

| Capa | Responsabilidad |
|---|---|
| Presentación | Interfaces HTML, CSS y Thymeleaf |
| Seguridad | Autenticación, autorización y BCrypt |
| Controladores | Procesamiento de solicitudes HTTP |
| Servicios | Reglas y validaciones de negocio |
| Repositorios | Acceso a datos mediante Spring Data JPA |
| Modelos | Representación de entidades del sistema |
| Base de datos | Almacenamiento mediante H2 |

## Entidades principales

- Usuario.
- Rol.
- Paquete.
- Sala.
- Horario.
- Reservacion.
- EstadoReservacion.

## Integración continua y gestión del proyecto

```mermaid
flowchart TD
    A[Desarrollador] --> B[GitHub]
    B <--> C[GitHub Issues]
    C <--> D[GitHub Projects]
    B --> E[Pull Requests]
    E --> F[GitHub Actions]
    F --> G[Java 21 y Maven]
    G --> H[Pruebas JUnit]
    H --> I{Validaciones exitosas}
    I -->|Si| J[Generacion del JAR]
    I -->|No| K[Correccion de errores]
    K --> B
    J --> L[Artefactos de compilacion]
    L --> M[GitHub Releases]
    M --> N[Implementacion local]
```

## Evolución de las herramientas

Durante la Fase III se utilizaron Zube para la gestión
de actividades y Drone CI para la integración continua.

En la Fase IV se incorporaron GitHub Projects y
GitHub Actions como herramientas principales de
gestión e integración continua.

Esta transición permite centralizar el seguimiento
de requerimientos, código fuente, validaciones y
distribución de versiones en GitHub.

## Seguridad

Spring Security controla el acceso a las rutas
de acuerdo con los roles del sistema.

Las contraseñas se protegen mediante BCrypt.

La cuenta administrativa inicial se configura con
variables de entorno.

## Implementación

La aplicación utiliza un servidor web integrado
en Spring Boot y se distribuye como JAR ejecutable.

El despliegue seleccionado corresponde a un
ambiente local con Java 21 y base de datos H2.

[Regresar al inicio](../README.md)
