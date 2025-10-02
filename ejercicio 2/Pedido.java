import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;
public class Pedido {

    private int numeroMesa;
    private List<Plato> listaPlatos;
    private LocalTime horaPedido;
    private Mesero mesero;

    public Pedido(int numeroMesa, Mesero mesero) {
        this.numeroMesa = numeroMesa;
        this.mesero = mesero;
        this.listaPlatos = new ArrayList<>();
        this.horaPedido = LocalTime.now();
        mesero.atenderMesa();
    }

    public void agregarPlato(Plato p) {
        listaPlatos.add(p);
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (Plato p : listaPlatos) {
            subtotal += p.getPrecio();
        }
        return subtotal;
    }

    public double calcularDescuento() {
        double subtotal = calcularSubtotal();
        return (subtotal > 50000) ? subtotal * 0.10 : 0;
    }

    public double calcularIVA() {
        double subtotal = calcularSubtotal();
        double descuento = calcularDescuento();
        return (subtotal - descuento) * 0.19;
    }

    public double calcularTotal() {
        double subtotal = calcularSubtotal();
        double descuento = calcularDescuento();
        double iva = calcularIVA();
        return subtotal - descuento + iva;
    }

    public int tiempoEstimado() {
        int totalTiempo = 0;
        for (Plato p : listaPlatos) {
            totalTiempo += p.getTiempoPreparacion();
        }
        return totalTiempo;
    }
    
}
