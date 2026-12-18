package biblioteca;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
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

    // Guarda el catálogo en un archivo de texto (v1.3)
    public void guardar(Path archivo) throws IOException {
        // Si la carpeta (por ejemplo data/) no existe, la creo
        if (archivo.getParent() != null) Files.createDirectories(archivo.getParent());
        List<String> lineas = new ArrayList<>();
        lineas.add("siguienteId=" + siguienteId);
        for (Libro l : libros.values()) {
            // Si el libro está disponible, prestatario y fecha se quedan vacíos
            String persona = l.disponible() ? "" : l.prestatario();
            String fecha = l.disponible() ? "" : l.fechaDevolucion().format(FORMATO);
            lineas.add(l.id() + ";" + l.titulo() + ";" + l.autor() + ";" + persona + ";" + fecha);
        }
        Files.write(archivo, lineas, StandardCharsets.UTF_8);
    }

    // Carga el catálogo desde el archivo. Devuelve false si el archivo no existe.
    public boolean cargar(Path archivo) throws IOException {
        if (!Files.exists(archivo)) return false;
        List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
        if (lineas.isEmpty() || !lineas.get(0).startsWith("siguienteId=")) {
            throw new IOException("Falta la línea siguienteId.");
        }
        int nuevoSiguiente = Integer.parseInt(lineas.get(0).substring("siguienteId=".length()));
        // Primero leo todo en un mapa aparte, para no dejar el catálogo a medias si hay un error
        Map<Integer, Libro> cargados = new LinkedHashMap<>();
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";", -1);
            if (c.length != 5) throw new IOException("Línea " + (i + 1) + " incorrecta.");
            int id = Integer.parseInt(c[0]);
            String persona = c[3].isEmpty() ? null : c[3];
            LocalDate fecha = c[4].isEmpty() ? null : LocalDate.parse(c[4], FORMATO);
            cargados.put(id, new Libro(id, validar(c[1]), validar(c[2]), persona, fecha));
        }
        // Si todo ha ido bien, ahora sí lo paso al catálogo
        libros.clear();
        libros.putAll(cargados);
        siguienteId = nuevoSiguiente;
        return true;
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        // El ; separa los campos en el archivo, así que no se puede usar (v1.3)
        if (texto.contains(";")) {
            throw new IllegalArgumentException("El texto no puede contener ';'.");
        }
        return texto.strip();
    }
}
