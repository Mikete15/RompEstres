# Arquitectura de RompEstres

## Prototipo Beta - Fase III

```mermaid
flowchart TD
    A[Cliente] --> C[Navegador web]
    B[Administrador] --> C

    subgraph APP[Java 21 - Spring Boot]
        C --> D[Spring Security]
        D --> E[Controladores Spring MVC]
        E --> F[Servicios y logica de negocio]
        E --> G[Thymeleaf - HTML - CSS]
        G --> C
        F --> H[Spring Data JPA - Hibernate]
        H --> I[(Base de datos H2)]
    end

    H -. Implementacion futura .-> J[(MySQL)]

    subgraph CI[Gestion e integracion continua]
        K[GitHub] <--> L[Zube - Kanban]
        K -->|Webhook HTTPS| M[ngrok]
        M --> N[Drone Server]
        N --> O[Drone Runner - Docker - WSL 2]
        O --> P[Maven - JUnit]
        P -->|Resultados| N
        N -->|Estado de compilacion| K
    end

    K -. Codigo fuente .-> APP
```

## Funcionalidades implementadas

- Registro e inicio de sesion.
- Autenticacion y permisos.
- Catalogo y administracion de paquetes.
- Administracion de salas y horarios.
- Consulta de disponibilidad.
- Reservaciones y generacion de folios.
- Cancelaciones y reprogramaciones.
- Integracion de GitHub con Zube.
- Integracion continua con Drone CI.
- Siete pruebas automatizadas exitosas.

## Funcionalidades pendientes

- Recuperacion de contrasena.
- Inventario de materiales.
- Control de sesiones.
- Registro de asistencia.
- Verificacion de equipos de proteccion.
- Cobros y reportes.
- Bitacora de actividad.
- Persistencia definitiva con MySQL.

## Consideraciones tecnicas

La version actual utiliza H2 en memoria.
Drone CI se encuentra alojado localmente mediante Docker
Desktop y WSL 2, con una conexion HTTPS proporcionada
por ngrok.

La primera compilacion automatizada reporto siete
pruebas exitosas, cero fallos y cero errores.