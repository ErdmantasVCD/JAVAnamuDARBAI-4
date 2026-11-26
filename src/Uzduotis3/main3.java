package Uzduotis3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class main3 {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner sc = new Scanner(new File("duomenys.txt"));

        int n = sc.nextInt();
        int neigiamos = 0;
        int i = 0;

        while (i < n) {
            int temperatura = sc.nextInt();

            if (temperatura < 0) {
                neigiamos++;
            }

            i++;
        }

        if (neigiamos == 0) {
            System.out.println("No negative temperatures recorded");
        } else {
            System.out.println("Neigiamu temperaturu: " + neigiamos);
        }

        sc.close();
    }
}
