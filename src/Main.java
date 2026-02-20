import concierto.Concierto;
import concierto.Usuario;

public class Main {
    public static void main(String[] args) {
        Concierto concierto = new Concierto();
        Usuario usuario = new Usuario();

        try {
            concierto.calcularPrecioMedio();
        } catch (exceptions.CeroEntradasException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            concierto.setActivo(false);
            usuario.comprarEntrada(concierto);
        } catch (exceptions.ConciertoInactivoException |
                 exceptions.ConciertoYaAsistidoException |
                 exceptions.AforoCompletoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            concierto.setActivo(true);
            for (int i = 0; i < 6; i++) usuario.comprarEntrada(concierto);
        } catch (exceptions.ConciertoInactivoException |
                 exceptions.ConciertoYaAsistidoException |
                 exceptions.AforoCompletoException e) {
            System.out.println("¡Error de aforo!: " + e.getMessage());
        }

        Concierto otroConcierto = new Concierto();
        try {
            usuario.valorar(otroConcierto, 8);
        } catch (exceptions.ConciertoNoAsistidoException | exceptions.ValoracionIncorrecta e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            usuario.valorar(concierto, 15);
        } catch (exceptions.ConciertoNoAsistidoException | exceptions.ValoracionIncorrecta e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}