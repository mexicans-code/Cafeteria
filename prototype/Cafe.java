package prototype;

public class Cafe extends Bebida {
    private boolean conLeche;

    public Cafe(String nombre, double precio, boolean conLeche) {
        super(nombre, precio);
        this.conLeche = conLeche;
    }

    @Override
    public void mostrar() {
        System.out.println("Café: " + nombre + " $" + precio +
                (conLeche ? " (con leche)" : " (sin leche)"));
    }
}
