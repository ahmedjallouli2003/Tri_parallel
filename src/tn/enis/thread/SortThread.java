package tn.enis.thread;

public class SortThread extends Thread {
    int d;
    int f;

    public SortThread(int d, int f) {
        this.d = d;
        this.f = f;
    }

    @Override
    public void run() {
        // tri d'une partie du tableau
        int aux;
        for (int i = 0; i < f; i++) {
            for (int j = i + 1; j < f; j++) {
                if (Principale.tab[j] < Principale.tab[i]) {
                    aux = Principale.tab[i];
                    Principale.tab[i] = Principale.tab[j];
                    Principale.tab[j] = aux;
                }
            }
        }
    }
}
