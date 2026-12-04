# Sesi 5 — Encapsulation (Concept)

## Tujuan Pembelajaran
Menerapkan prinsip penyembunyian informasi (*information hiding*) dengan memisahkan entitas data ke dalam kelas tersendiri dan mengunci akses langsung terhadap atributnya.

## Daftar File
* **`ServerGame.java`**: Kelas model penyimpan data penyewaan server dengan atribut `private` serta method *Setter* dan *Getter*.
* **`Main.java`**: Kelas utama yang menangani input pengguna dan berinteraksi dengan objek `ServerGame` melalui *Setter* dan *Getter*.

## Konsep yang Diterapkan
* **Access Modifier `private`:** Seluruh atribut (`namaklien`, `jenisServer`, `lamasewa`, `hargaperbulan`, `totalharga`) dikunci agar tidak dapat diubah sembarangan dari luar `ServerGame`.
* **Setter & Getter Methods:** Menyediakan pintu akses resmi (`setnamaKlien()`, `getnamaKlien()`, `setlamasewa()`, `gettotalharga()`, dll.) untuk membaca dan memperbarui nilai atribut.
* **Keyword `this`:** Membedakan variabel atribut milik kelas dengan parameter yang diterima oleh method *Setter*.

## Contoh Output Konsol
```text
Masukkan nama klien: Melvin

PILIHAN SERVER GAME
1. Minecraft - RAM 10GB NVME 3GB - 250.000
2. CS2 - RAM 8GB NVME 3GB - 550.000
3. SAMP - RAM 4GB NVME 1GB - 150.000
Masukkan pilihanmu: 3
Masukkan Lama Sewa per Bulan: 4

STRUK PENYEWAAN SERVER
Nama Penyewa: Melvin
Paket Server: SAMP RAM 4GB
Durasi Sewa: 4 Bulan
Selamat kamu mendapatkan diskon
Total Biaya: 300000.0
Terimakasih sudah menggunakan layanan kami!
```
