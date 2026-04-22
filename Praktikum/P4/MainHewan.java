package PBO.Praktikum.P4;

class Hewan {
    String nama;
    int umur;

    Hewan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void makan() {
        System.out.println(nama + " sedang makan");
    }
    void tidur() {
        System.out.println(nama + " sedang tidur");
    }
}

class Kucing extends Hewan {
    String ras;

    Kucing(String nama, int umur, String ras) {
        super(nama, umur);
        this.ras = ras;
    }

    void mengeong() {
        System.out.println(nama + " sedang mengeong");
    }
    void berburu() {
        System.out.println(nama + " sedang berburu");
    }
}

class Anjing extends Hewan {
    String jenisGolongan;

    Anjing(String nama, int umur, String jenisGolongan) {
        super(nama, umur);
        this.jenisGolongan = jenisGolongan;
    }

    void menggonggong() {
        System.out.println(nama + " sedang menggonggong");
    }
    void bermain() {
        System.out.println(nama + " sedang bermain");
    }
}

class GoldenRetriever extends Anjing {

    GoldenRetriever(String nama, int umur, String jenisGolongan) {
        super(nama, umur, jenisGolongan);
    }

    void berenang() {
        System.out.println(nama + " sedang berenang");
    }
    void mengambil() {
        System.out.println(nama + " sedang mengambil tulang");
    }
}

public class MainHewan {
    public static void main(String[] args) {
        Kucing kucing1 = new Kucing("Minerva",
         2, "Anggora");
        System.out.println("==========================================");
        System.out.println("Informasi Kucing");
        System.out.println("Nama : " + kucing1.nama);
        System.out.println("Umur : " + kucing1.umur);
        System.out.println("Ras : " + kucing1.ras);
        System.out.println();
        
        kucing1.makan();
        kucing1.tidur();
        kucing1.mengeong();
        kucing1.berburu();
        System.out.println("==========================================");
        System.out.println();


        Anjing anjing1 = new Anjing("Kuroky",
         3, "Siberian Husky");
        System.out.println("==========================================");
        System.out.println("Informasi Anjing");
        System.out.println("Nama : " + anjing1.nama);
        System.out.println("Umur : " + anjing1.umur);
        System.out.println("Jenis Golongan : " + anjing1.jenisGolongan);
        System.out.println();

        anjing1.makan();
        anjing1.tidur();
        anjing1.menggonggong();
        anjing1.bermain();
        System.out.println("==========================================");
        System.out.println();


        GoldenRetriever gdr1 = new GoldenRetriever("Goldy",
         4, "Golden Retriever");
        System.out.println("==========================================");
        System.out.println("Informasi Golden Retriever");
        System.out.println("Nama : " + gdr1.nama);
        System.out.println("Umur : " + gdr1.umur);
        System.out.println("Jenis Golongan : " + gdr1.jenisGolongan);
        System.out.println();
        
        gdr1.makan();
        gdr1.tidur();
        gdr1.menggonggong();
        gdr1.bermain();
        gdr1.berenang();
        gdr1.mengambil();
        System.out.println("==========================================");
    }
}
