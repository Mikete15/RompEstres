# Configuración del sistema

## Archivo de configuración

La configuración principal se encuentra en:

src/main/resources/application.properties

## Parámetros de configuración

| Propiedad | Valor actual |
|---|---|
| spring.application.name | RompEstres |
| server.port | 8080 |
| spring.datasource.url | jdbc:h2:mem:rompestres |
| spring.datasource.driver-class-name | org.h2.Driver |
| spring.datasource.username | sa |
| spring.jpa.hibernate.ddl-auto | update |
| spring.jpa.show-sql | false |
| spring.jpa.open-in-view | false |
| spring.h2.console.enabled | false |
| spring.thymeleaf.cache | false |
| spring.thymeleaf.encoding | UTF-8 |

## Configuración del administrador

| Variable de entorno | Descripción |
|---|---|
| ROMPESTRES_ADMIN_EMAIL | Correo del administrador inicial |
| ROMPESTRES_ADMIN_PASSWORD | Contraseña del administrador inicial |

La contraseña se almacena utilizando BCrypt.

Las credenciales no deben incluirse en el código fuente,
en los commits ni en la documentación pública.

## Configuración del puerto

El puerto predeterminado es 8080.

Para utilizar otro puerto durante una ejecución,
se puede definir una variable de entorno:

```powershell
$env:SERVER_PORT = "8081"
```

En ese caso, la aplicación estará disponible en:

http://localhost:8081

## Configuración de la base de datos

H2 funciona de manera integrada en la aplicación.

La configuración actual utiliza almacenamiento en memoria,
por lo que los datos se reinician al detener el servidor.

El almacenamiento persistente local se contempla como
una mejora para la entrega final.

## Seguridad y permisos

Spring Security controla el acceso a las rutas del sistema.

| Ruta | Acceso |
|---|---|
| / | Público |
| /login | Público |
| /registro | Público |
| /dashboard | Usuarios autenticados |
| /cliente/** | Cliente |
| /personal/** | Personal o administrador |
| /admin/** | Administrador |

## Integración continua

El archivo .github/workflows/ci.yml define la compilación,
las pruebas automatizadas y la generación de artefactos.

El workflow utiliza Java 21, Maven y un entorno Ubuntu
proporcionado por GitHub Actions.

[Regresar al inicio](../README.md)
