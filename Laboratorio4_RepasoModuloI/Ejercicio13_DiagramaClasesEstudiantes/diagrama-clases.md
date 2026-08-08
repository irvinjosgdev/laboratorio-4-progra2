# Ejercicio 13: Diagrama de clases - Sistema de estudiantes

Objetivo: modelar las clases `Persona`, `Estudiante` y `Curso`, y la
relacion entre ellas.

## Notacion textual

```
Persona
--------------------------------
- nombre: String
- edad: int
- correo: String
--------------------------------
+ Persona(nombre: String, edad: int, correo: String)
+ getNombre(): String
+ getEdad(): int
+ getCorreo(): String
+ mostrarDatos(): void

Estudiante  (hereda de Persona)
--------------------------------
- carnet: String
- cursosInscritos: List<Curso>
--------------------------------
+ Estudiante(nombre: String, edad: int, correo: String, carnet: String)
+ getCarnet(): String
+ inscribirCurso(curso: Curso): void
+ mostrarCursos(): void

Curso
--------------------------------
- codigo: String
- nombreCurso: String
- creditos: int
--------------------------------
+ Curso(codigo: String, nombreCurso: String, creditos: int)
+ getCodigo(): String
+ getNombreCurso(): String
+ getCreditos(): int
```

## Relaciones

- **Herencia**: `Estudiante` extiende de `Persona` (un estudiante es una
  persona con datos adicionales de carnet y cursos).
- **Asociacion**: `Estudiante` "0..*" -- "0..*" `Curso` (un estudiante
  puede inscribirse en varios cursos y un curso puede tener varios
  estudiantes inscritos).

## Diagrama (Mermaid)

```mermaid
classDiagram
    class Persona {
        -String nombre
        -int edad
        -String correo
        +getNombre() String
        +getEdad() int
        +getCorreo() String
        +mostrarDatos() void
    }

    class Estudiante {
        -String carnet
        -List~Curso~ cursosInscritos
        +getCarnet() String
        +inscribirCurso(curso Curso) void
        +mostrarCursos() void
    }

    class Curso {
        -String codigo
        -String nombreCurso
        -int creditos
        +getCodigo() String
        +getNombreCurso() String
        +getCreditos() int
    }

    Persona <|-- Estudiante
    Estudiante "0..*" -- "0..*" Curso : se inscribe en
```

Nota: el docente puede pedir tambien la version dibujada en una
herramienta como draw.io o StarUML; este archivo es el respaldo en el
repositorio.
