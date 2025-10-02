public class Cuenta {
     private double subtotal;
    private double descuento;
    private double iva;
    private double total;

    public Cuenta(Pedido pedido) {
        this.subtotal = pedido.calcularSubtotal();
        this.descuento = pedido.calcularDescuento();
        this.iva = pedido.calcularIVA();
        this.total = pedido.calcularTotal();
    }

    public void mostrarCuenta() {
        System.out.println("===== CUENTA FINAL =====");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: $" + descuento);
        System.out.println("IVA (19%): $" + iva);
        System.out.println("TOTAL A PAGAR: $" + total);
    }
}
