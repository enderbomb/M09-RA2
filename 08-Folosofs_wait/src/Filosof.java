import java.util.Random;

public class Filosof extends Thread {
    private int num;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random random = new Random();

    public Filosof(String name, int num) {
        super(name);
        this.num = num;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void menjar() {
        System.out.println("Filòsof: " + getName() + " menja");
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        while (true) {
            boolean haMenjat = false;
            while (!haMenjat) {
                if (!forquillaEsquerra.isEnUs()) {
                    forquillaEsquerra.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNum());
                    if (!forquillaDreta.isEnUs()) {
                        forquillaDreta.setEnUs(true);
                        System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNum());
                        menjar();
                        forquillaDreta.setEnUs(false);
                        forquillaEsquerra.setEnUs(false);
                        haMenjat = true;
                        gana = 0;
                    } else {
                        forquillaEsquerra.setEnUs(false);
                        System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNum() + ") i espera (dreta ocupada)");
                    }
                }
                if (!haMenjat) {
                    gana++;
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                    try {
                        Thread.sleep(500 + random.nextInt(501));
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            pensar();
        }
    }
}
