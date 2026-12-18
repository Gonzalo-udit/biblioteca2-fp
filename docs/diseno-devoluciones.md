# Diseño v1.1 — Control de devoluciones

## Objetivo
Al prestar un libro se calcula una fecha de devolución y se puede consultar
qué préstamos están vencidos, para que la biblioteca pueda reclamarlos.

## Requisitos
- Plazo de préstamo: **14 días** desde el día del préstamo.
- Formato de fecha: **dd/MM/yyyy** (por ejemplo, 15/01/2027).
- Al prestar, el libro guarda como fecha de devolución *hoy + 14 días*.
- El listado (opción 1) muestra la fecha de devolución de los libros prestados.
- Nueva opción **6. Ver préstamos vencidos**: muestra solo los préstamos vencidos.
- Al devolver un libro, su fecha de devolución se borra.

### Definición de «vencido»
Un préstamo está vencido cuando la fecha de hoy es **posterior** a la fecha de devolución.

| Prestado | Devolver antes del | Día consultado | ¿Vencido? |
|---|---|---|---|
| 01/01/2027 | 15/01/2027 | 15/01/2027 | No (último día) |
| 01/01/2027 | 15/01/2027 | 16/01/2027 | Sí |

## Archivos afectados
| Archivo | Cambio |
|---|---|
| `Libro.java` | Nuevo campo `fechaDevolucion` (`LocalDate`). |
| `Biblioteca.java` | `prestar` calcula la fecha, `devolver` la borra y nuevo método `listarVencidos(LocalDate hoy)`. |
| `Main.java` | El listado muestra la fecha y nueva opción 6 del menú. |