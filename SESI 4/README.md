# Sesi 4 — Function dan Parameter

## Tujuan Pembelajaran
Memecah blok logika program menjadi fungsi-fungsi terpisah (*modular*) yang dapat menerima parameter dan mengembalikan nilai maupun menjalankan aksi tertentu.

## Daftar File
* **`Main.java`**: Mengorganisasi perhitungan biaya dan pencetakan struk ke dalam fungsi terpisah di luar `main()`.

## Konsep yang Diterapkan
* **Returning Value Function:**
  * `hitungHargaKotor(int lama, double harga)`: Menerima *value parameter* durasi dan harga, lalu mengembalikan (`return`) hasil perkaliannya.
  * `hitungTotalBiaya(double hargaKotor, int lama)`: Mengevaluasi syarat diskon dan mengembalikan total biaya akhir.
* **Void Function:**
  * `cetakStruk(String nama, String paket, int lama, double total)`: Menerima data hasil perhitungan melalui parameter untuk mencetak rincian struk tanpa mengembalikan nilai.

## Contoh Output Konsol
```text
Masukkan nama klien: Melvin

PILIHAN SERVER GAME
1. Minecraft - RAM 10GB NVME 3GB - 250.000
2. CS2 - RAM 8GB NVME 3GB - 550.000
3. SAMP - RAM 4GB NVME 1GB - 150.000
Masukkan pilihanmu: 2
Masukkan Lama Sewa per Bulan: 2

STRUK PENYEWAAN SERVER
Nama Penyewa : Melvin
Paket Server : CS2 RAM 8GB
Durasi Sewa  : 2 Bulan
Total Biaya  : 1100000.0
Terimakasih sudah menggunakan layanan kami!
```
