package QUIZ.SESI8;
// Superclass (Induk)
class Fruits {
    protected String namaBuah;
    protected String warna;
    protected String rasa;

    public Fruits(String namaBuah, String warna, String rasa) {
        this.namaBuah = namaBuah;
        this.warna = warna;
        this.rasa = rasa;
    }

    public void infoBuah() {
        System.out.println("Nama Buah    : " + namaBuah);
        System.out.println("Warna        : " + warna);
        System.out.println("Rasa         : " + rasa);
    }
}

// Subclass 1 (Hierarchical Inheritance dari Fruits)
class Citrus extends Fruits {
    protected double kadarVitaminC; // dalam mg

    public Citrus(String namaBuah, String warna, String rasa, double kadarVitaminC) {
        super(namaBuah, warna, rasa);
        this.kadarVitaminC = kadarVitaminC;
    }

    public void infoCitrus() {
        infoBuah();
        System.out.println("Kadar Vit C  : " + kadarVitaminC + " mg");
    }
}

// Subclass 2 (Multilevel Inheritance: Fruits -> Citrus -> Orange)
class Orange extends Citrus {
    private String varietas;

    public Orange(String namaBuah, String warna, String rasa, double kadarVitaminC, String varietas) {
        super(namaBuah, warna, rasa, kadarVitaminC);
        this.varietas = varietas;
    }

    public void infoOrange() {
        infoCitrus();
        System.out.println("Varietas     : " + varietas);
    }
}

// Subclass 3 (Hierarchical Inheritance dari Fruits)
class Mango extends Fruits {
    private String jenisMangga;
    private String teksturDaging;

    public Mango(String namaBuah, String warna, String rasa, String jenisMangga, String teksturDaging) {
        super(namaBuah, warna, rasa);
        this.jenisMangga = jenisMangga;
        this.teksturDaging = teksturDaging;
    }

    public void infoMango() {
        infoBuah();
        System.out.println("Jenis Mangga : " + jenisMangga);
        System.out.println("Tekstur      : " + teksturDaging);
    }
}

// Class Utama untuk Pengujian
public class Quiz2_Fruits {
    public static void main(String[] args) {
        Orange jeruk = new Orange("Jeruk", "Oranye", "Manis Asam", 53.2, "Jeruk Sunkist");
        Mango mangga = new Mango("Mangga", "Hijau Kekuningan", "Manis", "Harum Manis", "Lembut & Berserat Halus");

        System.out.println("=== DATA BUAH-BUAHAN (HIERARCHICAL & MULTILEVEL) ===");
        jeruk.infoOrange();
        System.out.println("----------------------------------------------------");
        mangga.infoMango();
    }
}
