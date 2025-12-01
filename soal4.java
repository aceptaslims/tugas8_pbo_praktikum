package Pertemuan8;
class Kasir {
    double harga;
    int jumlah;
    double diskon;

    // Constructor 1 hanya harga
    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Constructor 2 harga + jumlah
    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Constructor 3 lengkap
    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double total() {
        double t = harga * jumlah;
        return t - (t * (diskon / 100));
    }
}

public class soal4 {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(10000);
        Kasir k2 = new Kasir(10000, 3);
        Kasir k3 = new Kasir(10000, 3, 10);

        System.out.println("Total 1 = " + k1.total());
        System.out.println("Total 2 = " + k2.total());
        System.out.println("Total 3 = " + k3.total());
    }
}
