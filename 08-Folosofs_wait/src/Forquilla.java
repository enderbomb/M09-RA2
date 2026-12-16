public class Forquilla {
    private int num;
    public static final int LLIURE = -1;
    private int propietari = LLIURE;

    public Forquilla(int num) {
        this.num = num;
    }

    public synchronized int getPropietari() {
        return propietari;
    }

    public synchronized void setPropietari(int propietari) {
        this.propietari = propietari;
    }

    public int getNum() {
        return num;
    }
}
