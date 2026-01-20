package prototype;

public class Cafe extends Bebida {

    private boolean conLeche;

    public Cafe(String nombre, double precio, boolean conLeche) {
        super(nombre, precio);
        this.conLeche = conLeche;
    }

    @Override
    public Bebida clonar() {
        return new Cafe(this.nombre, this.precio, this.conLeche);
    }

    public boolean isConLeche() {
        return conLeche;
    }

    public void setConLeche(boolean conLeche) {
        this.conLeche = conLeche;
    }

    @Override
    public String toString() {
        return "Cafe [nombre=" + nombre + ", precio=" + precio + ", conLeche=" + conLeche + "]";
    }
}
