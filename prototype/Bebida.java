package prototype;

public abstract class Bebida implements Cloneable {
    protected String nombre;
    protected double precio;

    public Bebida(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public abstract void mostrar();

    public Bebida clonar() {
        try {
            return (Bebida) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}
