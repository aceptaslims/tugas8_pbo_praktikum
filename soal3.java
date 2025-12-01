package Pertemuan8;
class Biner {
    String convert(int n) {
        return Integer.toBinaryString(n);
    }
}

public class soal3 {
    public static void main(String[] args) {
        Biner b = new Biner();
        System.out.println("9 dalam biner = " + b.convert(9));
    }
}
