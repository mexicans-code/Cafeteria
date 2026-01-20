package prototype;

public class Te extends Bebida {
    private String tipo;

    public Te(String nombre, double precio, String tipo) {
        super(nombre, precio);
        this.tipo = tipo;
    }

    @Override
    public void mostrar() {
        System.out.println("Té: " + nombre + " $" + precio + " (" + tipo + ")");
    }
}
