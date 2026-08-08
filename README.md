# Laboratorio IV: Repaso del Modulo I - Programacion 2

Repositorio del laboratorio de repaso para el primer parcial. Cubre
Programacion Orientada a Objetos (herencia, encapsulamiento, polimorfismo
y abstraccion), manejo de excepciones, arreglos y estructuras de control
en Java, con evidencia del uso de Git y GitHub durante todo el proceso de
desarrollo.

## Estructura del repositorio

```
LABORATORIO 4/
├── .gitignore
├── README.md
└── Laboratorio4_RepasoModuloI/
    ├── Ejercicio01_SistemaAnimales/
    │   └── SistemaAnimales.java
    ├── Ejercicio02_SistemaVehiculos/
    │   └── SistemaVehiculos.java
    ├── ...
    └── Ejercicio16_SistemaProductos/
        └── SistemaProductos.java
```

Cada ejercicio vive en su propia carpeta, numerada con dos digitos
(`Ejercicio01` a `Ejercicio16`), y contiene un archivo `.java`
independiente y ejecutable por si mismo (o un archivo `.md` para los
ejercicios de diseno).

## Como compilar y ejecutar un ejercicio

Desde Git Bash, ubicado en la carpeta del ejercicio deseado:

```bash
cd "Laboratorio4_RepasoModuloI/EjercicioNN_NombreDelEjercicio"
javac NombreDeLaClase.java
java NombreDeLaClase
```

El nombre de la clase publica siempre coincide con el nombre del archivo
`.java` de esa carpeta.

## Requisitos del codigo

- Sin paquetes (`package`): cada ejercicio compila de forma independiente
  con `javac`.
- Sintaxis clasica de Java: clases, metodos, `for`, `while`, `switch`,
  `ArrayList` (sin streams, lambdas ni records).
- Sin tildes ni caracteres especiales en las salidas de consola
  (`System.out.println`) ni en los comentarios del codigo, para que se
  vean correctamente en la consola de Windows.
- Cuando un ejercicio requiere clases auxiliares (por ejemplo, una clase
  abstracta y sus subclases), estas se encuentran en el mismo archivo,
  declaradas despues de la clase publica que contiene `main`.

## Contenido del laboratorio

### Bloque 1 - Sistemas con herencia y polimorfismo (Ejercicios 1-4)

Cuatro mini-sistemas con clase base (abstracta cuando aplica) y clases
derivadas: `Animal` (Perro, Gato), `Vehiculo` (Carro, Moto), `Pago`
(PagoTarjeta, PagoEfectivo) y `Material` (Libro, Revista).

### Bloque 2 - Manejo de excepciones (Ejercicios 5-7)

Validacion de edad, division segura entre cero y lectura de numeros con
manejo de `InputMismatchException`.

### Bloque 3 - Arreglos, condicionales y menu (Ejercicios 8-12)

Promedio de notas, mayor de tres numeros, estadisticas basicas sobre un
arreglo, clasificacion de edad por rangos y un menu con `switch`.

### Bloque 4 - Diagramas UML (Ejercicios 13-14)

Diagrama de clases del sistema de estudiantes (`Persona`, `Estudiante`,
`Curso`) y diagrama de secuencia de la consulta de informacion de un
estudiante.

### Bloque 5 - POO avanzada (Ejercicios 15-16)

Sistema de empleados (`Empleado` abstracta, `EmpleadoTiempoCompleto`,
`EmpleadoPorHoras`) y sistema de productos (`Producto` base,
`ProductoFisico`, `ProductoDigital`).

## Control de versiones

El historial de commits evidencia el desarrollo incremental del
laboratorio (configuracion inicial y cada bloque de ejercicios), con
mensajes de commit descriptivos siguiendo el formato convencional
(`feat`, `chore`, etc.).
