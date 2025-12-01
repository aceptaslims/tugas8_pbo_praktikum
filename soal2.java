package Pertemuan8;
class Pangkat {
    int hitung(int a, int b) {
        int hasil = 1;
        for (int i = 1; i <= b; i++) {
            hasil *= a;
        }
        return hasil;
    }
}

public class soal2 {
    public static void main(String[] args) {
        Pangkat p = new Pangkat();
        System.out.println("3^6 = " + p.hitung(3, 6));
    }
}
