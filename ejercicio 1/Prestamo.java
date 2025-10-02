import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Prestamo {

      private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;

    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public double calcularMulta() {
        long dias = ChronoUnit.DAYS.between(fechaPrestamo, LocalDate.now());
        if (dias > 15) {
            return (dias - 15) * 2000;
        }
        return 0;
    }

    
}
