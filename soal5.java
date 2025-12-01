package Pertemuan8;
class PersegiPanjang {
    int p;
    int l;

    PersegiPanjang(int p, int l) {
        this.p = p;
        this.l = l;
    }

    int luas() {
        return p * l;
    }
}

class Hitam {
    int hitung(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.luas() - dalam.luas();
    }
}

public class soal5 {
    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(10, 5);
        PersegiPanjang dalam = new PersegiPanjang(8, 4);

        Hitam h = new Hitam();
        System.out.println("Luas bidang hitam = " + h.hitung(luar, dalam));
    }
}
