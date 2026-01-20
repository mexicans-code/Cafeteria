package prototype;

public class Te extends Bebida {

    private String tipoTe;

    public Te(String nombre, double precio, String tipoTe) {
        super(nombre, precio);
        this.tipoTe = tipoTe;
    }

    @Override
    public Bebida clonar() {
        return new Te(this.nombre, this.precio, this.tipoTe);
    }

    public String getTipoTe() {
        return tipoTe;
    }

    public void setTipoTe(String tipoTe) {
        this.tipoTe = tipoTe;
    }

    @Override
    public String toString() {
        return "Te [nombre=" + nombre + ", precio=" + precio + ", tipoTe=" + tipoTe + "]";
    }
}
