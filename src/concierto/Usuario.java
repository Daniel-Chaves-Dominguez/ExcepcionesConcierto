package concierto;

import exceptions.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Usuario {
    private List<Concierto> conciertosAsistidos = new ArrayList<>();
    private Map<Concierto, Integer> valoraciones = new HashMap<>();

    public void comprarEntrada(Concierto c)
            throws ConciertoInactivoException, ConciertoYaAsistidoException, AforoCompletoException {

        if (!c.isActivo()) throw new ConciertoInactivoException("El concierto no está activo.");
        if (conciertosAsistidos.contains(c)) throw new ConciertoYaAsistidoException("Ya asististe.");
        if (!c.hayEntradasDisponibles()) throw new AforoCompletoException("Aforo completo.");

        conciertosAsistidos.add(c);
        c.venderEntrada(Entrada.Tipo.GRADA);
    }

    public void valorar(Concierto c, int valoracion)
            throws ConciertoNoAsistidoException, ValoracionIncorrecta {

        if (!conciertosAsistidos.contains(c)) throw new ConciertoNoAsistidoException("No asististe.");
        if (valoracion < 0 || valoracion > 10) throw new ValoracionIncorrecta("Valoración entre 0 y 10.");

        valoraciones.put(c, valoracion);
    }

    public Map<Concierto, Integer> getValoraciones() { return valoraciones; }

}