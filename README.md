# Project Mandiri — Sistem Penyewaan Server Game (PBO Java)

Repositori ini berisi kumpulan kode sumber (*source code*) proyek mandiri mata kuliah **Pemrograman Berorientasi Objek (PBO)** yang dikembangkan secara bertahap dari **Pertemuan 1 hingga Pertemuan 9**. Studi kasus yang diangkat adalah **Sistem Simulasi Penyewaan Server Game** (Minecraft, Counter-Strike 2, dan GTA SA-MP).

## Identitas Mahasiswa
* **Nama:** Melvin August Martopo
* **NIM:** 20250801138
* **Kelas:** CR001
* **Mata Kuliah:** Pemrograman Berorientasi Objek (Java)

## Struktur Direktori & Evolusi Materi

Setiap folder di dalam repositori ini merupakan proyek mandiri yang berdiri sendiri sesuai capaian materi pada tiap pertemuan praktikum:

| Folder Pertemuan | Topik Materi | Daftar File | Konsep Utama yang Diimplementasikan |
| :--- | :--- | :--- | :--- |
| [`Sesi_01_Pengenalan_OOP`](./Sesi_01_Pengenalan_OOP) | Pengenalan PBO | `Main.java` | Struktur dasar `class`, method `main()`, dan tampilan output katalog layanan. |
| [`Sesi_02_TipeData_Variabel_Method_Ekspresi`](./Sesi_02_TipeData_Variabel_Method_Ekspresi) | Tipe Data, Variabel, Method & Ekspresi | `Main.java` | Deklarasi variabel (`String`, `int`, `double`), ekspresi aritmatika, `Math.round()`, dan method dasar. |
| [`Sesi_03_Control_Statement`](./Sesi_03_Control_Statement) | Control Statement | `Main.java` | Input pengguna (`Scanner`), percabangan `switch-case`, dan validasi/diskon menggunakan `if-else`. |
| [`Sesi_04_Function_dan_Parameter`](./Sesi_04_Function_dan_Parameter) | Function & Parameter | `Main.java` | Pemisahan fungsi *returning value* (`hitungHargaKotor`, `hitungTotalBiaya`) dan fungsi `void` (`cetakStruk`). |
| [`Sesi_05_Encapsulation_Concept`](./Sesi_05_Encapsulation_Concept) | Encapsulation (Concept) | `ServerGame.java`, `Main.java` | Pemisahan class model `ServerGame` dengan atribut `private` serta pintu akses **Getter & Setter**. |
| [`Sesi_06_Encapsulation_Case_Study`](./Sesi_06_Encapsulation_Case_Study) | Encapsulation (Case Study) | `ServerGame.java`, `InputSewa.java`, `Main.java` | Pemisahan arsitektur 3 class (*Model*, *Input Handler*, *Main*) serta pengiriman parameter berbasis objek. |
| [`Sesi_07_Memory_Management`](./Sesi_07_Memory_Management) | Memory Management | `ServerGame.java`, `InputSewa.java`, `Main.java` | Penggunaan `static` variable/method, pelacakan *Call Stack*, *Simple Variables Frame*, dan *Reference Variables Frame*. |
| [`Sesi_08_09_Inheritance`](./Sesi_08_09_Inheritance) | Inheritance (Basic & Details) | `ServerGame.java`, `ServerMinecraft.java`, `ServerCS2.java`, `ServerSAMP.java`, `InputSewa.java`, `Main.java` | Penerapan **Hierarchical Inheritance** (`extends`, `protected`, `super(...)`, `@Override`, dan operator `instanceof`). |


## Fitur Utama Program (Versi Final Sesi 8 & 9)
1. **Pilihan Paket Server Berbasis Subclass:** Pengguna dapat memilih paket server **Minecraft**, **CS2**, atau **GTA SA-MP**, yang masing-masing diinstansiasi dari kelas turunan (`ServerMinecraft`, `ServerCS2`, `ServerSAMP`).
2. **Validasi Input & Percabangan:** Menolak pilihan paket di luar menu dan memastikan durasi sewa minimal 1 bulan.
3. **Perhitungan Diskon Otomatis:** Memberikan potongan harga **50%** secara otomatis apabila durasi penyewaan mencapai **minimal 3 bulan**.
4. **Pelacakan Memori & Transaksi Static:** Mencatat total transaksi secara global menggunakan variabel `static` serta menampilkan urutan eksekusi *Call Stack* (*LIFO*).
5. **Verifikasi Pewarisan (`instanceof`):** Menampilkan status hubungan pewarisan objek secara *runtime* pada struk transaksi.


## Cara Menjalankan Program
1. Buka salah satu folder pertemuan (misalnya `SESI 2`) ke dalam proyek Java di **NetBeans IDE** atau editor Java lainnya (JDK 25+ yang mendukung *compact source file* / `IO.println`).
2. Pastikan seluruh file `.java` di dalam folder sesi tersebut berada dalam satu *package* yang sama.
3. Jalankan file **`Main.java`** (*Run File* / `Shift + F6`), lalu masukkan data penyewaan melalui konsol.
