# Pruebas v1.1 — Control de devoluciones (#3)

Pruebas automáticas en `tests/BibliotecaTest.java`, con fecha fija de préstamo 01/01/2027
para no depender de la fecha real del equipo.

| ID | Caso | Esperado | Obtenido | Resultado |
|---|---|---|---|---|
| D01 | Prestar el 01/01/2027 | Fecha de devolución 15/01/2027 | 15/01/2027 | PASS |
| D02 | Consultar vencidos el 15/01/2027 (último día) | Ninguno | Ninguno | PASS |
| D03 | Consultar vencidos el 16/01/2027 | 1 vencido | 1 vencido | PASS |
| D04 | Devolver el libro | Fecha de devolución vacía | Vacía (null) | PASS |
| D05 | Consultar vencidos sin préstamos activos | Ninguno | Ninguno | PASS |

Resultado global: 15 pruebas superadas (10 de v1.0 + 5 de v1.1).
Evidencia: `tests/evidencia-v1.1.txt`.