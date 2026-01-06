package andreini_package;

import java.util.Random;

public class ThreadContatore implements Runnable {

    private Contatore contatoreCondiviso;
    private int n;
    private int numeroIncrementiCasuali;

    public ThreadContatore(Contatore contatoreCondiviso, int n) {
        this.contatoreCondiviso = contatoreCondiviso;
        this.n = n;
        this.numeroIncrementiCasuali = 0;
    }

    @Override
    public void run() {
        Random generatore = new Random();

        int minimo = n / 2;
        int massimo = n;
        int intervallo = massimo - minimo + 1;

        numeroIncrementiCasuali = minimo + generatore.nextInt(intervallo);

        for (int i = 0; i < numeroIncrementiCasuali; i++) {
            contatoreCondiviso.next();
        }
    }

    public int getNumeroIncrementiCasuali() {
        return numeroIncrementiCasuali;
    }
}

