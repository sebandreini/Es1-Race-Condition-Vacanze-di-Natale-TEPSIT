package andreini_package;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner tastiera = new Scanner(System.in);

        System.out.print("Inserisci il numero di thread (M): ");
        int M = tastiera.nextInt();

        System.out.print("Inserisci il valore N: ");
        int N = tastiera.nextInt();

        Contatore contatore = new Contatore();

        Thread[] poolThread = new Thread[M];
        ThreadContatore[] arrayLavoratori = new ThreadContatore[M];

        for (int i = 0; i < M; i++) {
            ThreadContatore lavoratore = new ThreadContatore(contatore, N);
            arrayLavoratori[i] = lavoratore;

            Thread t = new Thread(lavoratore);
            poolThread[i] = t;
            t.start();
        }

        for (int i = 0; i < M; i++) {
            try {
                poolThread[i].join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrotto: " + e.getMessage());
            }
        }

        int sommaIncrementi = 0;
        System.out.println("\n--- Risultati dei thread ---");
        for (int i = 0; i < M; i++) {
            int inc = arrayLavoratori[i].getNumeroIncrementiCasuali();
            sommaIncrementi += inc;
            System.out.println("Thread " + i + " ha incrementato " + inc + " volte.");
        }

        System.out.println("\nSomma totale degli incrementi attesi: " + sommaIncrementi);
        System.out.println("Valore finale del contatore: " + contatore.getValore());

        tastiera.close();
    }
}
