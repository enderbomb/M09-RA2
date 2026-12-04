import java.util.Random;

public class Soci extends Thread {
    private float aportacio;
    private int esperaMax;
    private Random random = new Random();
    private int maxAnys;
    private static Compte compte;

    public Soci() {
        aportacio = 10f;
        esperaMax = 100;
        maxAnys = 10;
        compte = Compte.getInstance();
    }

    public static Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        float currentSaldo = 0f;
        for (int i = 0; i < maxAnys*12; i++) {
            try {
                Thread.sleep(esperaMax);
                synchronized (compte) {
                    currentSaldo = compte.getSaldo();
                    if (i % 2 == 0) {
                        compte.setSaldo(currentSaldo + aportacio);
                    } else {
                        compte.setSaldo(currentSaldo - aportacio);
                    }
                }
            } catch (InterruptedException e) {
                e.getStackTrace();
            }
        }
    }

}