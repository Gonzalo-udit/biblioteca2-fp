package biblioteca;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    public static final int DIAS_PRESTAMO = 14;
    public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    // Historial de préstamos y devoluciones (v1.2)
    private final List<Prestamo> historial = new ArrayList<>();
    private int siguienteId = 1;

    public Libro agregar(String titulo, String autor) {
        Libro libro = new Libro(siguienteId, validar(titulo), validar(autor), null, null);
        libros.put(siguienteId++, libro);
        return libro;
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }
    
    //Sobrecarga de "prestar"
    public boolean prestar(int id, String persona) {
        return prestar(id, persona, LocalDate.now());
    }

    public boolean prestar(int id, String persona, LocalDate hoy) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        String nombre = validar(persona);
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), nombre, hoy.plusDays(DIAS_PRESTAMO)));
        // Apunto el préstamo en el historial (todavía sin fecha de devolución)
        historial.add(new Prestamo(id, libro.titulo(), nombre, hoy, null));
        return true;
    }

    //Sobrecarga de "devolver"
    public boolean devolver(int id) {
        return devolver(id, LocalDate.now());
    }

    public boolean devolver(int id, LocalDate hoy) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), null, null));
        // Busco desde el final el último préstamo pendiente de este libro y lo completo
        for (int i = historial.size() - 1; i >= 0; i--) {
            Prestamo p = historial.get(i);
            if (p.idLibro() == id && p.pendiente()) {
                historial.set(i, new Prestamo(p.idLibro(), p.titulo(), p.persona(), p.fechaPrestamo(), hoy));
                break;
            }
        }
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;

    }


    public List<Libro> listarVencidos(LocalDate hoy) {
        List<Libro> vencidos = new ArrayList<>();
        for (Libro libro : libros.values()) {
            if (!libro.disponible() && hoy.isAfter(libro.fechaDevolucion())) vencidos.add(libro);
        }
        return vencidos;
    }

    // Devuelve una copia de todo el historial
    public List<Prestamo> historial() {
        return new ArrayList<>(historial);
    }

    // Devuelve solo los préstamos de un libro
    public List<Prestamo> historial(int idLibro) {
        List<Prestamo> resultado = new ArrayList<>();
        for (Prestamo p : historial) {
            if (p.idLibro() == idLibro) resultado.add(p);
        }
        return resultado;
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}
