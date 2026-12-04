# Sesi 7 — Memory Management

## Tujuan Pembelajaran
Memahami cara Java mengelola alokasi memori pada **Stack**, **Heap**, dan **Static Memory**, serta melacak urutan eksekusi pemanggilan method di dalam **Call Stack**.

## Daftar File
* **`ServerGame.java`**: Menambahkan `static` variable/method penghitung transaksi serta method `hitungHargaKotor()` untuk demonstrasi *Call Frame - Simple Variables*.
* **`InputSewa.java`**: Mengalokasikan objek `ServerGame` di *Heap Memory* serta mencetak log urutan pemanggilan method.
* **`Main.java`**: Membuat referensi objek `String` di *Heap Memory* dan mengirimkannya bersama objek `ServerGame` ke `cetakStruk()` sebagai demonstrasi *Call Frame - Reference Variables*.

## Konsep yang Diterapkan
* **Static Variable & Static Method:** `private static int jumlahTransaksi` disimpan di memori statis kelas dan diakses langsung melalui `ServerGame.getJumlahTransaksi()` tanpa membuat objek baru.
* **A Typical Calling Sequence:** Pencetakan log `[Call Stack] Starting ...` hingga `Leaving ...` memperlihatkan mekanisme tumpukan *LIFO (Last In, First Out)* mulai dari `main()` $\rightarrow$ `jalankanInput()` $\rightarrow$ `hitungtotal()` $\rightarrow$ `hitungHargaKotor()` $\rightarrow$ `cetakStruk()`.
* **Call Frames - Simple Variables:** Method `hitungHargaKotor(int lama, double harga)` mengalokasikan parameter primitif dan variabel lokal `temp` di dalam *stack frame*-nya sendiri.
* **Call Frames - Reference Variables:** Method `cetakStruk(ServerGame data, String status)` menerima alamat referensi menuju objek `ServerGame` dan `String` yang berada di *Heap Memory*.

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
Paket Server     : Minecraft RAM 10GB
Durasi Sewa      : 3 Bulan
Keterangan       : Selamat kamu mendapatkan diskon 50%!
Total Biaya      : Rp 375000.0
Total Transaksi  : 1
Terimakasih sudah menggunakan layanan kami!
=========================================
[Call Stack] Leaving cetakStruk
[Call Stack] Leaving main
```
