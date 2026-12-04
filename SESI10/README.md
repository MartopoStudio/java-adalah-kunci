Sesi 10 — Polymorphism (Polimorfisme)

Tujuan Pembelajaran

Memahami dan mengimplementasikan konsep Polymorphism (poly = banyak, morph = bentuk) dalam Pemrograman Berorientasi Objek menggunakan Java, di mana satu pemanggilan method yang sama dapat menghasilkan perilaku berbeda sesuai dengan tipe objek aktualnya.

Daftar File

Hewan.java (Superclass): Kelas induk yang mendefinisikan atribut private (nama), atribut protected (habitat, jumlahKaki), Getter/Setter, serta method dasar bergerak() dan tampilkanInfo().

Kucing.java (Subclass 1): Kelas turunan Hewan yang menimpa (override) perilaku bergerak() menjadi kebiasaan berjalan dan berlari di darat.

Burung.java (Subclass 2): Kelas turunan Hewan yang menimpa perilaku bergerak() menjadi kebiasaan terbang di udara.

Ikan.java (Subclass 3): Kelas turunan Hewan yang menimpa perilaku bergerak() menjadi kebiasaan berenang di perairan.

Main.java (Driver Class): Kelas utama yang mendemonstrasikan Runtime Polymorphism melalui referensi bertipe induk (Hewan) dan pengelompokan objek dalam array Hewan[].

Konsep yang Diterapkan

Runtime Polymorphism (Upcasting)

Deklarasi objek menggunakan tipe referensi kelas induk (Hewan) untuk menampung instans dari berbagai kelas anak (Hewan hewan1 = new Kucing(...), Hewan hewan2 = new Burung(...), Hewan hewan3 = new Ikan(...)).

Satu perintah pemanggilan h.bergerak() di dalam perulangan for-each secara dinamis mengeksekusi implementasi milik masing-masing subclass.

Method Overriding (@Override)

Setiap subclass menulis ulang isi method bergerak() dari superclass Hewan dengan mempertahankan nama method, parameter, dan tipe kembalian yang sama persis.

Access Modifier (private vs protected)

private String nama: Dikunci di dalam Hewan.java sehingga kelas anak wajib mengaksesnya melalui method getNama().

protected String habitat & protected int jumlahKaki: Diwariskan langsung sehingga dapat dipanggil secara langsung di dalam kelas anak (Kucing, Burung, Ikan).

Contoh Output Konsol

=== DEMONSTRASI POLYMORPHISM HABIT HEWAN ===
Nama Hewan  : Milo Si Kucing
Habitat     : Darat
Jumlah Kaki : 4
Habit       : Milo Si Kucing (Ras Persia) BERJALAN dan berlari dengan 4 kaki di Darat.
--------------------------------------------
Nama Hewan  : Elang Jawa
Habitat     : Udara
Jumlah Kaki : 2
Habit       : Elang Jawa TERBANG tinggi di Udara dengan rentang sayap 1.8 meter.
--------------------------------------------
Nama Hewan  : Nemo
Habitat     : Perairan
Jumlah Kaki : 0
Habit       : Nemo BERENANG menggunakan sirip di Perairan (Air Laut) tanpa kaki (0 kaki).
--------------------------------------------


Cara Menjalankan Program

Simpan kelima file (Hewan.java, Kucing.java, Burung.java, Ikan.java, dan Main.java) di dalam satu folder/package yang sama.

Kompilasi dan jalankan file Main.java melalui NetBeans IDE atau terminal menggunakan perintah:

javac *.java
java Main
