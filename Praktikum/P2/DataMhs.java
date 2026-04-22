package PBO.Praktikum.P2;

class Mhs {
    String nama;
    String nim;
    String prodi;

    Mhs (String nama, String nim, String prodi) {
        this.nama = nama;
        this.nim = nim;
        this.prodi = prodi;
    }

    void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + nim);
        System.out.println("Prodi : " + prodi);
    }
}    

public class DataMhs {
    public static void main(String[] args) {
        Mhs mhs1 = new Mhs("Rian Rafael Sangap Tamba",
         "123140190", "Teknik Informatika");
        Mhs mhs2 = new Mhs("Danang Ridho Laksono",
         "123140005", "Teknik Informatika");
        Mhs mhs3 = new Mhs("Aji Nur Astondinata",
         "123140189", "Teknik Informatika");

        mhs1.tampilkanData();
        System.out.println();
        mhs2.tampilkanData();
        System.out.println();
        mhs3.tampilkanData();
    }
}
