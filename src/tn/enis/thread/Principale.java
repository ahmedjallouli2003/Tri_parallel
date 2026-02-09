package tn.enis.thread;

import java.util.Scanner;

public class Principale {
    static int n = 6;
    static int[] tab = new int[n];
    int Milieu = n / 2;

    void saisi() {
        Scanner Sc = new Scanner(System.in);
        for (int i = 0; i < n; i++) {
            tab[i] = Sc.nextInt();
        }
    }

    void fusion() {
        int i = 0;
        int j = Milieu;
        int k = 0;
        int [] W =new int [n];
        while (i < Milieu && j < n) {
            if (tab[i] < tab[j]) {
                W[k] = tab[i];
                i++;
                k++;
                if(i==Milieu){
                    for(int p=j;p<n;p++){
                        W[k]=tab[p];
                        k++;
                    }
                }
            }else{
                W[k] = tab[j];
                j++;
                k++;
                if(j==n){
                    for(int p=1;p<Milieu;p++){
                        W[k]=tab[p];
                        k++;
                    }
                }
            }
        }
        tab = W;
    }

    void affiche() {
        for (int i = 0; i < n; i++) {
            System.out.println(tab[i]);
        }
    }

    public static void main(String[] args) {
        Principale m = new Principale();
        m.saisi();
        SortThread t1 = new SortThread(0,m.Milieu);
        SortThread t2 = new SortThread(m.Milieu,m.n);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        m.affiche();
        System.out.println("fusion");
        m.fusion();
        m.affiche();
    }
}