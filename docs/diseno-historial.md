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
