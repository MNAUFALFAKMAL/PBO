package PBO.Praktikum.P2;

// class Mahasiswa {
//     String nama;
//     String nim;
//     String prodi;
// }

// public class MainMahasiswa {
//     public static void main(String[] args) {
//         Mahasiswa mhs1 = new Mahasiswa();

//         mhs1.nama = "Muhammad Naufal Fikri Akmal";
//         mhs1.nim = "123140132";
//         mhs1.prodi = "Teknik Informatika";

//         System.out.println("Nama : " + mhs1.nama);
//         System.out.println("NIM : " + mhs1.nim);
//         System.out.println("Prodi : " + mhs1.prodi);
//     }
// }

class Mahasiswa {
    String nama;
    String nim;
    String prodi;

    void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + nim);
        System.out.println("Prodi : " + prodi);
    }
}

public class MainMahasiswa {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();

        mhs1.nama = "Muhammad Naufal Fikri Akmal";
        mhs1.nim = "123140132";
        mhs1.prodi = "Teknik Informatika";

        mhs1.tampilkanData();
    }
}