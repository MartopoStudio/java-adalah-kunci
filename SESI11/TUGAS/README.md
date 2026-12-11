# Latihan Pertemuan 11 — Exception Handling (Java)

Repositori ini berisi penyelesaian lengkap 5 soal latihan **Pertemuan 11: Exception Handling** pada mata kuliah **Pemrograman Berorientasi Objek (PBO)** menggunakan bahasa pemrograman Java.

## Identitas Mahasiswa
* **Nama:** Melvin August Martopo
* **NIM:** [Isi NIM]
* **Kelas:** [Isi Kelas]
* **Mata Kuliah:** Pemrograman Berorientasi Objek (Java)
* **Institusi:** Universitas Esa Unggul

---

## Struktur File

| Nama File | Topik Soal | Konsep Utama |
| :--- | :--- | :--- |
| `Soal1.java` | Tebak Output (`try`, `catch`, `finally`) | Alur eksekusi blok `try-catch-finally` saat terjadi `ArrayIndexOutOfBoundsException`. |
| `Soal2.java` | Identifikasi Jenis Exception | Pengenalan subclass `RuntimeException` bawaan Java. |
| `Soal3.java` | Cari dan Perbaiki Bug (*Debugging*) | Hierarki urutan `catch` dan pembersihan buffer `Scanner` pada loop. |
| `Soal4.java` | Penggunaan `throw` dan `throws` | Validasi aturan bisnis menggunakan `throw new Exception(...)` dan deklarasi `throws`. |
| `Soal5.java` | Praktik Ngoding (*Multi-catch* + *Loop* + `finally`) | Penanganan `InputMismatchException` dan `ArithmeticException` dalam perulangan `while (true)`. |

---

## Pembahasan Lengkap Tiap Soal

### Soal 1 — Tebak Output (`try`, `catch`, `finally`)

**Output Lengkap:**
```text
A
C
D
E
```

**Penjelasan:**
* Baris **`"B"` TIDAK ikut tercetak**.
* **Alasan:** Saat perintah `System.out.println(angka[3]);` dijalankan, Java melemparkan `ArrayIndexOutOfBoundsException` karena array `{10, 20, 30}` hanya memiliki indeks `0`, `1`, dan `2`. Begitu *exception* terjadi di dalam blok `try`, eksekusi sisa baris di bawahnya (`"B"`) langsung dihentikan dan alur program melompat ke blok `catch (ArrayIndexOutOfBoundsException e)` untuk mencetak `"C"`. Setelah itu, blok `finally` tetap dieksekusi (`"D"`), dan karena *exception* sudah tertangani, baris `"E"` di luar blok ikut dijalankan.

---

### Soal 2 — Identifikasi Jenis Exception

1. `int hasil = 15 / 0;` $ightarrow$ **`ArithmeticException`** (`java.lang.ArithmeticException`)
2. `String nama = null; System.out.println(nama.length());` $ightarrow$ **`NullPointerException`** (`java.lang.NullPointerException`)
3. `int nilai = Integer.parseInt("sepuluh");` $ightarrow$ **`NumberFormatException`** (`java.lang.NumberFormatException`)
4. `int[] data = {1, 2}; System.out.println(data[5]);` $ightarrow$ **`ArrayIndexOutOfBoundsException`** (`java.lang.ArrayIndexOutOfBoundsException`)

---

### Soal 3 — Cari dan Perbaiki Bug (*Debugging*)

**2 Kesalahan (Bug) yang Ditemukan:**
1. **Urutan blok `catch` terbalik (*Unreachable Catch Block*):**
   Blok `catch (Exception e)` diletakkan sebelum `catch (InputMismatchException e)`. Karena `Exception` merupakan *superclass* dari `InputMismatchException`, semua jenis *exception* akan langsung ditangkap oleh blok pertama sehingga blok `catch (InputMismatchException e)` tidak akan pernah tercapai dan memicu *compile error*.
   * **Solusi:** Pindahkan `catch (InputMismatchException e)` (lebih spesifik) ke posisi sebelum `catch (Exception e)` (lebih umum).
2. **Terjadi *Infinite Loop* karena buffer `Scanner` tidak dibersihkan:**
   Ketika pengguna memasukkan karakter non-angka, `sc.nextInt()` gagal membaca token tersebut dan melemparkan `InputMismatchException` tanpa membuang input yang salah dari memori `Scanner`. Akibatnya, pada putaran `while (true)` berikutnya, `sc.nextInt()` terus membaca token salah yang sama berulang-ulang tanpa meminta input baru.
   * **Solusi:** Tambahkan `sc.nextLine();` di dalam blok `catch` untuk membersihkan sisa input yang tidak valid dari buffer `Scanner`.

---

### Soal 4 — Penggunaan `throw` dan `throws`

Method `tarikSaldo(int saldo, int jumlah) throws Exception` memvalidasi dua kondisi sebelum mengurangi saldo:
* Melempar `new Exception("Jumlah penarikan harus lebih dari 0")` jika `jumlah <= 0`.
* Melempar `new Exception("Saldo tidak mencukupi")` jika `jumlah > saldo`.
* Menampilkan sisa saldo jika kedua validasi lolos, serta menangkap pesan error di `main()` melalui `e.getMessage()`.

**Contoh Output (`Soal4.java`):**
```text
=== Pengujian 1: tarikSaldo(50000, 100000) ===
Error: Saldo tidak mencukupi

=== Pengujian 2: tarikSaldo(50000, 0) ===
Error: Jumlah penarikan harus lebih dari 0

=== Pengujian 3: tarikSaldo(50000, 20000) ===
Penarikan berhasil. Sisa saldo: 30000
```

---

### Soal 5 — Praktik Ngoding (*Multi-catch* + *Loop* + `finally`)

Program menggunakan `while (true)` untuk terus meminta input bilangan bulat `a` dan `b` hingga pembagian `a / b` berhasil dijalankan:
* `catch (InputMismatchException e)` menangani kesalahan ketika pengguna memasukkan huruf/simbol, sekaligus membersihkan buffer menggunakan `sc.nextLine()`.
* `catch (ArithmeticException e)` menangani pembagian dengan nol (`b = 0`).
* Blok `finally` selalu mencetak `"--- Proses pengecekan selesai ---"` pada setiap percobaan, baik ketika input gagal maupun berhasil.

**Contoh Output (`Soal5.java`):**
```text
Masukkan bilangan bulat a: sepuluh
Error: Input harus berupa bilangan bulat (angka)!
--- Proses pengecekan selesai ---
Masukkan bilangan bulat a: 10
Masukkan bilangan bulat b: 0
Error: Pembagian dengan nol (0) tidak diperbolehkan!
--- Proses pengecekan selesai ---
Masukkan bilangan bulat a: 10
Masukkan bilangan bulat b: 2
Hasil pembagian 10 / 2 = 5
--- Proses pengecekan selesai ---
```

---

## Cara Menjalankan Program

### Melalui Terminal / CMD
```bash
javac *.java
java Soal1
java Soal2
java Soal3
java Soal4
java Soal5
```

### Melalui NetBeans IDE
1. Salin seluruh file `.java` ke dalam folder `Source Packages` (`<default package>`) proyek Java di NetBeans (atau sesuaikan baris `package` di bagian paling atas jika dimasukkan ke dalam subfolder package).
2. Klik kanan pada file yang ingin dijalankan (misalnya `Soal5.java`), lalu pilih **Run File** (`Shift + F6`).
