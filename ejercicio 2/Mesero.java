public class Mesero {

     private String nombre;
    private String codigo;
    private int mesasAtendidas;

    public Mesero(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.mesasAtendidas = 0;
    }

    public void atenderMesa() {
        mesasAtendidas++;
    }

    public String getNombre() { return nombre; }
    public String getCodigo() { return codigo; }
    public int getMesasAtendidas() { return mesasAtendidas; }
    
}
