package Uzduotis4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class main4 {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner sc = new Scanner(new File("duomenys.txt"));

        int n = sc.nextInt();
        int ankstesnis = sc.nextInt();
        int kiekis = 0;
        int i = 1;

        while (i < n) {
            int skaicius = sc.nextInt();

            if (skaicius < ankstesnis) {
                kiekis++;
            }

            ankstesnis = skaicius;
            i++;
        }

        System.out.println("Mazesniu skaiciu: " + kiekis);

        sc.close();
    }
}
