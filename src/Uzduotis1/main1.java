package Uzduotis1;

import java.util.Scanner;

public class main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Kompiuterio kaina: ");
        int p = sc.nextInt();

        System.out.print("Sutaupyta suma: ");
        int s = sc.nextInt();

        System.out.print("Sutaupoma per savaite: ");
        int m = sc.nextInt();

        int k = 0;

        while (s < p) {
            s = s + m;
            k++;
        }

        System.out.println("Savaiciu skaicius: " + k);
    }
}
