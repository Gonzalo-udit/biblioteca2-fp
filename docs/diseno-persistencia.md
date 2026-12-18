# Diseño v1.3 — Persistencia de datos

## Objetivo
Hasta ahora todos los datos están en la memoria RAM, así que al cerrar el programa se pierde
todo (es lo que comprueba el caso T10). Lo que queremos es guardar el catálogo en un archivo
de texto al salir y volver a cargarlo al arrancar, sin usar base de datos ni librerías.

## Requisitos
- Al salir con la opción 0, el catálogo se guarda en `data/biblioteca.txt`.
- Al arrancar, si existe ese archivo, se cargan los libros que hay en él.
- Se guardan los libros con su prestatario y su fecha de devolución (la de la v1.1).
- Se guarda también el siguiente ID, para que al añadir libros nuevos no se repitan IDs.
- La carpeta `data/` ya está en el `.gitignore`, así que el archivo de datos no se sube a GitHub.

## Formato del archivo `data/biblioteca.txt`
Es un archivo de texto en UTF-8 (para que no se rompan las tildes ni la ñ).

- **Primera línea:** `siguienteId=N`, donde N es el ID que tendrá el próximo libro.
- **Después, una línea por libro** con 5 campos separados por `;`:

      id;titulo;autor;prestatario;fechaDevolucion

- Si el libro está disponible, los dos últimos campos se dejan vacíos.
- La fecha va en formato `dd/MM/yyyy`, igual que en el menú.

Ejemplo:

    siguienteId=4
    1;Don Quijote de la Mancha;Miguel de Cervantes;Ana;15/01/2027
    2;La metamorfosis;Franz Kafka;;
    3;Rayuela;Julio Cortázar;;

### Regla nueva: no se puede usar `;` en los textos
Como el `;` separa los campos, si un título tuviera un `;` el archivo se leería mal.
Por eso, a partir de esta versión, `validar` rechaza los títulos, autores y nombres
que contengan `;` (sale «Entrada no válida»).

## Lo que queda fuera de esta versión
El **historial de préstamos** (v1.2) **no se guarda** en el archivo. Al reiniciar el programa
el historial empieza vacío. Lo dejamos así para que esta versión sea sencilla; se podría
guardar más adelante en otro archivo (por ejemplo `data/historial.txt`).

## Archivos afectados
| Archivo | Qué cambia |
|---|---|
| `Biblioteca.java` | Nuevos métodos `guardar(Path)` y `cargar(Path)`; `validar` rechaza el `;`. |
| `Main.java` | Carga el archivo al arrancar y lo guarda al salir con 0. |
| `data/biblioteca.txt` | Archivo que se genera solo (no se sube a GitHub). |

## Cuándo se carga y cuándo se guarda
| Momento | Qué pasa |
|---|---|
| Arrancar el programa y **existe** `data/biblioteca.txt` | Se cargan los libros del archivo. |
| Arrancar y **no existe** el archivo (por ejemplo, la primera vez) | Se usan los dos libros de ejemplo, como antes. |
| Arrancar y el archivo **está roto** (corrupto) | Sale un mensaje de error y se usan los dos libros de ejemplo. El programa **no se cierra**. |
| Salir con la opción 0 | Se guarda el catálogo (si no existe la carpeta `data/`, se crea). |

Consideramos que el archivo está roto si: falta la línea `siguienteId`, alguna línea no tiene
5 campos, un ID o una fecha no se pueden leer, o un título/autor está vacío.

Para no dejar el catálogo a medias, primero se lee todo el archivo en un mapa aparte y,
solo si todo está bien, se pasa al catálogo de verdad.

**Ojo:** si se cierra el programa de otra forma (por ejemplo con Ctrl+C), no se guarda.

## Cambio en el caso T10
- **Antes (v1.0):** «Salir y reiniciar → se restaura el catálogo inicial (no hay persistencia)».
- **Ahora (v1.3):** «Salir con 0 y reiniciar → se conservan los libros, los préstamos y sus fechas».

## Cómo se prueba
Las pruebas usan **archivos temporales** (`Files.createTempFile`), que se crean y se borran
solos, así no tocan nuestro `data/biblioteca.txt` de verdad.
