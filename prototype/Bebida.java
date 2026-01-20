package prototype;

public abstract class Bebida implements Cloneable {

    protected String nombre;
    protected double precio;

    public Bebida(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public abstract Bebida clonar(); // Nos sirve para crear una copia exacta del objeto

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Bebida [nombre=" + nombre + ", precio=" + precio + "]";
    }

}
