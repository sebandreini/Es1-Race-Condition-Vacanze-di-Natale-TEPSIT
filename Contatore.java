package andreini_package;

public class Contatore {

    private int valore;

    public Contatore() {
        valore = 0;
    }

    public void next() {
        valore++;
    }

    public int getValore() {
        return valore;
    }
}
