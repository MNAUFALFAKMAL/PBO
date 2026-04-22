package PBO.Praktikum.P2;

class Dosen {
    String nama;
    String nidn;
    String prodi;

    void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("NIDN : " + nidn);
        System.out.println("Prodi : " + prodi);
    }
}

public class MainDosen {
    public static void main(String[] args) {
        Dosen dosen1 = new Dosen();
        Dosen dosen2 = new Dosen();

        dosen1.nama = "Andika Setiawan, S.Kom., M.Cs.";
        dosen1.nidn = "0027119101";
        dosen1.prodi = "Teknik Informatika";

        dosen2.nama = "Leslie Anggraini, S.Kom., M.Cs.";
        dosen2.nidn = "8984201024";
        dosen2.prodi = "Teknik Informatika";

        dosen1.tampilkanData();
        System.out.println();
        dosen2.tampilkanData();
    }
}
