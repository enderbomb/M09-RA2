
import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private List<Assistent> llistaAssistents = new ArrayList<>();
    private int placesDisponibles;

    public Esdeveniment(int numMaximPlaces) {
        this.placesDisponibles = numMaximPlaces;
    }

    public synchronized void ferReserva(Assistent assistent) throws InterruptedException {
        if (llistaAssistents.contains(assistent)) {
            return;
        }
        while (placesDisponibles <= 0) {
            wait();
        }
        llistaAssistents.add(assistent);
        placesDisponibles--;
        System.out.printf("%s ha fet una reserva. Places disponibles: %d%n", assistent.getName(), placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent assistent) {
        boolean reservaCancelada = llistaAssistents.remove(assistent);
        if (reservaCancelada) {
            placesDisponibles++;
            System.out.printf("%s ha cancel·lat una reserva. Places disponibles: %d%n", assistent.getName(), placesDisponibles);
            notifyAll();
        } else {
            System.out.printf("%s no ha pogut cancel·lar una reserva inexistent. Places disponibles: %d%n", assistent.getName(), placesDisponibles);
        }
    }
}
