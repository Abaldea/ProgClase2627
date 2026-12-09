# Programación 1º DAM / 1º DAW · Curso 2026-2027

Ejemplos y ejercicios trabajados en clase en el módulo de **Programación (0485)**
del IES Gregorio Prieto (Valdepeñas).

Este repositorio crece a lo largo del curso: después de cada clase se sube
el código que hemos hecho juntos.

> **Importante:** este código es para repasar lo visto en clase, no para copiarlo.
> Antes de mirar una solución, intenta hacer el ejercicio por tu cuenta.
> En los exámenes y en las defensas orales tendrás que explicar tu propio código.

## Requisitos

- JDK 25 o superior
- IntelliJ IDEA (Community o Ultimate)

## Cómo descargarlo en IntelliJ

1. *File → New → Project from Version Control*
2. Pega la URL del repositorio: `https://github.com/Abaldea/ProgClase2627.git`
3. Pulsa **Clone**. IntelliJ detecta el proyecto Maven y carga todas las unidades.

Para recibir el código nuevo de cada clase: *Git → Pull* (o `Ctrl+T`).

## Estructura

Cada unidad es un módulo de Maven. Dentro de cada módulo, los paquetes siguen
la numeración de los apartados de los apuntes.

```
ProgClase2627/
├── pom.xml
├── u2/   Estructuras de control
├── u3/   Clases y objetos
└── ...
```

Para ejecutar un ejemplo, abre la clase (se suele llamar Principal) que tiene el método `main` y pulsa
el triángulo verde que aparece a su izquierda.

## Contenido

| Unidad | Apartado | Paquete | Contenido |
|---|---|---|---|
| U3 | 6 | `s06_repaso_objetos` | Repaso de objetos sin `static`: atributos, constructores, `this(...)`, modificadores, getters/setters y `toString()` |

## Licencia

Este código se distribuye bajo la licencia **GNU GPL v3.0 o posterior**.
Puedes usarlo, modificarlo y compartirlo; si distribuyes una versión modificada,
debe publicarse también bajo la GPL y con su código fuente.
Consulta el fichero `LICENSE`.