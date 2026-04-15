package PBO.Praktikum.P1;

class MataKuliah {
    private String namaMK;
    private int sks;


    public MataKuliah(String namaMK, int sks) {
        this.namaMK = namaMK;
        this.sks = sks;
    }


    public String getNamaMK() {
        return namaMK;
    }
    public int  getSKS() {
        return sks;
    }
    public void setNamaMK(String namaMK) {
        this.namaMK = namaMK;
    }
    public void  setSKS(int sks) {
        this.sks = sks;
    }
}

class Mahasiswa {
    private String nama;
    private String nim;
    private String prodi;
    private int semester;
    private MataKuliah mk1;
    private MataKuliah mk2;

    public Mahasiswa(String nama, String nim, String prodi, int semester, MataKuliah mk1, MataKuliah mk2) {
        this.nama = nama;
        this.nim = nim;
        this.prodi = prodi;
        this.semester = semester;
        this.mk1 = mk1;
        this.mk2 = mk2;       
}


    public String getNama() {
        return nama;
    }
    public String getNim() {
        return nim;
    }
    public String getProdi() {
        return prodi;
    }
    public int getSemester() {
        return semester;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
     public void setNim(String nim) {
        this.nim = nim;
    }
     public void setProdi(String prodi) {
        this.prodi = prodi;
    }
    public void setSemester(int semester) {
        if (semester <= 1) {
            System.out.println("Semester tidak boleh kurang dari 1.");
        } else {
            this.semester = semester;
        }
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Prodi: " + prodi);
        System.out.println("Semester: " + semester);
        System.out.println("Mata Kuliah:");
        System.out.println("- " + mk1.getNamaMK() + " " + mk1.getSKS() + " SKS)");
        System.out.println("- " + mk2.getNamaMK() + " " + mk2.getSKS() + " SKS)");
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        MataKuliah mk1 = new MataKuliah("Pemrograman Berionteasi Objek", 3);
        MataKuliah mk2 = new MataKuliah("Basis Data", 3);
        
        Mahasiswa mahasiswa1 = new Mahasiswa("Muhammad Naufal Fikri Akmal", "123140132", "Teknik Informatika", 5, mk1, mk2);
        Mahasiswa mahasiswa2 = new Mahasiswa("Daffa Alif Fikri", "124140133", "Teknik Informatika", 3, mk1, mk2);
        Mahasiswa mahasiswa3 = new Mahasiswa("Farhan Alif Fikri", "125140134", "Teknik Informatika", 1, mk1, mk2);

        mahasiswa1.tampilkanData();
        mahasiswa2.tampilkanData();
        mahasiswa3.tampilkanData();
    }
}