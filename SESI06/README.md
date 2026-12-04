# Sesi 6 — Implementation Encapsulation in Case Study

## Tujuan Pembelajaran
Mengimplementasikan arsitektur *multi-class* dengan memisahkan tanggung jawab antara kelas penyimpan data, kelas pengelola input, dan kelas utama pencetak keluaran.

## Daftar File
* **`ServerGame.java`**: Kelas entitas yang menyimpan atribut `private` dan logika perhitungan `hitungtotal()`.
* **`InputSewa.java`**: Kelas khusus yang menangani proses input `Scanner`, pemilihan paket `switch-case`, validasi durasi, dan mengembalikan objek `ServerGame`.
* **`Main.java`**: Kelas utama yang memanggil `InputSewa` dan meneruskan objek hasilnya ke `cetakStruk(ServerGame data)`.

## Konsep yang Diterapkan
* **Pemisahan Tanggung Jawab (Separation of Concerns):** `Main` tidak lagi dibebani pembacaan `Scanner` secara langsung karena tugas tersebut telah dipindahkan ke `InputSewa`.
* **Object as Return Type:** Method `public ServerGame jalankanInput()` mengembalikan objek `dataSewa` secara utuh setelah seluruh atributnya diisi dan dihitung.
* **Reference Parameter:** Method `cetakStruk(ServerGame data)` menerima referensi objek `ServerGame` untuk menampilkan rincian struk menggunakan *Getter*.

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
Nama Penyewa: Melvin
Paket Server: Minecraft RAM 10GB
Durasi Sewa: 3 Bulan
Selamat kamu mendapatkan diskon
Total Biaya: 375000.0
Terimakasih sudah menggunakan layanan kami!
```
