package biblioteca;

import java.time.LocalDate;


public record Libro(int id, String titulo, String autor, String prestatario, LocalDate fechaDevolucion) {
    public boolean disponible() {
        return prestatario == null;
    }
}
