package biblioteca;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import java.time.LocalDate;

/** Interfaz de consola. */
public class Main {
    // Archivo donde se guarda el catálogo (v1.3)
    private static final Path ARCHIVO = Path.of("data", "biblioteca.txt");

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        try {
            // Si no hay archivo, uso los libros de ejemplo como antes
            if (!biblioteca.cargar(ARCHIVO)) cargarEjemplos(biblioteca);
        } catch (IOException | RuntimeException ex) {
            // Archivo roto: aviso y sigo con el catálogo inicial
            System.out.println("No se pudo leer " + ARCHIVO + ": " + ex.getMessage() + " Se usa el catálogo inicial.");
            biblioteca = new Biblioteca();
            cargarEjemplos(biblioteca);
        }
        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Biblioteca-FP v1.3 ===");
                System.out.println("1. Listar libros\n2. Añadir libro\n3. Prestar libro\n4. Devolver libro\n5. Eliminar libro\n6. Ver préstamos vencidos\n7. Ver historial\n0. Guardar y salir");
                System.out.print("Opción: ");
                if (!entrada.hasNextLine()) return;
                String opcion = entrada.nextLine().strip();
                try {
                    switch (opcion) {
                        case "1" -> {
                            if (biblioteca.listar().isEmpty()) System.out.println("Catálogo vacío.");
                            for (Libro libro : biblioteca.listar()) {
                                String estado = libro.disponible() ? "Disponible" : "Prestado a " + libro.prestatario() + " (devolver antes del " + libro.fechaDevolucion().format(Biblioteca.FORMATO) + ")";
                                System.out.printf("%d | %s | %s | %s%n", libro.id(), libro.titulo(), libro.autor(), estado);
                            }
                        }
                        case "2" -> {
                            String titulo = leer(entrada, "Título: ");
                            String autor = leer(entrada, "Autor: ");
                            Libro libro = biblioteca.agregar(titulo, autor);
                            System.out.println("Libro añadido. ID: " + libro.id());
                        }
                        case "3" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            String persona = leer(entrada, "Nombre del prestatario: ");
                            System.out.println(biblioteca.prestar(id, persona) ? "Préstamo registrado." : "Libro inexistente o no disponible.");
                        }
                        case "4" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.devolver(id) ? "Devolución registrada." : "Libro inexistente o no prestado.");
                        }
                        case "5" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.eliminar(id) ? "Libro eliminado." : "Libro inexistente o prestado.");
                        }
                        case "6" -> {
                            var vencidos = biblioteca.listarVencidos(LocalDate.now());
                            if (vencidos.isEmpty()) System.out.println("No hay préstamos vencidos.");
                            for (Libro libro : vencidos) {
                                System.out.printf("%d | %s | %s | vencía el %s%n", libro.id(), libro.titulo(),
                                libro.prestatario(), libro.fechaDevolucion().format(Biblioteca.FORMATO));
                            }
                        }
                        case "7" -> {
                            // Si se deja vacío se enseña todo el historial
                            String texto = leer(entrada, "ID del libro (vacío = todos): ").strip();
                            var registros = texto.isEmpty() ? biblioteca.historial() : biblioteca.historial(Integer.parseInt(texto));
                            if (registros.isEmpty()) System.out.println("Historial vacío.");
                            for (Prestamo p : registros) {
                                String devuelto = p.pendiente() ? "(pendiente)" : p.fechaDevuelto().format(Biblioteca.FORMATO);
                                System.out.printf("Libro %d | %s | %s | %s | %s%n", p.idLibro(), p.titulo(), p.persona(),
                                        p.fechaPrestamo().format(Biblioteca.FORMATO), devuelto);
                            }
                        }
                        case "0" -> {
                            try {
                                biblioteca.guardar(ARCHIVO);
                                System.out.println("Catálogo guardado en " + ARCHIVO + ".");
                            } catch (IOException ex) {
                                System.out.println("No se pudo guardar: " + ex.getMessage());
                            }
                            System.out.println("Hasta pronto.");
                            return;
                        }
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Entrada no válida: " + ex.getMessage());
                } catch (java.util.NoSuchElementException ex) {
                    return;
                }
            }
        }
    }

    private static void cargarEjemplos(Biblioteca biblioteca) {
        biblioteca.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");
    }

    private static String leer(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine();
    }
}
