package concierto;

import exceptions.AforoCompletoException;
import exceptions.CeroEntradasException;
import java.util.ArrayList;
import java.util.List;

public class Concierto {
    private List<Entrada> entradas = new ArrayList<>();
    private boolean activo = true;
    private int aforoMaximo = 5;

    public Concierto(int aforoMaximo) {
        this.aforoMaximo = aforoMaximo;
    }

    public Concierto() {
        this.aforoMaximo = 5;
    }

    public void addEntrada(Entrada e) throws AforoCompletoException {
        if (entradas.size() >= aforoMaximo) throw new AforoCompletoException("Aforo completo");
        entradas.add(e);
    }

    public void venderEntrada(Entrada.Tipo tipo) throws AforoCompletoException {
        if (!hayEntradasDisponibles()) throw new AforoCompletoException("Aforo completo");
        addEntrada(new Entrada(50, tipo));
    }

    public double calcularPrecioMedio() throws CeroEntradasException {
        if (entradas.isEmpty()) throw new CeroEntradasException("No se han vendido entradas.");
        double total = 0;
        for (Entrada e : entradas) total += e.getPrecioTotal();
        return total / entradas.size();
    }


    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    public boolean hayEntradasDisponibles() { return entradas.size() < aforoMaximo; }
}