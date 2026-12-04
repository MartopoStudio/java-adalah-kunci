package QUIZ.SESI8;
// Superclass (Induk)
class Person {
    protected String nama;
    protected int umur;
    protected String alamat;

    public Person(String nama, int umur, String alamat) {
        this.nama = nama;
        this.umur = umur;
        this.alamat = alamat;
    }

    public void perkenalan() {
        System.out.println("Nama         : " + nama);
        System.out.println("Umur         : " + umur + " tahun");
        System.out.println("Alamat       : " + alamat);
    }
}

// Subclass 1 (Hierarchical Inheritance dari Person)
class Mahasiswa extends Person {
    protected String nim;
    protected String jurusan;

    public Mahasiswa(String nama, int umur, String alamat, String nim, String jurusan) {
        super(nama, umur, alamat);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    public void infoMahasiswa() {
        perkenalan();
        System.out.println("NIM          : " + nim);
        System.out.println("Jurusan      : " + jurusan);
    }
}

// Subclass 2 (Multilevel Inheritance: Person -> Mahasiswa -> AsistenLab)
class AsistenLab extends Mahasiswa {
    private String mataKuliahPraktikum;

    public AsistenLab(String nama, int umur, String alamat, String nim, String jurusan, String mataKuliahPraktikum) {
        super(nama, umur, alamat, nim, jurusan);
        this.mataKuliahPraktikum = mataKuliahPraktikum;
    }

    public void infoAsisten() {
        infoMahasiswa();
        System.out.println("Asisten MK   : " + mataKuliahPraktikum);
    }
}

// Subclass 3 (Hierarchical Inheritance dari Person)
class Dosen extends Person {
    private String nidn;
    private String bidangKeahlian;

    public Dosen(String nama, int umur, String alamat, String nidn, String bidangKeahlian) {
        super(nama, umur, alamat);
        this.nidn = nidn;
        this.bidangKeahlian = bidangKeahlian;
    }

    public void infoDosen() {
        perkenalan();
        System.out.println("NIDN         : " + nidn);
        System.out.println("Keahlian     : " + bidangKeahlian);
    }
}

// Class Utama untuk Pengujian
public class Quiz3_Person {
    public static void main(String[] args) {
        AsistenLab aslab = new AsistenLab("Melvin", 20, "Tangerang", "20250801001", "Teknik Informatika", "Pemrograman Berorientasi Objek");
        Dosen dosen = new Dosen("Ibu Dewi", 35, "Jakarta", "0312088901", "Software Engineering & OOP");

        System.out.println("=== DATA AKADEMIK (HIERARCHICAL & MULTILEVEL) ===");
        aslab.infoAsisten();
        System.out.println("-------------------------------------------------");
        dosen.infoDosen();
    }
}