# Sesi 9 — Inheritance (Details)

## Tujuan Pembelajaran
Menerapkan konsep pewarisan sifat (*Inheritance*) di Java untuk menghindari duplikasi kode dengan menurunkan atribut dan method dari kelas induk (*superclass*) ke beberapa kelas anak (*subclass*).

## Daftar File
* **`ServerGame.java`** *(Superclass)*: Kelas induk yang menyimpan atribut `protected`, *Getter/Setter*, logika `hitungtotal()`, serta method dasar `nyalakanServer()` dan `tampilkanSpesifikasi()`.
* **`ServerMinecraft.java`** *(Subclass 1)*: Kelas turunan `ServerGame` untuk paket Minecraft (RAM 10GB, NVMe 3GB, Engine PaperMC).
* **`ServerCS2.java`** *(Subclass 2)*: Kelas turunan `ServerGame` untuk paket Counter-Strike 2 (RAM 8GB, NVMe 3GB, 128-Tick).
* **`ServerSAMP.java`** *(Subclass 3)*: Kelas turunan `ServerGame` untuk paket GTA SA-MP (RAM 4GB, NVMe 1GB, Gamemode Roleplay).
* **`InputSewa.java`**: Menginstansiasi objek *subclass* (`new ServerMinecraft()`, `new ServerCS2()`, atau `new ServerSAMP()`) ke dalam variabel referensi bertipe *superclass* `ServerGame`.
* **`Main.java`**: Menampilkan struk transaksi, mengeksekusi method hasil *override*, dan mengecek silsilah kelas menggunakan operator `instanceof`.

## Konsep yang Diterapkan
* **Hierarchical Inheritance (`extends`):** Satu kelas induk (`ServerGame`) diturunkan menjadi tiga kelas anak sejajar (`ServerMinecraft`, `ServerCS2`, dan `ServerSAMP`).
* **Modifier `protected`:** Memungkinkan atribut spesifikasi (`jenisServer`, `ramGB`, `storageNvmeGB`, `lamasewa`, `hargaperbulan`, `totalharga`) diakses langsung oleh seluruh kelas anak.
* **Constructor Chaining (`super(...)`):** Setiap *subclass* mengirimkan nilai paket dan tarifnya ke *constructor* berparameter milik `ServerGame`.
* **Method Overriding (`@Override`):** Setiap *subclass* menyesuaikan perilaku `nyalakanServer()` dan `tampilkanSpesifikasi()` sambil tetap memanggil spesifikasi umum induk lewat `super.tampilkanSpesifikasi()`.
* **Operator `instanceof`:** Memverifikasi secara *runtime* bahwa objek yang diproses adalah turunan sah `ServerGame` sekaligus mengidentifikasi *subclass* spesifik yang dipilih pengguna.

## Contoh Output Konsol
```text
[Call Stack] Starting main
[Call Stack] main calling jalankanInput
[Call Stack] Starting jalankanInput
Masukkan nama klien: Melvin

PILIHAN SERVER GAME
1. Minecraft - RAM 10GB NVME 3GB - 250.000
2. CS2 - RAM 8GB NVME 3GB - 550.000
3. SAMP - RAM 4GB NVME 1GB - 150.000
Masukkan pilihanmu: 1
Masukkan Lama Sewa per Bulan: 3
[Call Stack] jalankanInput calling hitungtotal
[Call Stack] Starting hitungtotal
[Call Stack] Starting hitungHargaKotor (Simple Variables Frame)
[Call Stack] Leaving hitungHargaKotor
[Call Stack] Leaving hitungtotal
[Call Stack] Leaving jalankanInput
[Call Stack] main calling cetakStruk
[Call Stack] Starting cetakStruk (Reference Variables Frame)

=========================================
STRUK PENYEWAAN SERVER
Status Transaksi : BERHASIL
Nama Penyewa     : Melvin
Paket Server     : Minecraft - RAM 10GB NVME 3GB
Status Server    : Menjalankan dunia Minecraft (1.21.4 PaperMC)...
Spesifikasi Umum : RAM 10GB | NVMe 3GB
Detail Minecraft : Engine 1.21.4 PaperMC | Max 50 Pemain
Durasi Sewa      : 3 Bulan
Keterangan       : Selamat kamu mendapatkan diskon 50%!
Total Biaya      : Rp 375000.0
Total Transaksi  : 1
--- Cek Keturunan Class (instanceof) ---
Turunan ServerGame?      : true
Objek ServerMinecraft?   : true
Objek ServerCS2?         : false
Objek ServerSAMP?        : false
Terimakasih sudah menggunakan layanan kami!
=========================================
[Call Stack] Leaving cetakStruk
[Call Stack] Leaving main
```
