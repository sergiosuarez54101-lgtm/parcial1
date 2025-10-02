public class Plato {
    private String nombre;
    private double precio;
    private String categoria;
    private int tiempoPreparacion;

    public Plato(String nombre, double precio, String categoria, int tiempoPreparacion) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.tiempoPreparacion = tiempoPreparacion;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getCategoria() { return categoria; }
    public int getTiempoPreparacion() { return tiempoPreparacion; }
}   