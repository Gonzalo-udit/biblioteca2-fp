# Pruebas v1.3 — Persistencia de datos (#15)

Las pruebas automáticas están en `tests/BibliotecaTest.java`. Usan un **archivo temporal**
(`Files.createTempFile`) para no tocar el `data/biblioteca.txt` de verdad.

| ID | Caso | Esperado | Obtenido | Resultado |
|---|---|---|---|---|
| P01 | Guardar 2 libros (uno prestado a Ana) y cargarlos en otra biblioteca | Salen los 2 libros, el segundo prestado a Ana con fecha 15/01/2027 | 2 libros, Ana, 15/01/2027 | PASS |
| P02 | Título con tildes y ñ («Cañón y año») | Se carga igual | «Cañón y año» | PASS |
| P03 | Añadir un libro después de cargar | Recibe el ID 3 (no repite) | ID 3 | PASS |
| P04 | Cargar un archivo que no existe | `cargar` devuelve false y no da error | false | PASS |
| P05 | Cargar un archivo con «basura» | Da error (archivo corrupto) | Error | PASS |

Además, probado a mano (casos T10, T16 y T17 de `tests/README.md`): al salir con 0 se crea
`data/biblioteca.txt` y al volver a abrir los libros siguen ahí.

Resultado global: 25 pruebas superadas (10 de v1.0 + 5 de v1.1 + 5 de v1.2 + 5 de v1.3).
Evidencia: `tests/evidencia-v1.3.txt`.
