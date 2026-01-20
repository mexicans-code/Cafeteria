package mvc.model;

import java.util.ArrayList;
import java.util.List;
import iterator.OrdenIterator;
import prototype.Bebida;
import state.*;

public class Orden {
    private String cliente;
    private List<Bebida> bebidas = new ArrayList<>();
    private EstadoOrden estado = new NoPagado();

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }

    public void agregarBebida(Bebida b) {
        bebidas.add(b);
    }

    public OrdenIterator crearIterator() {
        return new OrdenIterator(bebidas);
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }

    public void mostrarEstado() {
        estado.mostrarEstado();
    }
}
