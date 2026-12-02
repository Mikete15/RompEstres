# RompEstrés

![Integración continua](https://github.com/Mikete15/RompEstres/actions/workflows/ci.yml/badge.svg?branch=master)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-green)
![Maven](https://img.shields.io/badge/Maven-Build-blue)

## Resumen ejecutivo

RompEstrés es una aplicación web desarrollada como
proyecto académico para la planeación de un futuro negocio
de entretenimiento en el que los clientes pueden romper
objetos dentro de espacios controlados.

### Problema identificado

La administración manual de paquetes, salas, horarios
y reservaciones puede generar errores de organización,
duplicidad de reservaciones y dificultades para controlar
la disponibilidad de las instalaciones.

### Solución propuesta

Desarrollé una aplicación web que centraliza la gestión
de estos procesos y permite diferenciar las operaciones
de los clientes y administradores mediante autenticación,
roles y permisos.

### Arquitectura

El sistema utiliza una arquitectura por capas basada
en Java 21, Spring Boot, Spring MVC, Spring Security,
Thymeleaf y Spring Data JPA.

```mermaid
flowchart TD
    A[Cliente] --> C[Navegador web]
    B[Administrador] --> C
    C --> D[Spring Security]
    D --> E[Controladores MVC]
    E --> F[Servicios]
    E --> G[Thymeleaf HTML CSS]
    G --> C
    F --> H[Repositorios JPA]
    H --> I[(Base de datos H2)]
```

## Tabla de contenidos

1. [Arquitectura del sistema](docs/arquitectura.md)
2. [Requerimientos técnicos](docs/requerimientos.md)
3. [Instalación y despliegue](docs/instalacion.md)
4. [Configuración](docs/configuracion.md)
5. [Manual de usuario](docs/manual-usuario.md)
6. [Manual de administrador](docs/manual-administrador.md)
7. [Guía de contribución](CONTRIBUTING.md)
8. [Roadmap](ROADMAP.md)
9. [Resultados de pruebas](docs/resultados-pruebas.md)

## Funcionalidades implementadas

- Registro de usuarios.
- Inicio y cierre de sesión.
- Autenticación, roles y permisos.
- Consulta del catálogo de paquetes.
- Administración de paquetes.
- Administración de salas y horarios.
- Consulta de disponibilidad.
- Generación de reservaciones con folio.
- Consulta de reservaciones.
- Cancelación y reprogramación de reservaciones.

## Tecnologías utilizadas

| Tecnología | Propósito |
|---|---|
| Java 21 | Lenguaje de programación |
| Spring Boot 4.2.0 | Framework de desarrollo |
| Spring MVC | Controladores web |
| Spring Security | Autenticación y autorización |
| BCrypt | Protección de contraseñas |
| Thymeleaf | Interfaz web |
| Spring Data JPA | Acceso a datos |
| Hibernate | Persistencia de entidades |
| H2 | Base de datos local |
| Maven | Gestión de dependencias y compilación |
| JUnit y Mockito | Pruebas automatizadas |
| GitHub Actions | Integración continua |
| GitHub Projects | Gestión del proyecto |

## Gestión del proyecto

El desarrollo se organiza mediante una metodología
Kanban y un flujo de trabajo basado en las ramas
master, develop y feature.

Se utilizan las herramientas integradas de GitHub
para mantener la trazabilidad de los requerimientos,
gestionar cambios y ejecutar pruebas automatizadas.

- [Issues](https://github.com/Mikete15/RompEstres/issues)
- [Projects](https://github.com/Mikete15/RompEstres/projects)
- [Pull Requests](https://github.com/Mikete15/RompEstres/pulls)
- [Actions](https://github.com/Mikete15/RompEstres/actions)
- [Releases](https://github.com/Mikete15/RompEstres/releases)

## Pruebas automatizadas

Para compilar el proyecto y ejecutar las pruebas
en Windows:

```powershell
.\mvnw.cmd clean verify
```

GitHub Actions ejecuta automáticamente la compilación,
las pruebas y la generación de artefactos.

## Alcance y limitaciones

El sistema corresponde a un prototipo académico
funcional. Los módulos de inventario, control de
sesiones, cobros, reportes y otras funcionalidades
pendientes se contemplan en el roadmap.

La implementación se realiza en un ambiente local.

## Autor

Miguel Javier Rendon Zacarias

Universidad Tecmilenio

Taller de productividad basada en herramientas
tecnológicas.

Fase IV - Resultados.

2026.
