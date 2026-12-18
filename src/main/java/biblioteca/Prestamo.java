package biblioteca;

import java.time.LocalDate;

/** Registro de un préstamo del historial (v1.2). */
public record Prestamo(int idLibro, String titulo, String persona, LocalDate fechaPrestamo, LocalDate fechaDevuelto) {
    // Si todavía no se ha devuelto, fechaDevuelto es null
    public boolean pendiente() {
        return fechaDevuelto == null;
    }
}
