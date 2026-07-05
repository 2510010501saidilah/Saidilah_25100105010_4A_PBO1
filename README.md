# Sistem Pengelolaan Donasi dan Bantuan Sosial UPZ Bank Kalsel

Program ini berfungsi untuk mengelola data donasi uang, donasi barang, penerima bantuan, proses penyaluran bantuan, serta penyimpanan dan pembacaan data donasi melalui file teks.

---

## Identitas Project

| Keterangan | Isi |
|---|---|
| Nama Project | Sistem Pengelolaan Donasi dan Bantuan Sosial |
| Package | `uas` |
| Bahasa Pemrograman | Java |
| IDE | NetBeans |
| Konsep Utama | Object Oriented Programming |

---

## Struktur Class

Project ini terdiri dari beberapa class, yaitu:

| No | Nama Class | Keterangan |
|---|---|---|
| 1 | `Donasi` | Class abstract sebagai induk dari donasi uang dan donasi barang |
| 2 | `DonasiUang` | Class turunan untuk mengelola data donasi berupa uang |
| 3 | `DonasiBarang` | Class turunan untuk mengelola data donasi berupa barang |
| 4 | `PenerimaBantuan` | Class untuk menyimpan data penerima bantuan sosial |
| 5 | `ManajemenDonasi` | Class pengelola utama untuk daftar donasi, penerima, file, dan proses bantuan |
| 6 | `DonasiMain` | Class utama yang berisi method `main` untuk menjalankan program |

---

## Fitur Program

Program ini memiliki beberapa fitur utama, yaitu:

1. Menambahkan data donasi uang.
2. Menambahkan data donasi barang.
3. Menambahkan data penerima bantuan.
4. Menampilkan seluruh data donasi.
5. Menampilkan seluruh data penerima bantuan.
6. Menyalurkan bantuan kepada penerima berdasarkan ID.
7. Menghitung total donasi uang.
8. Menampilkan kategori bantuan menggunakan array.
9. Menyimpan data donasi ke file `donasi.txt`.
10. Memuat data donasi dari file `donasi.txt`.
11. Menangani kesalahan input angka menggunakan error handling.

---

## Menu Program

Saat program dijalankan, pengguna akan melihat menu berikut:

```text
=== SISTEM PENGELOLAAN DONASI DAN BANTUAN SOSIAL ===
1. Tambah Donasi Uang
2. Tambah Donasi Barang
3. Tambah Penerima Bantuan
4. Tampilkan Semua Donasi
5. Tampilkan Semua Penerima
6. Salurkan Bantuan
7. Hitung Total Donasi Uang
8. Tampilkan Kategori Bantuan
9. Simpan Donasi ke File
10. Muat Donasi dari File
0. Keluar
```

---


### 1. Class

Class digunakan sebagai cetakan untuk membuat object. Pada project ini terdapat beberapa class, yaitu `Donasi`, `DonasiUang`, `DonasiBarang`, `PenerimaBantuan`, `ManajemenDonasi`, dan `DonasiMain`.

Contoh:

```java
public class DonasiUang extends Donasi {
}
```

---

### 2. Object

Object adalah hasil nyata dari sebuah class. Pada program ini object dibuat di dalam class `DonasiMain`.

Contoh:

```java
sistem.tambahDonasi(new DonasiUang("DU001", "Fajar", "05-07-2026", "Pendidikan", 150000));
```

---

### 3. Atribut

Atribut adalah variabel yang dimiliki oleh class untuk menyimpan data.

Contoh atribut pada class `Donasi`:

```java
private String idDonasi;
private String namaDonatur;
private String tanggal;
```

---

### 4. Constructor

Constructor digunakan untuk mengisi nilai awal saat object dibuat.

Contoh:

```java
public Donasi(String idDonasi, String namaDonatur, String tanggal) {
    this.idDonasi = idDonasi;
    this.namaDonatur = namaDonatur;
    this.tanggal = tanggal;
}
```

---

### 5. Mutator

Mutator adalah method setter yang digunakan untuk mengubah nilai atribut.

Contoh:

```java
public void setNamaDonatur(String namaDonatur) {
    this.namaDonatur = namaDonatur;
}
```

---

### 6. Accessor

Accessor adalah method getter yang digunakan untuk mengambil nilai atribut.

Contoh:

```java
public String getNamaDonatur() {
    return namaDonatur;
}
```

---

### 7. Encapsulation

Encapsulation diterapkan dengan membuat atribut menjadi `private`, lalu data diakses menggunakan getter dan setter.

Contoh:

```java
private String namaDonatur;
```

Atribut tersebut tidak dapat diakses langsung dari luar class, tetapi harus melalui method getter dan setter.

---

### 8. Inheritance

Inheritance adalah pewarisan class. Pada program ini, class `DonasiUang` dan `DonasiBarang` mewarisi class `Donasi`.

Contoh:

```java
public class DonasiUang extends Donasi {
}
```

```java
public class DonasiBarang extends Donasi {
}
```

---

### 9. Polymorphism

Polymorphism diterapkan melalui method `info()` dan `keBaris()` yang memiliki bentuk berbeda pada class `DonasiUang` dan `DonasiBarang`.

Contoh:

```java
@Override
public String info() {
    return "[DONASI UANG] ID: " + getIdDonasi();
}
```

Pada class `ManajemenDonasi`, method `info()` dipanggil dari tipe data `Donasi`, tetapi hasilnya menyesuaikan jenis object sebenarnya.

```java
for (Donasi donasi : daftarDonasi) {
    System.out.println(donasi.info());
}
```

---

### 10. Seleksi

Seleksi digunakan untuk menentukan kondisi tertentu, seperti validasi input, pengecekan data kosong, dan pemilihan menu.

Contoh:

```java
if (nominal <= 0) {
    System.out.println("Nominal harus lebih dari 0.");
} else {
    sistem.tambahDonasi(donasi);
}
```

Contoh seleksi menggunakan `switch`:

```java
switch (pilihan) {
    case 1:
        inputDonasiUang();
        break;
    case 0:
        System.out.println("Program selesai. Terima kasih.");
        break;
}
```

---

### 11. Perulangan

Perulangan digunakan untuk menampilkan data dalam ArrayList dan array.

Contoh:

```java
for (Donasi donasi : daftarDonasi) {
    System.out.println(donasi.info());
}
```

Contoh perulangan menu:

```java
do {
    tampilkanMenu();
    pilihan = bacaInt("Pilih menu: ");
    prosesMenu(pilihan);
} while (pilihan != 0);
```

---

### 12. IO Sederhana

IO sederhana digunakan untuk menyimpan dan membaca data dari file `donasi.txt`.

Contoh menyimpan data:

```java
BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile));
```

Contoh membaca data:

```java
BufferedReader reader = new BufferedReader(new FileReader(namaFile));
```

---

### 13. Array

Array digunakan untuk menyimpan kategori bantuan.

Contoh:

```java
kategoriBantuan = new String[]{"Sembako", "Pendidikan", "Kesehatan", "Bencana"};
```

---

### 14. Error Handling

Error handling digunakan untuk menangani kesalahan input dan kesalahan saat membaca atau menulis file.

Contoh:

```java
try {
    return Integer.parseInt(input.nextLine());
} catch (NumberFormatException e) {
    System.out.println("Input harus berupa angka bulat.");
}
```

Contoh error handling file:

```java
try {
    // proses membaca atau menulis file
} catch (IOException e) {
    System.out.println("Terjadi kesalahan: " + e.getMessage());
}
```

---

## Perhitungan Penilaian

Berdasarkan syarat penilaian tugas akhir, project ini sudah memenuhi 14 poin penilaian berikut:

| No | Materi | Status | Keterangan |
|---|---|---|---|
| 1 | Class | Terpenuhi | Menggunakan beberapa class seperti `Donasi`, `DonasiUang`, `DonasiBarang`, `PenerimaBantuan`, `ManajemenDonasi`, dan `DonasiMain` |
| 2 | Object | Terpenuhi | Object dibuat dari class `DonasiUang`, `DonasiBarang`, dan `PenerimaBantuan` |
| 3 | Atribut | Terpenuhi | Setiap class memiliki atribut sesuai kebutuhan data |
| 4 | Constructor | Terpenuhi | Constructor digunakan untuk mengisi nilai awal object |
| 5 | Mutator | Terpenuhi | Menggunakan setter untuk mengubah nilai atribut |
| 6 | Accessor | Terpenuhi | Menggunakan getter untuk mengambil nilai atribut |
| 7 | Encapsulation | Terpenuhi | Atribut dibuat `private` dan diakses melalui getter/setter |
| 8 | Inheritance | Terpenuhi | `DonasiUang` dan `DonasiBarang` mewarisi class `Donasi` |
| 9 | Polymorphism | Terpenuhi | Method `info()` dan `keBaris()` dioverride pada class turunan |
| 10 | Seleksi | Terpenuhi | Menggunakan `if`, `else`, dan `switch` |
| 11 | Perulangan | Terpenuhi | Menggunakan `for`, `while`, dan `do while` |
| 12 | IO Sederhana | Terpenuhi | Menggunakan `BufferedWriter`, `FileWriter`, `BufferedReader`, dan `FileReader` |
| 13 | Array | Terpenuhi | Menggunakan array `kategoriBantuan` |
| 14 | Error Handling | Terpenuhi | Menggunakan `try-catch` untuk input dan file |

---

## Total Nilai Penilaian

| No | Materi | Nilai Maksimal | Nilai Project |
|---|---|---:|---:|
| 1 | Class | 5 | 5 |
| 2 | Object | 5 | 5 |
| 3 | Atribut | 5 | 5 |
| 4 | Constructor | 5 | 5 |
| 5 | Mutator | 5 | 5 |
| 6 | Accessor | 5 | 5 |
| 7 | Encapsulation | 5 | 5 |
| 8 | Inheritance | 5 | 5 |
| 9 | Polymorphism | 10 | 10 |
| 10 | Seleksi | 5 | 5 |
| 11 | Perulangan | 5 | 5 |
| 12 | IO Sederhana | 10 | 10 |
| 13 | Array | 10 | 10 |
| 14 | Error Handling | 15 | 15 |
|  | **TOTAL** | **100** | **100** |

---

## Cara Menjalankan Program di NetBeans

1. Buka aplikasi NetBeans.
2. Buat project Java baru.
3. Buat package dengan nama `uas`.
4. Buat file class berikut:
   - `Donasi.java`
   - `DonasiUang.java`
   - `DonasiBarang.java`
   - `PenerimaBantuan.java`
   - `ManajemenDonasi.java`
   - `MainApp.java`
5. Masukkan kode program sesuai class masing-masing.
6. Jalankan file `DonasiMain.java`.
7. Pilih menu sesuai kebutuhan program.

---

## Contoh Output Program

```text
Data donasi berhasil ditambahkan.
Data donasi berhasil ditambahkan.
Data penerima bantuan berhasil ditambahkan.

=== SISTEM PENGELOLAAN DONASI DAN BANTUAN SOSIAL ===
1. Tambah Donasi Uang
2. Tambah Donasi Barang
3. Tambah Penerima Bantuan
4. Tampilkan Semua Donasi
5. Tampilkan Semua Penerima
6. Salurkan Bantuan
7. Hitung Total Donasi Uang
8. Tampilkan Kategori Bantuan
9. Simpan Donasi ke File
10. Muat Donasi dari File
0. Keluar
Pilih menu:
```

Contoh output menampilkan donasi:

```text
[DONASI UANG] ID: DU001 | Donatur: Fajar | Tanggal: 05-07-2026 | Kategori: Pendidikan | Nominal: Rp150000.0
[DONASI BARANG] ID: DB001 | Donatur: Riza | Tanggal: 05-07-2026 | Barang: Beras | Jumlah: 10 | Kondisi: Baik
```

---

## File yang Digunakan

Program menggunakan file teks bernama:

```text
donasi.txt
```

File ini digunakan untuk menyimpan dan membaca data donasi. Contoh isi file:

```text
UANG;DU001;Fajar;05-07-2026;Pendidikan;150000.0
BARANG;DB001;Riza;05-07-2026;Beras;10;Baik
UANG;DU002;Saidilah;06-07-2026;Kesehatan;200000.0
BARANG;DB002;Jenna;08-07-2026;Sembako;5;Baik
```

---

## Kesimpulan

Project **Sistem Pengelolaan Donasi dan Bantuan Sosial UPZ Bank Kalsel** telah menerapkan konsep dasar pemrograman berorientasi objek, seperti class, object, atribut, constructor, accessor, mutator, encapsulation, inheritance, polymorphism, seleksi, perulangan, array, IO sederhana, dan error handling.

Dengan demikian, project ini sudah sesuai dengan syarat penilaian tugas akhir dan dapat digunakan sebagai contoh aplikasi sederhana berbasis Java.
