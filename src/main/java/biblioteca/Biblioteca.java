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
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), validar(persona), hoy.plusDays(DIAS_PRESTAMO)));
        return true;
    }

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), null, null));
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

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}
