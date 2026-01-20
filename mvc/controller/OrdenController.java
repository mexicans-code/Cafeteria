package mvc.controller;

import mvc.model.Orden;
import mvc.view.OrdenView;
import state.*;

public class OrdenController {
    private Orden orden;
    private OrdenView vista;

    public OrdenController(Orden orden, OrdenView vista) {
        this.orden = orden;
        this.vista = vista;
    }

    public void cambiarEstado(EstadoOrden estado) {
        orden.setEstado(estado);
    }

    public void mostrar() {
        vista.mostrarOrden(orden);
    }
}
