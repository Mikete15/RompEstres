# Guía de contribución

## 1. Objetivo

Establecer un proceso organizado para contribuir al
desarrollo y mantenimiento de RompEstrés, utilizando
las herramientas integradas de GitHub.

## 2. Requisitos previos

- Cuenta de GitHub.
- Git.
- Java 21.
- IntelliJ IDEA o un editor compatible.
- Conocimientos básicos de Java y Maven.

## 3. Consultar las actividades

Antes de realizar modificaciones, consultar los Issues
y el tablero de GitHub Projects.

Identificar el requerimiento correspondiente y revisar
su descripción, prioridad y criterios de aceptación.

## 4. Clonar el repositorio

```powershell
git clone https://github.com/Mikete15/RompEstres.git
cd RompEstres
```

Los colaboradores sin permisos de escritura deberán
crear un fork del repositorio y clonar su propia copia.

## 5. Crear una rama de trabajo

```powershell
git switch develop
git pull --ff-only origin develop
git switch -c feature/nombre-mejora
```

## 6. Convención de ramas

| Rama | Propósito |
|---|---|
| master | Versiones estables |
| develop | Integración de cambios |
| feature/* | Nuevas funcionalidades |
| fix/* | Corrección de errores |
| docs/* | Cambios de documentación |

## 7. Implementar y verificar cambios

Realizar las modificaciones correspondientes al Issue.

Mantener la estructura por capas, utilizar nombres
descriptivos y evitar publicar información confidencial.

Ejecutar las pruebas:

```powershell
.\mvnw.cmd clean verify
```

## 8. Registrar los cambios

```powershell
git status
git add .
git commit -m "Descripcion de la mejora implementada"
git push -u origin feature/nombre-mejora
```

Los mensajes de commit deben ser claros y describir
el propósito de las modificaciones realizadas.

## 9. Crear un Pull Request

1. Ingresar al repositorio en GitHub.
2. Seleccionar Pull requests.
3. Presionar New pull request.
4. Seleccionar develop como rama base.
5. Seleccionar la rama de trabajo como comparación.
6. Escribir un título y descripción.
7. Referenciar el Issue correspondiente.
8. Crear el Pull Request.

## 10. Validación e integración

GitHub Actions ejecutará automáticamente la compilación
y las pruebas del proyecto.

El colaborador deberá esperar los resultados de las
validaciones y la revisión correspondiente.

Si existen errores, deberá corregirlos antes del merge.

El responsable del repositorio integrará los cambios
cuando las validaciones sean satisfactorias.

Las versiones estables se integrarán posteriormente
desde develop hacia master.

## 11. Control de versiones

Se utiliza el esquema de versionado semántico:

- MAJOR: cambios incompatibles importantes.
- MINOR: nuevas funcionalidades compatibles.
- PATCH: corrección de errores compatibles.

Las versiones se distribuyen mediante GitHub Releases.

## 12. Buenas prácticas

- Mantener los Issues actualizados.
- Evitar modificaciones ajenas al requerimiento.
- Ejecutar las pruebas antes de integrar cambios.
- No publicar contraseñas ni datos personales.
- Actualizar la documentación cuando sea necesario.
- Registrar únicamente actividades realmente realizadas.

[Regresar al inicio](README.md)
