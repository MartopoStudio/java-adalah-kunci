package QUIZ.SESI8;

// Superclass (Induk)
class Employee {
    protected String nama;
    protected String idPegawai;
    protected double gajiPokok;

    public Employee(String nama, String idPegawai, double gajiPokok) {
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.gajiPokok = gajiPokok;
    }

    public void tampilkanInfo() {
        System.out.println("ID Pegawai   : " + idPegawai);
        System.out.println("Nama         : " + nama);
        System.out.println("Gaji Pokok   : Rp " + gajiPokok);
    }
}

// Subclass 1 (Hierarchical Inheritance dari Employee)
class Programmer extends Employee {
    private String bahasaPemrograman;
    private double tunjanganCoding;

    public Programmer(String nama, String idPegawai, double gajiPokok, String bahasaPemrograman, double tunjanganCoding) {
        super(nama, idPegawai, gajiPokok);
        this.bahasaPemrograman = bahasaPemrograman;
        this.tunjanganCoding = tunjanganCoding;
    }

    public void infoProgrammer() {
        tampilkanInfo();
        System.out.println("Divisi       : Programmer (" + bahasaPemrograman + ")");
        System.out.println("Total Gaji   : Rp " + (gajiPokok + tunjanganCoding));
    }
}

// Subclass 2 (Hierarchical Inheritance dari Employee)
class Designer extends Employee {
    private String toolsUtama;
    private double bonusProyek;

    public Designer(String nama, String idPegawai, double gajiPokok, String toolsUtama, double bonusProyek) {
        super(nama, idPegawai, gajiPokok);
        this.toolsUtama = toolsUtama;
        this.bonusProyek = bonusProyek;
    }

    public void infoDesigner() {
        tampilkanInfo();
        System.out.println("Divisi       : UI/UX Designer (" + toolsUtama + ")");
        System.out.println("Total Gaji   : Rp " + (gajiPokok + bonusProyek));
    }
}

// Subclass 3 (Hierarchical Inheritance dari Employee)
class Manager extends Employee {
    protected String departemen;
    protected double tunjanganJabatan;

    public Manager(String nama, String idPegawai, double gajiPokok, String departemen, double tunjanganJabatan) {
        super(nama, idPegawai, gajiPokok);
        this.departemen = departemen;
        this.tunjanganJabatan = tunjanganJabatan;
    }

    public void infoManager() {
        tampilkanInfo();
        System.out.println("Departemen   : Manager " + departemen);
        System.out.println("Total Gaji   : Rp " + (gajiPokok + tunjanganJabatan));
    }
}

// Subclass 4 (Multilevel Inheritance: Employee -> Manager -> SeniorManager)
class SeniorManager extends Manager {
    private double bonusTahunan;

    public SeniorManager(String nama, String idPegawai, double gajiPokok, String departemen, double tunjanganJabatan, double bonusTahunan) {
        super(nama, idPegawai, gajiPokok, departemen, tunjanganJabatan);
        this.bonusTahunan = bonusTahunan;
    }

    public void infoSeniorManager() {
        tampilkanInfo();
        System.out.println("Jabatan      : Senior Manager " + departemen);
        System.out.println("Total Gaji   : Rp " + (gajiPokok + tunjanganJabatan + bonusTahunan));
    }
}

// Class Utama untuk Pengujian
public class Quiz1_Employee {
    public static void main(String[] args) {
        Programmer prog = new Programmer("Andi", "EMP-01", 7000000, "Java & Rust", 1500000);
        Designer des = new Designer("Siti", "EMP-02", 6500000, "Figma", 1200000);
        SeniorManager sm = new SeniorManager("Budi", "EMP-03", 12000000, "IT Engineering", 3000000, 5000000);

        System.out.println("=== DATA PEGAWAI (HIERARCHICAL & MULTILEVEL) ===");
        prog.infoProgrammer();
        System.out.println("------------------------------------------------");
        des.infoDesigner();
        System.out.println("------------------------------------------------");
        sm.infoSeniorManager();
    }
}