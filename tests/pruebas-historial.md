# Pruebas v1.2 — Historial de préstamos (#12)

Las pruebas automáticas están en `tests/BibliotecaTest.java`. Usamos fechas fijas
(préstamo el 01/01/2027) para que no dependan del día en que se ejecutan.

| ID | Caso | Esperado | Obtenido | Resultado |
|---|---|---|---|---|
| H01 | Prestar un libro a Ana | 1 registro en el historial, pendiente | 1 registro, pendiente | PASS |
| H02 | Devolver el libro el 06/01/2027 | El registro tiene fecha de devolución 06/01/2027 | 06/01/2027 | PASS |
| H03 | Volver a prestar el libro a Luis | 2 registros de ese libro, el segundo es de Luis | 2 registros, el segundo de Luis | PASS |
| H04 | Intentar prestar el libro ya prestado a Eva | Se rechaza y el historial sigue con 2 registros | Rechazado, 2 registros | PASS |
| H05 | Devolver y eliminar el libro | El historial se conserva con el título «Libro X» | Se conserva con el título | PASS |

El historial sale en orden cronológico (el préstamo de Ana va antes que el de Luis).

Resultado global: 20 pruebas superadas (10 de v1.0 + 5 de v1.1 + 5 de v1.2).
Evidencia: `tests/evidencia-v1.2.txt`.
