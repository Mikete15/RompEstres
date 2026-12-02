# Instalación y despliegue

## 1. Preparación del ambiente de desarrollo

Instalar los siguientes componentes:

- JDK 21.
- Git.
- IntelliJ IDEA.
- Navegador web.

Verificar las instalaciones:

```powershell
java -version
javac -version
git --version
```

El proyecto incluye Maven Wrapper, por lo que no
es obligatorio instalar Maven por separado.

## 2. Descargar el código fuente

```powershell
git clone https://github.com/Mikete15/RompEstres.git
cd RompEstres
```

Abrir la carpeta del proyecto desde IntelliJ IDEA,
seleccionar Java 21 como SDK y permitir la descarga
de las dependencias de Maven.

## 3. Configurar el administrador

Antes de iniciar la aplicación, definir las variables
de entorno desde PowerShell:

```powershell
$env:ROMPESTRES_ADMIN_EMAIL = "admin@example.com"
$env:ROMPESTRES_ADMIN_PASSWORD = Read-Host "Contrasena de administrador"
```

La contraseña debe tener al menos 12 caracteres y no
superar los 72 bytes en UTF-8.

Los valores deben ser definidos por el responsable
de la instalación. No deben publicarse en GitHub.

## 4. Ejecutar desde el ambiente de desarrollo

```powershell
.\mvnw.cmd spring-boot:run
```

Abrir en el navegador:

http://localhost:8080

Para detener el servidor, utilizar Ctrl+C.

## 5. Pruebas automatizadas

```powershell
.\mvnw.cmd clean test
```

Comprobar que no existan fallos ni errores y que
Maven indique BUILD SUCCESS.

GitHub Actions también ejecuta las pruebas de forma
automática mediante el workflow ci.yml.

## 6. Pruebas manuales

| ID | Operación | Resultado esperado |
|---|---|---|
| PM-01 | Registrar un cliente | Cuenta creada |
| PM-02 | Iniciar sesión | Acceso al panel |
| PM-03 | Ingresar contraseña incorrecta | Acceso rechazado |
| PM-04 | Consultar paquetes | Catálogo visible |
| PM-05 | Consultar disponibilidad | Horarios disponibles |
| PM-06 | Crear reservación | Folio generado |
| PM-07 | Consultar reservaciones | Datos visibles |
| PM-08 | Reprogramar una reservación | Horario actualizado |
| PM-09 | Cancelar una reservación | Estado cancelado |
| PM-10 | Administrar paquetes | Cambios registrados |
| PM-11 | Administrar salas y horarios | Cambios registrados |
| PM-12 | Acceder como cliente a una ruta administrativa | Acceso denegado |

Los resultados esperados deben comprobarse durante
la validación funcional del producto.

## 7. Generar el JAR ejecutable

```powershell
.\mvnw.cmd clean verify
Get-ChildItem target -Filter *.jar
```

El archivo generado se encuentra en la carpeta target.

## 8. Implementación local

Descargar el JAR desde la sección Releases cuando
la versión final se encuentre publicada:

https://github.com/Mikete15/RompEstres/releases

Instalar Java 21, configurar las variables de entorno
del administrador y ejecutar el JAR desde su carpeta:

```powershell
$jar = Get-ChildItem -Filter *.jar | Select-Object -First 1
java -jar $jar.FullName --spring.profiles.active=local
```

Abrir http://localhost:8080 desde el navegador.

La aplicación incluye su propio servidor web y no
requiere instalar Tomcat por separado.

## 9. Solución de problemas

| Problema | Solución |
|---|---|
| Java no reconocido | Revisar instalación y PATH |
| Puerto 8080 ocupado | Detener el proceso o cambiar el puerto |
| Error de dependencias | Revisar conexión a Internet |
| No existe cuenta administrativa | Revisar variables de entorno |
| El JAR no inicia | Verificar Java 21 y revisar la consola |

[Regresar al inicio](../README.md)
