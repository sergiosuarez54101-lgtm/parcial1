import java.util.ArrayList;
import java.util.List;
public class Usuario {

    private String nombre;
    private String cedula;
    private List<Prestamo> librosPrestados;

    public Usuario(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.librosPrestados = new ArrayList<>();
    }

    public boolean puedePrestar() {
        return librosPrestados.size() < 3;
    }

    public void agregarPrestamo(Prestamo p) {
        librosPrestados.add(p);
    }

    public void removerPrestamo(Prestamo p) {
        librosPrestados.remove(p);
    }

    public List<Prestamo> getPrestamos() {
        return librosPrestados;
    }

    public String getNombre() {
        return nombre;
    }

    
}
