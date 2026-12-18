# Pruebas de Biblioteca-FP

Ejecutar las pruebas automatizadas indicadas en el README principal. No requieren dependencias adicionales.

## Casos manuales iniciales

| ID | Acción | Resultado esperado |
|---|---|---|
| T01 | Arrancar y listar | Dos libros disponibles de ejemplo. |
| T02 | Añadir libro con título y autor | Nuevo libro con ID único. |
| T03 | Prestar libro disponible | Figura el nombre del prestatario. |
| T04 | Intentar volver a prestar ese libro | Operación rechazada. |
| T05 | Intentar eliminar libro prestado | Operación rechazada. |
| T06 | Devolver libro | Disponible de nuevo. |
| T07 | Eliminar libro disponible | Desaparece del catálogo. |
| T08 | Introducir ID inexistente o texto en lugar del ID | Mensaje de error; el programa continúa. |
| T09 | Introducir título vacío | Alta rechazada. |
| T10 | Salir y reiniciar | Se restaura el catálogo inicial (no hay persistencia). |
| T11 | Prestar un libro y listar | Muestra «devolver antes del» con la fecha de hoy + 14 días. |
| T12 | Opción 6 sin préstamos pasados de fecha | «No hay préstamos vencidos.» |
| T13 | Devolver el libro y listar | Disponible, sin fecha de devolución. |
| T14 | Prestar y devolver un libro y usar la opción 7 | Sale el préstamo con la fecha de préstamo y la de devolución. |
| T15 | Opción 7 con un ID sin préstamos | «Historial vacío.» |

Para cada nueva Milestone, añadir casos de prueba y registrar resultados esperados, obtenidos y PASS/FAIL.
