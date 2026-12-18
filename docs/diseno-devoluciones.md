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

## Cómo se prueba sin esperar días reales
Los métodos reciben la fecha de hoy como parámetro:
- `prestar(id, persona, hoy)` calcula la fecha de devolución a partir de `hoy`.
- `listarVencidos(hoy)` compara con la fecha que se le pasa.

Así, las pruebas usan fechas fijas (por ejemplo, `LocalDate.of(2027, 1, 1)`) y no
dependen de la fecha real del ordenador. El método `prestar(id, persona)` de siempre
se mantiene y usa la fecha real (`LocalDate.now()`), para no romper las pruebas existentes.

### Casos previstos
| Caso | Resultado esperado |
|---|---|
| Prestar el 01/01/2027 | Fecha de devolución 15/01/2027 |
| Consultar el 15/01/2027 | No vencido |
| Consultar el 16/01/2027 | Vencido |
| Devolver el libro | La fecha se borra |
| Ningún préstamo pasado de fecha | Lista de vencidos vacía |