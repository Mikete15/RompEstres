# Configuración del sistema

## Archivos de configuración

- src/main/resources/application.properties
- src/main/resources/application-local.properties

## Parámetros generales

| Propiedad | Valor |
|---|---|
| spring.application.name | RompEstres |
| server.port | 8080 |
| spring.datasource.driver-class-name | org.h2.Driver |
| spring.datasource.username | sa |
| spring.jpa.hibernate.ddl-auto | update |
| spring.jpa.show-sql | false |
| spring.jpa.open-in-view | false |
| spring.h2.console.enabled | false |
| spring.thymeleaf.cache | false |
| spring.thymeleaf.encoding | UTF-8 |

## Perfiles de ejecución

| Perfil | Base de datos | Propósito |
|---|---|---|
| Predeterminado | jdbc:h2:mem:rompestres | Desarrollo y pruebas |
| local | jdbc:h2:file:./data/rompestres | Implementación persistente |

## Configuración del administrador

| Variable de entorno | Descripción |
|---|---|
| ROMPESTRES_ADMIN_EMAIL | Correo del administrador inicial |
| ROMPESTRES_ADMIN_PASSWORD | Contraseña del administrador inicial |

Las contraseñas se almacenan mediante BCrypt.
Las credenciales no deben publicarse en GitHub.

## Ejecución persistente

```powershell
java -jar target\RompEstres-0.0.1-SNAPSHOT.jar --spring.profiles.active=local
```

El perfil local limita el acceso al servidor a la
dirección 127.0.0.1.

La aplicación se encuentra disponible en:

http://localhost:8080

## Almacenamiento de datos

La base de datos se almacena en:

data/rompestres.mv.db

Este archivo conserva las cuentas, paquetes, salas,
horarios y reservaciones después de reiniciar el sistema.

La carpeta data y los archivos de H2 se excluyen del
control de versiones mediante .gitignore.

## Respaldo

Detener la aplicación antes de realizar una copia
de la carpeta data.

Conservar los respaldos en una ubicación segura.

## Configuración del puerto

Para cambiar el puerto durante la ejecución:

```powershell
$env:SERVER_PORT = "8081"
```

## Seguridad

Spring Security controla los permisos de acceso.

Las rutas administrativas están restringidas a los
usuarios autorizados.

Los clientes que intenten acceder a estas rutas
reciben una pantalla personalizada de acceso denegado
con código HTTP 403.

## Integración continua

GitHub Actions utiliza el perfil predeterminado
para ejecutar las pruebas sin afectar los datos
persistentes de una instalación local.

[Regresar al inicio](../README.md)
