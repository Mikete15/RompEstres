# Resultados de pruebas - Fase IV

## Fecha de validación

1 y 2 de diciembre de 2026.

## Pruebas automatizadas

Se ejecutaron siete pruebas automatizadas mediante Maven.

- Pruebas ejecutadas: 7.
- Fallos: 0.
- Errores: 0.
- Pruebas omitidas: 0.
- Resultado: BUILD SUCCESS.

## Pruebas funcionales

| ID | Prueba | Resultado |
|---|---|---|
| PF-01 | Ejecución desde el JAR | Exitoso |
| PF-02 | Registro de cliente | Exitoso |
| PF-03 | Inicio de sesión | Exitoso |
| PF-04 | Consulta de paquetes | Exitoso |
| PF-05 | Consulta de disponibilidad | Exitoso |
| PF-06 | Creación de reservación | Exitoso |
| PF-07 | Reprogramación | Exitoso |
| PF-08 | Cancelación | Exitoso |
| PF-09 | Acceso administrativo | Exitoso |
| PF-10 | Creación de paquetes | Exitoso |
| PF-11 | Creación de salas y horarios | Exitoso |
| PF-12 | Restricción de acceso administrativo | Exitoso |
| PF-13 | Persistencia después de reiniciar | Exitoso |

## Validaciones adicionales

- Liberación de horarios después de cancelar.
- Conservación del folio al reprogramar.
- Edición del precio de un paquete.
- Actualización del estado de paquetes.
- Restricción de cupos superiores a la capacidad.
- Conservación de cuatro salas y 253 horarios.
- Conservación del historial de reservaciones.
- Pantalla personalizada de acceso denegado 403.

## Conclusión

Las pruebas realizadas permitieron comprobar el
funcionamiento de los procesos principales del
prototipo académico.

La implementación del perfil local permitió conservar
los datos después de reiniciar la aplicación.

Los resultados corresponden a las pruebas ejecutadas
durante la validación del prototipo y no representan
una certificación completa de seguridad o rendimiento.

## Integración continua

[Consultar GitHub Actions](https://github.com/Mikete15/RompEstres/actions)

[Regresar al inicio](../README.md)
