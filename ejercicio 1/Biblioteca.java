public class Biblioteca {

      public boolean realizarPrestamo(Usuario u, Libro l) {
        if (l.isDisponible() && u.puedePrestar()) {
            l.prestar();
            Prestamo p = new Prestamo(u, l);
            u.agregarPrestamo(p);
            return true;
        }
        return false;
    }

    public double registrarDevolucion(Usuario u, Libro l) {
        Prestamo prestamoEncontrado = null;
        for (Prestamo p : u.getPrestamos()) {
            if (p.getLibro() == l) {
                prestamoEncontrado = p;
                break;
            }
        }
        if (prestamoEncontrado != null) {
            double multa = prestamoEncontrado.calcularMulta();
            l.devolver();
            u.removerPrestamo(prestamoEncontrado);
            return multa;
        }
        return 0;
    }
    
}
