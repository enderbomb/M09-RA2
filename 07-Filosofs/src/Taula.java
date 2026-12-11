import java.util.ArrayList;
import java.util.List;

public class Taula {
    public List<Filosof> comensals = new ArrayList<>();
    public List<Forquilla> forquilles = new ArrayList<>();

    public Taula(int numFilosofs) {
        for (int i = 0; i < numFilosofs; i++) {
            forquilles.add(new Forquilla(i));
        }
        for (int i = 0; i < numFilosofs; i++) {
            Filosof f = new Filosof("fil" + i);
            f.setForquillaEsquerra(forquilles.get(i));
            f.setForquillaDreta(forquilles.get((i + 1) % numFilosofs));
            comensals.add(f);
        }
    }

    public void showTaula() {
        for (Filosof f : comensals) {
            System.out.println("Comensal:" + f.getName() + " esq:" + f.getForquillaEsquerra().getNum()
                    + " dret:" + f.getForquillaDreta().getNum());
        }
        System.out.println("-----------------------------");
    }

    public void cridarATaula() {
        for (Filosof f : comensals) {
            f.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }
}
