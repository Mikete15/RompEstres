# Manual de administrador

## 1. Acceso administrativo

La cuenta administrativa inicial se configura mediante
las variables de entorno:

- ROMPESTRES_ADMIN_EMAIL
- ROMPESTRES_ADMIN_PASSWORD

Consultar la guía de instalación para configurar estas
variables antes de iniciar el servidor.

El administrador debe iniciar sesión desde:

http://localhost:8080/login

El sistema identificará su rol y mostrará las opciones
del panel administrativo.

## 2. Administración de paquetes

Desde el panel administrativo, ingresar a la sección
de gestión de paquetes.

Ruta:

http://localhost:8080/admin/paquetes

### Crear un paquete

1. Seleccionar la opción para agregar un paquete.
2. Introducir el nombre.
3. Introducir la descripción.
4. Establecer el precio en pesos mexicanos.
5. Definir la duración en minutos.
6. Establecer el máximo de participantes.
7. Indicar la cantidad de objetos.
8. Guardar el paquete.

### Editar un paquete

1. Localizar el paquete correspondiente.
2. Seleccionar la opción de edición.
3. Modificar los datos necesarios.
4. Guardar los cambios.

### Activar o desactivar paquetes

Utilizar el botón de estado correspondiente al paquete.

Los paquetes desactivados dejan de estar disponibles
para nuevas reservaciones.

## 3. Administración de salas

Ingresar a la sección de gestión de salas y horarios.

Ruta:

http://localhost:8080/admin/agenda

### Agregar una sala

1. Localizar la sección Agregar sala.
2. Introducir el nombre de la sala.
3. Establecer su capacidad.
4. Guardar la información.

### Modificar una sala

1. Localizar la sala registrada.
2. Modificar su nombre o capacidad.
3. Guardar los cambios.

El administrador también puede utilizar los controles
de estado para activar o desactivar salas, sujeto
a las validaciones del sistema.

## 4. Administración de horarios

### Crear un horario

1. Localizar la sección Crear nuevo horario.
2. Seleccionar una sala.
3. Seleccionar la fecha.
4. Establecer la hora de inicio.
5. Establecer la hora de finalización.
6. Definir el cupo máximo.
7. Guardar el horario.

### Consultar horarios

En la sección Horarios registrados se puede consultar
la agenda disponible y la ocupación de las salas.

### Activar o desactivar horarios

Utilizar los controles de estado de los horarios.

La modificación del estado se encuentra disponible
para horarios sin participantes reservados.

## 5. Seguridad

- Utilizar contraseñas seguras.
- No compartir credenciales administrativas.
- No publicar contraseñas en GitHub.
- Cerrar sesión después de administrar el sistema.
- Mantener actualizadas las dependencias del proyecto.
- Verificar los resultados de las pruebas automatizadas.

El acceso a las rutas administrativas está protegido
mediante Spring Security y el rol ADMINISTRADOR.

## 6. Mantenimiento técnico

Para ejecutar las pruebas desde el código fuente:

```powershell
.\mvnw.cmd clean test
```

Para generar una nueva compilación:

```powershell
.\mvnw.cmd clean verify
```

Consultar GitHub Actions para revisar los resultados
de integración continua.

Registrar los errores y mejoras mediante GitHub Issues.

## 7. Limitaciones actuales

Los módulos de inventario, asistencia, control de
sesiones, cobros y reportes se encuentran pendientes
de implementación.

Consultar el roadmap para conocer las mejoras futuras.

[Regresar al inicio](../README.md)
