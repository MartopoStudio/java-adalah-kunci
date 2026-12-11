# Sesi 10 — Polymorphism (Hierarchical Inheritance & Method Overriding)

## Deskripsi Proyek
Program ini merupakan implementasi konsep **Polymorphism** (*Runtime Polymorphism*) pada mata kuliah **Pemrograman Berorientasi Objek (PBO)** menggunakan bahasa Java. Program mendemonstrasikan bagaimana satu perintah method yang sama (`bergerak()`) dapat menghasilkan perilaku yang berbeda-beda sesuai wujud kelas turunan (*subclass*) yang menjalankannya melalui mekanisme **Method Overriding (`@Override`)** pada struktur **Hierarchical Inheritance**.

* **Package:** `PROYEKINDIVIDU.SESI10.Tugas`

---

## Struktur File & Peran Class

| Nama File | Peran dalam OOP | Deskripsi Singkat |
| :--- | :--- | :--- |
| **`hewan.java`** | *Superclass* (Kelas Induk) | Menyimpan atribut umum (`nama`, `protected habitatasli`, `protected jumlahkaki`), *Getter/Setter* `nama`, constructor berparameter, serta method dasar `tampilkaninfo()` dan `bergerak()`. |
| **`sapi.java`** | *Subclass 1* | Mewarisi `hewan` (`extends hewan`), menambahkan atribut `private String ras`, memanggil `super(...)`, dan melakukan `@Override` pada `bergerak()` dengan perilaku **terbang**. |
| **`burung.java`** | *Subclass 2* | Mewarisi `hewan` (`extends hewan`), menambahkan atribut `private double rentangsayap`, memanggil `super(...)`, dan melakukan `@Override` pada `bergerak()` dengan perilaku **berenang**. |
| **`ikan.java`** | *Subclass 3* | Mewarisi `hewan` (`extends hewan`), menambahkan atribut `private String jenisAir`, memanggil `super(...)`, dan melakukan `@Override` pada `bergerak()` dengan perilaku **berjalan**. |
| **`main.java`** | *Main Class* | Menginstansiasi objek-objek *subclass* ke dalam referensi *superclass* (`hewan`), mengubah nama via `setNama()`, menyimpannya ke array `hewan[]`, dan mengeksekusi method secara polimorfik menggunakan perulangan `for-each`. |

---

## Konsep PBO yang Diterapkan

1. **Hierarchical Inheritance (`extends`):** Satu kelas induk (`hewan`) diturunkan menjadi tiga kelas anak sejajar (`sapi`, `burung`, dan `ikan`).
2. **Access Modifier (`protected` & `private`):**
   * Atribut `habitatasli` dan `jumlahkaki` menggunakan `protected` sehingga dapat diakses langsung di dalam method kelas turunan.
   * Atribut spesifik tiap anak (`ras`, `rentangsayap`, `jenisAir`) dikunci dengan `private` beserta method *Getter*-nya masing-masing.
3. **Constructor Chaining (`super(...)`):** Setiap *subclass* mengirimkan nilai nama, habitat, dan jumlah kaki ke constructor kelas induk `hewan`.
4. **Method Overriding (`@Override`):** Setiap kelas turunan menulis ulang implementasi method `bergerak()` milik `hewan` dengan perilaku masing-masing.
5. **Runtime Polymorphism (Dynamic Method Dispatch):** Objek `sapi`, `burung`, dan `ikan` ditampung dalam satu array bertipe induk (`hewan[] daftarhewan`), dan saat `h.bergerak()` dipanggil, Java otomatis menjalankan method `@Override` milik objek aslinya.

---

## Contoh Output Program

```text
Nama hewan: Moo si sapi
Habitat: Udara
Jumlah kaki: 4
Habitat: Moo si sapi Ras Limousine Terbang menggunakan 4 Kaki 
Nama hewan: Kicau
Habitat: Perairan
Jumlah kaki: 2
Habitat: Kicau ada di Perairan Berenang menggunakan 2 Sayap 
Nama hewan: Koi
Habitat: Darat
Jumlah kaki: 0
Habitat: Koi ada di Darat Berjalan menggunakan 0 Kaki  karena menggunakan sirip 
```

---

## Cara Menjalankan Program
1. Pastikan kelima file (`hewan.java`, `sapi.java`, `burung.java`, `ikan.java`, dan `main.java`) berada di dalam folder package `PROYEKINDIVIDU/SESI10/Tugas`.
2. Buka proyek menggunakan **NetBeans IDE** atau IDE Java lainnya (JDK 25+ yang mendukung `IO.println`).
3. Jalankan file **`main.java`** (*Run File* / `Shift + F6`).
