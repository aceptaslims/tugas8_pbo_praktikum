package Pertemuan8;
class nilai {
    int[] data;

    nilai(int... d) {
        data = d;
    }

    double rata2() {
        int total = 0;
        for (int x : data) total += x;
        return (double) total / data.length;
    }
}

public class soal6 {
    public static void main(String[] args) {
        nilai n = new nilai(80, 90, 70, 100);
        System.out.println("Rata-rata = " + n.rata2());
    }
}
