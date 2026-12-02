# Requerimientos técnicos

## Hardware recomendado

| Componente | Requerimiento recomendado |
|---|---|
| Procesador | 4 núcleos |
| Memoria RAM | 8 GB |
| Almacenamiento disponible | 5 GB |
| Conexión a Internet | Descarga de dependencias y acceso a GitHub |

## Software

| Componente | Versión o especificación |
|---|---|
| Sistema operativo | Windows 11 o compatible con Java 21 |
| JDK | Java 21 |
| Framework | Spring Boot 4.2.0 |
| Maven | 3.9 o Maven Wrapper incluido |
| IDE recomendado | IntelliJ IDEA |
| Control de versiones | Git |
| Navegador | Chrome, Edge o Firefox |

## Servidor de aplicaciones

Spring Boot incorpora un servidor web Tomcat embebido.
No es necesario instalar un servidor Tomcat independiente.

El puerto predeterminado de la aplicación es 8080.

## Base de datos

El prototipo utiliza H2 como motor de base de datos.
La configuración se encuentra en application.properties.

El perfil predeterminado utiliza almacenamiento en memoria para las pruebas. El perfil local utiliza almacenamiento persistente en archivos H2 y conserva los datos después de reiniciar la aplicación.

## Dependencias

- Spring Web MVC.
- Spring Data JPA.
- Spring Security.
- Spring Validation.
- Thymeleaf.
- Hibernate.
- H2 Database.
- MySQL Connector/J para una futura migración.
- JUnit.
- Mockito.

Las dependencias se administran mediante el archivo pom.xml
y se descargan automáticamente utilizando Maven.

## Herramientas de gestión e integración

- GitHub para el alojamiento del código fuente.
- GitHub Issues para la gestión de requerimientos.
- GitHub Projects para la organización Kanban.
- Pull Requests para la integración de cambios.
- GitHub Actions para la compilación y las pruebas.
- GitHub Releases para la distribución de versiones.

## Implementación

La modalidad de entrega seleccionada es una aplicación
Java empaquetada en un archivo JAR ejecutable para
su instalación local.

No se requiere contratar un servicio de hospedaje
en la nube.

[Regresar al inicio](../README.md)
