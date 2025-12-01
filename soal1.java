package Pertemuan8;

import java.util.Scanner;

class Faktorial {
    int hitung(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }
}

public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int n = input.nextInt();

        Faktorial f = new Faktorial();
        System.out.println("Faktorial = " + f.hitung(n));
    }
}
