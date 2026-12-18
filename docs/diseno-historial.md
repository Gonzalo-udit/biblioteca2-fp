# Diseño v1.2 — Historial de préstamos

## Objetivo
Ahora mismo, cuando alguien devuelve un libro, el programa borra el nombre del prestatario
y ya no hay forma de saber quién lo tuvo. Lo que queremos es guardar un historial con cada
préstamo y cada devolución (qué libro, quién y en qué fechas) para poder consultarlo después.

## Requisitos
- Cada vez que se presta un libro correctamente se guarda un registro en el historial.
- Cuando se devuelve el libro, se completa ese registro con el día en que se devolvió.
- Si un préstamo se rechaza (el libro no existe o ya está prestado) no se guarda nada.
- Nueva opción en el menú: **7. Ver historial**, que enseña todo el historial o solo el de un ID.

## Modelo: record `Prestamo`
Hemos decidido usar un `record`, igual que `Libro`, porque solo sirve para guardar datos.

| Campo | Tipo | Qué guarda |
|---|---|---|
| `idLibro` | `int` | El ID del libro que se ha prestado. |
| `titulo` | `String` | El título del libro (se guarda para poder leerlo aunque el libro se borre). |
| `persona` | `String` | La persona que se lo ha llevado. |
| `fechaPrestamo` | `LocalDate` | El día del préstamo. |
| `fechaDevuelto` | `LocalDate` | El día en que se devolvió de verdad. Si todavía no se ha devuelto vale `null`. |

**Ojo, no hay que confundir dos fechas:**
- `Libro.fechaDevolucion` (de la v1.1) es el **plazo**, es decir, hasta cuándo se puede tener el libro.
- `Prestamo.fechaDevuelto` es el día en que el libro se **devolvió realmente**.

Por ejemplo, Ana puede tener de plazo hasta el 15/01 y devolverlo el 20/01.

## Archivos afectados
| Archivo | Qué cambia |
|---|---|
| `Prestamo.java` | Archivo nuevo con el record. |
| `Biblioteca.java` | Una lista `historial`; `prestar` y `devolver` apuntan en ella; nuevos métodos `historial()` e `historial(int idLibro)`. |
| `Main.java` | Nueva opción 7 en el menú. |

## Cuándo se escribe en el historial
| Qué pasa | Qué se hace en el historial |
|---|---|
| Se presta un libro | Se añade un registro con `fechaPrestamo` = hoy y `fechaDevuelto` vacío (pendiente). |
| Se devuelve el libro | Se busca el último registro pendiente de ese libro y se le pone `fechaDevuelto` = hoy. |
| El préstamo se rechaza | No se apunta nada. |
| Se elimina el libro | El historial **no se borra**. Como guarda el título, se sigue entendiendo. |

Los registros se van añadiendo al final de la lista, así que el historial sale siempre
en **orden cronológico** (del más antiguo al más nuevo).

Como en la v1.1, `prestar` y `devolver` tienen una versión que recibe la fecha de hoy
como parámetro. Así en las pruebas podemos usar fechas fijas y no dependen del día real.

## Cómo se consulta (opción 7)
El programa pide un ID. Si lo dejas vacío enseña todo el historial; si escribes un ID,
solo los préstamos de ese libro. Ejemplo:

    Libro 1 | Don Quijote de la Mancha | Ana  | 03/05/2027 | 10/05/2027
    Libro 1 | Don Quijote de la Mancha | Luis | 12/05/2027 | (pendiente)

Si no hay nada que enseñar, sale «Historial vacío.».
