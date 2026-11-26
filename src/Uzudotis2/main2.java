package Uzudotis2;

import java.util.Scanner;

public class main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int lyginiai = 0;
        int nelyginiai = 0;

        System.out.println("Iveskite skaicius (0 - pabaiga):");
        int skaicius = sc.nextInt();

        while (skaicius != 0) {
            if (skaicius % 2 == 0) {
                lyginiai++;
            } else {
                nelyginiai++;
            }

            skaicius = sc.nextInt();
        }

        System.out.println("Lyginiai: " + lyginiai);
        System.out.println("Nelyginiai: " + nelyginiai);
    }
}
