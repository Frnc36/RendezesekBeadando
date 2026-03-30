package main;

import java.util.Arrays;
import java.util.Random;

public class beadando {

    //Színek
    static final String RESET = "\u001B[0m";
    static final String ZOLD = "\u001B[32m";
    static final String CIAN = "\u001B[36m";
    static final String PIROS = "\u001B[31m";
    static final String LILA = "\u001B[35m";
    //static final String KEK = "\u001B[34m";

    //Világos színek
//    static final String V_KEK = "\u001B[94m";
//    static final String V_LILA = "\u001B[95m"; 
    //Háttérszínek
    static final String H_PIROS = "\u001B[41m";
    static final String H_CIAN = "\u001b[46m";
    static final String H_KEK = "\u001b[44m";

    //Stílusok
//    static final String DOLT = "\u001b[3m";
//    static final String ALAHUZAS = "\u001b[4m";
    static Random RND = new Random();
    static int[] parosTomb = new int[5];
    static int[] paratlanTomb = new int[5];

    public static void main(String[] args) {

        TombFeltolt(parosTomb, true);
        //TombKiir("Páros", parosTomb);

        TombFeltolt(paratlanTomb, false);
        //TombKiir("Páratlan", paratlanTomb);

        System.out.println(ZOLD + "===RENDEZÉS ===");

        int[] osszeFuzottTomb = TombOsszeFuzes(parosTomb, paratlanTomb);
        TombKiir("Eredeti (összefűzött)", osszeFuzottTomb);

        BubbleRendezes(osszeFuzottTomb);
        System.out.println(ZOLD + "=== VÉGEREDMÉNY ===");
        TombKiir("Rendezett", osszeFuzottTomb);

    }//main

    private static void BubbleRendezes(int[] tomb) {
        for (int i = 0; i < tomb.length - 1; i++) {
            System.out.println(LILA + (i + 1) + ". kör" + RESET);
            for (int j = 0; j < tomb.length - 1 - i; j++) {
                System.out.println("Összehasonlítás: " + PIROS + tomb[j] + RESET + " és " + CIAN + tomb[j + 1] + RESET);
                if (tomb[j] > tomb[j + 1]) {
                    System.out.print("    " + H_KEK + "Csere:" + RESET + " " + tomb[j] + " <-> " + tomb[j + 1]);
                    int temp = tomb[j];
                    tomb[j] = tomb[j + 1];
                    tomb[j + 1] = temp;
                    System.out.println(" -> " + tomb[j] + " " + tomb[j + 1] + " követi");
                } else {
                    System.out.println("    " + H_KEK + "Nem kell csere" + RESET);
                }
                System.out.print("    Jelenlegi állapot: ");
                JelenlegiTomb(tomb, j, j + 1);
                System.out.println();
            }
            System.out.print("  " + (i + 1));
            TombKiir(". kör vége: ", tomb);;
            System.out.println("");
        }
        System.out.println("Végig értünk a listán\n");
    }

    private static void JelenlegiTomb(int[] tomb, int index1, int index2) {
        for (int i = 0; i < tomb.length; i++) {
            if (i == index1 || i == index2) {
                System.out.print(H_PIROS + "[" + tomb[i] + "]" + RESET + " ");
            } else {
                System.out.print(tomb[i] + " ");
            }

        }
    }

    private static int[] TombOsszeFuzes(int[] a, int[] b) {
        int[] c = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }
            k++;
        }
        while (i < a.length) {
            c[k] = a[i];
            i++;
            k++;
        }
        while (j < b.length) {
            c[k] = b[j];
            j++;
            k++;
        }
        return c;
    }

    private static void TombFeltolt(int[] tomb, boolean paros) {
        for (int i = 0; i < tomb.length; i++) {
            int j = RND.nextInt(1, 101);
            if (paros) {
                j = RND.nextInt(1, 51) * 2;
            } else {
                j = RND.nextInt(0, 50) * 2 + 1;

            }
            tomb[i] = j;
        }
    }

    private static void TombKiir(String szoveg, int[] tomb) {
        System.out.print(szoveg + " tömb: ");
        for (int i = 0; i < tomb.length; i++) {
            if (i < tomb.length - 1) {
                System.out.print(tomb[i] + ", ");
            } else {
                System.out.print(tomb[i] + "\n");
            }
        }
    }

}//class
