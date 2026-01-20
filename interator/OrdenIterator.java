package iterator;

import java.util.Iterator;
import java.util.List;
import prototype.Bebida;

public class OrdenIterator implements Iterator<Bebida> {
    private int posicion = 0;
    private List<Bebida> bebidas;

    public OrdenIterator(List<Bebida> bebidas) {
        this.bebidas = bebidas;
    }

    @Override
    public boolean hasNext() {
        return posicion < bebidas.size();
    }

    @Override
    public Bebida next() {
        return bebidas.get(posicion++);
    }
}
