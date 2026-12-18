import biblioteca.Biblioteca;
import biblioteca.Libro;
import java.time.LocalDate;

public class BibliotecaTest {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A");
        Libro c = b.agregar("Libro B", "Autor B");
        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");
        boolean invalido = false;
        try { b.agregar(" ", "Autor"); } catch (IllegalArgumentException ex) { invalido = true; }
        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");

        // v1.1 — Control de devoluciones (#3)
        Biblioteca d = new Biblioteca();
        Libro q = d.agregar("Libro Q", "Autor Q");
        LocalDate dia = LocalDate.of(2027, 1, 1);
        comprobar(d.prestar(q.id(), "Ana", dia) && d.listar().get(0).fechaDevolucion().equals(LocalDate.of(2027, 1, 15)), "Fecha de devolución = hoy + 14");
        comprobar(d.listarVencidos(dia.plusDays(14)).isEmpty(), "No vencido el último día");
        comprobar(d.listarVencidos(dia.plusDays(15)).size() == 1, "Vencido al día siguiente");
        comprobar(d.devolver(q.id()) && d.listar().get(0).fechaDevolucion() == null, "Devolver borra la fecha");
        comprobar(d.listarVencidos(dia.plusDays(30)).isEmpty(), "Sin préstamos vencidos");

        // v1.2 — Historial de préstamos (#12)
        Biblioteca h = new Biblioteca();
        Libro x = h.agregar("Libro X", "Autor X");
        h.prestar(x.id(), "Ana", dia);
        comprobar(h.historial().size() == 1 && h.historial().get(0).pendiente(), "Préstamo registrado");
        h.devolver(x.id(), dia.plusDays(5));
        comprobar(dia.plusDays(5).equals(h.historial().get(0).fechaDevuelto()), "Devolución completa el registro");
        h.prestar(x.id(), "Luis", dia.plusDays(6));
        comprobar(h.historial(x.id()).size() == 2 && h.historial(x.id()).get(1).persona().equals("Luis"), "Dos préstamos en orden cronológico");
        comprobar(!h.prestar(x.id(), "Eva", dia.plusDays(7)) && h.historial().size() == 2, "Préstamo rechazado sin registro");
        h.devolver(x.id(), dia.plusDays(8));
        comprobar(h.eliminar(x.id()) && h.historial(x.id()).get(0).titulo().equals("Libro X"), "Historial de libro eliminado");

        System.out.println(pruebas + " pruebas superadas.");
    }
}
