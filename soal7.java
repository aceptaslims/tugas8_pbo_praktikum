package Pertemuan8;
class deret {
    void tampil(int[] x) {
        for (int a : x) System.out.print(a + " ");
    }
}

public class soal7 {
    public static void main(String[] args) {
        int[] data = {6, 12, 24, 48, 96};

        deret d = new deret();
        d.tampil(data);   // pass-by-reference
    }
}

