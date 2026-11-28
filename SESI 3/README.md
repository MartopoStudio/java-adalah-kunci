# Sesi 3 — Control Statement (Percabangan)

## Tujuan Pembelajaran
Mengatur alur pengambilan keputusan di dalam program berdasarkan input pengguna menggunakan struktur percabangan `switch-case` dan `if-else`.

## Daftar File
* **`Main.java`**: Program interaktif yang menerima input nama, pilihan paket server, dan durasi sewa dari pengguna menggunakan `java.util.Scanner`.

## Konsep yang Diterapkan
* **Switch-Case (`switch (pilihan)`):** Menentukan nama paket dan tarif bulanan berdasarkan angka menu (1 untuk Minecraft, 2 untuk CS2, 3 untuk SAMP), dilengkapi blok `default` dan `System.exit(0)` sebagai penanganan input tidak valid.
* **If-Else Validasi (`if (lamasewa <= 0)`):** Mencegah pengguna memasukkan durasi sewa nol atau negatif.
* **If-Else Logika Diskon (`if (lamasewa >= 3)`):** Memberikan potongan harga sebesar **50%** apabila durasi penyewaan mencapai minimal 3 bulan.

## Contoh Output Konsol
```text
Masukkan nama klien: Melvin

PILIHAN SERVER GAME
1. Minecraft - RAM 10GB NVME 3GB - 250.000
2. CS2 - RAM 8GB NVME 3GB - 550.000
3. SAMP - RAM 4GB NVME 1GB - 150.000
Masukkan pilihanmu: 1
Masukkan Lama Sewa per Bulan: 3

STRUK PENYEWAAN SERVER
Nama Penyewa : Melvin
Paket Server : Minecraft RAM 10GB
Durasi Sewa  : 3 Bulan
Selamat kamu mendapatkan diskon
Total Biaya  : 375000.0
Terimakasih sudah menggunakan layanan kami!
```
