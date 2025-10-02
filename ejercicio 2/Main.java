public class Main {

    public static void main(String[] args) {
        Mesero mesero1 = new Mesero("Carlos", "M001");

        Pedido pedido = new Pedido(5, mesero1);

        Plato plato1 = new Plato("Entrada - Ensalada", 15000, "Entrada", 10);
        Plato plato2 = new Plato("Plato Fuerte - Bandeja Paisa", 30000, "Plato fuerte", 25);
        Plato plato3 = new Plato("Postre - Flan", 12000, "Postre", 8);

        pedido.agregarPlato(plato1);
        pedido.agregarPlato(plato2);
        pedido.agregarPlato(plato3);

        System.out.println("Tiempo estimado de preparación: " + pedido.tiempoEstimado() + " minutos");

        Cuenta cuenta = new Cuenta(pedido);
        cuenta.mostrarCuenta();

        System.out.println("Mesas atendidas por " + mesero1.getNombre() + ": " + mesero1.getMesasAtendidas());
    }
    
}
