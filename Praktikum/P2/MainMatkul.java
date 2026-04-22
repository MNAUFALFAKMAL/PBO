package PBO.Praktikum.P2;
 
class Matkul {
    String namaMK;
    int sks;

    Matkul (String namaMK, int sks) {
        this.namaMK = namaMK;
        this.sks = sks;
    }

    void tampilkanData() {
        System.out.println("Mata Kuliah : " + namaMK);
        System.out.println("SKS : " + sks);
    }
}

public class MainMatkul {
    public static void main(String[] args) {
        Matkul mk1 = new Matkul("Pemrograman Berorientasi Objek", 3);
        Matkul mk2 = new Matkul("Algoritma danStruktur Data", 4);

        mk1.tampilkanData();
        System.out.println();
        mk2.tampilkanData();
    }
}
