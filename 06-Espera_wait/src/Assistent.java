
import java.util.Random;

public class Assistent extends Thread {
    private final Random random = new Random();
    private final Esdeveniment esdeveniment;

    public Assistent(String name, Esdeveniment esdeveniment) {
        super(name);
        this.esdeveniment = esdeveniment;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                boolean reserva = random.nextBoolean();
                if (reserva) {
                    esdeveniment.ferReserva(this);
                } else {
                    esdeveniment.cancelaReserva(this);
                }
                int t = random.nextInt(1001);
                Thread.sleep(t);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            esdeveniment.cancelaReserva(this);
        }
    }
}
