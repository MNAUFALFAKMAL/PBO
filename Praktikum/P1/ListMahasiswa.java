package PBO.Praktikum.P1;

public class ListMahasiswa {
    public static void main(String[] args) {
        String[] nama = {"Muhammad Naufal Fikri Akmal", "Danang Ridho Laksono", 
        "Arrauf Jabar", "Dakim Putra", "Farhan Alif Fikri"};

        for (int i = 0; i < nama.length; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1) + " : " + nama[i]);
        }
    }
}