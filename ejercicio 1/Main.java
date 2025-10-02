public class Main {
       public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Libro libro1 = new Libro("Cien años de soledad", "García Márquez", "12345", 500);
        Libro libro2 = new Libro("El Principito", "Saint-Exupéry", "67890", 120);

        Usuario usuario = new Usuario("Juan Pérez", "1001");

        // Préstamo 1
        if (biblioteca.realizarPrestamo(usuario, libro1)) {
            System.out.println(usuario.getNombre() + " prestó el libro: " + libro1.getTitulo());
        }

        // Préstamo 2
        if (biblioteca.realizarPrestamo(usuario, libro2)) {
            System.out.println(usuario.getNombre() + " prestó el libro: " + libro2.getTitulo());
        }

        // multa
        Prestamo prestamo = usuario.getPrestamos().get(0);
        try {
            var field = Prestamo.class.getDeclaredField("fechaPrestamo");
            field.setAccessible(true);
            field.set(prestamo, java.time.LocalDate.now().minusDays(20));
        } catch (Exception e) {
            e.printStackTrace();
        }

        double multa = biblioteca.registrarDevolucion(usuario, libro1);
        System.out.println("Multa por devolución: $" + multa);
    }
    
}
