# Ejercicio 14: Diagrama de secuencia - Consulta de informacion de un estudiante

Objetivo: describir la interaccion cuando un usuario consulta la
informacion de un estudiante.

## Participantes

- **Usuario**: actor que realiza la consulta.
- **InterfazConsulta**: pantalla o formulario donde se ingresa el
  carnet del estudiante.
- **SistemaGestionEstudiantes**: controlador que coordina la consulta.
- **RepositorioEstudiantes**: encargado de buscar el estudiante.
- **Estudiante**: objeto con los datos solicitados.

## Secuencia de mensajes

1. Usuario ingresa el carnet del estudiante en InterfazConsulta.
2. InterfazConsulta envia la solicitud `consultarEstudiante(carnet)` a
   SistemaGestionEstudiantes.
3. SistemaGestionEstudiantes invoca
   `buscarPorCarnet(carnet)` en RepositorioEstudiantes.
4. RepositorioEstudiantes busca y retorna el objeto Estudiante (o
   `null` si no existe).
5. SistemaGestionEstudiantes invoca `mostrarDatos()` sobre el objeto
   Estudiante encontrado.
6. Estudiante retorna sus datos (nombre, edad, correo, carnet, cursos)
   a SistemaGestionEstudiantes.
7. SistemaGestionEstudiantes envia los datos a InterfazConsulta.
8. InterfazConsulta muestra la informacion al Usuario.

### Flujo alterno: estudiante no encontrado

4a. RepositorioEstudiantes retorna `null`.
5a. SistemaGestionEstudiantes indica a InterfazConsulta que no se
    encontro al estudiante.
6a. InterfazConsulta muestra el mensaje "Estudiante no encontrado" al
    Usuario.

## Diagrama (Mermaid)

```mermaid
sequenceDiagram
    actor Usuario
    participant Interfaz as InterfazConsulta
    participant Sistema as SistemaGestionEstudiantes
    participant Repositorio as RepositorioEstudiantes
    participant Estudiante

    Usuario->>Interfaz: 1. Ingresa carnet del estudiante
    Interfaz->>Sistema: 2. consultarEstudiante(carnet)
    Sistema->>Repositorio: 3. buscarPorCarnet(carnet)
    Repositorio-->>Sistema: 4. Estudiante encontrado (o null)
    Sistema->>Estudiante: 5. mostrarDatos()
    Estudiante-->>Sistema: 6. Datos del estudiante
    Sistema-->>Interfaz: 7. Envia datos
    Interfaz-->>Usuario: 8. Muestra informacion
```

Nota: el docente puede pedir tambien la version dibujada en una
herramienta como draw.io o StarUML; este archivo es el respaldo en el
repositorio.
