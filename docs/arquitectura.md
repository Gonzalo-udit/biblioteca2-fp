# Arquitectura de Biblioteca-FP

El programa está dividido en cuatro clases para separar interfaz, datos y lógica de negocio.

| Clase | Responsabilidad |
|---|---|
| `Main` | Leer opciones y mostrar resultados por consola. |
| `Libro` | Representar el ID, título, autor, prestatario y fecha de devolución mediante un record. |
| `Prestamo` | Representar un registro del historial (libro, persona, fecha de préstamo y de devolución) mediante un record. |
| `Biblioteca` | Mantener el catálogo y gestionar las operaciones de alta, préstamo, devolución y baja. |

`Main` llama a los métodos de `Biblioteca`; esta clase utiliza un `LinkedHashMap<Integer, Libro>` para almacenar los libros y conservar el orden de inserción. Un libro está disponible cuando `prestatario` es `null`. Al prestar o devolver, se crea un nuevo record con el estado actualizado. El ID es secuencial y no se reutiliza durante una ejecución. Desde la v1.2, `Biblioteca` guarda además una lista de `Prestamo` con el historial de préstamos y devoluciones.

Desde la v1.3, `Biblioteca` puede guardar el catálogo en `data/biblioteca.txt` (`guardar`) y volver a leerlo (`cargar`); `Main` lo carga al arrancar y lo guarda al salir. El historial de préstamos sigue estando solo en RAM. Esta versión no implementa búsquedas ni categorías. Son posibilidades de mejora, no requisitos obligatorios: cada alumno debe imaginar tres mejoras propias para el Reto 1.2.
