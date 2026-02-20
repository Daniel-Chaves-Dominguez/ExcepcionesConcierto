package concierto;

public class Entrada {
    public enum Tipo { GRADA, VIP }

    private double precioBase;
    private Tipo tipo;

    public Entrada(double precioBase, Tipo tipo) {
        this.precioBase = precioBase;
        this.tipo = tipo;
    }

    public Tipo getTipo() { return tipo; }
    public double getPrecioBase() { return precioBase; }

    public double getPrecioTotal() {
        if (tipo == Tipo.VIP) return precioBase * 2;
        return precioBase;
    }
}