import java.util.Random;

public class Filosof extends Thread {
    private int num;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random random = new Random();

    public Filosof(int num) {
        super("Fil" + num);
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

    public void agafarForquilles() {
        boolean teDues = false;
        while (!teDues) {
            agafarForquillaEsquerra();
            if (agafarForquillaDreta()) {
                teDues = true;
                System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNum()
                        + ") dret(" + forquillaDreta.getNum() + ") i gana:" + gana);
            } else {
                synchronized (forquillaEsquerra) {
                    forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                    forquillaEsquerra.notifyAll();
                }
                try {
                    Thread.sleep(500 + random.nextInt(501));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void agafarForquillaEsquerra() {
        System.out.println(getName() + " intenta agafar forquilla esquerra");
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                try {
                    forquillaEsquerra.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            forquillaEsquerra.setPropietari(num);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(num);
                return true;
            }
            System.out.println(getName() + " espera forquilla dreta en mans de:" + forquillaDreta.getPropietari());
            return false;
        }
    }

    public void dixarForquilles() {
        synchronized (forquillaDreta) {
            forquillaDreta.setPropietari(Forquilla.LLIURE);
            forquillaDreta.notifyAll();
        }
        synchronized (forquillaEsquerra) {
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaEsquerra.notifyAll();
        }
    }

    public void menjar() {
        System.out.println(getName() + " menja");
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " ha acabat de menjar");
    }

    public void pensar() {
        System.out.println(getName() + " pensant");
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        while (true) {
            agafarForquilles();
            menjar();
            dixarForquilles();
            pensar();
        }
    }
}
