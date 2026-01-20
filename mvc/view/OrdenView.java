package mvc.view;

import iterator.OrdenIterator;
import prototype.Bebida;
import mvc.model.Orden;

public class OrdenView {
    public void mostrarOrden(Orden orden) {
        System.out.println("\nCliente: " + orden.getCliente());
        orden.mostrarEstado();
        OrdenIterator it = orden.crearIterator();
        while (it.hasNext()) {
            Bebida b = it.next();
            b.mostrar();
        }
    }
}
