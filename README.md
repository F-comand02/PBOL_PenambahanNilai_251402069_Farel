# PBOL - Penambahan Nilai

Repository ini berisi tiga program Java untuk menyelesaikan soal-soal
dasar pemrograman berorientasi objek. Setiap program dibuat dengan struktur
kelas yang rapi dan mudah dipahami.

## Daftar Program

| File | Deskripsi |
| --- | --- |
| `Soal1FYH.java` | Menghitung total belanja warung kopi, diskon 10%, dan total pembayaran |
| `Soal2FYH.java` | Menghitung rata-rata, nilai tertinggi, nilai terendah, dan status kuis |
| `Soal3FYH.java` | Menghitung biaya parkir motor beserta total pendapatan |

## Detail Soal

### Soal 1 - Kasir Warung Kopi

- Harga kopi: **Rp5.000**
- Harga teh: **Rp3.000**
- Diskon: **10%** jika total belanja mencapai **Rp50.000**
- Jumlah barang divalidasi agar tidak berupa angka negatif

### Soal 2 - Nilai Kuis Andi

Program mengolah nilai kuis berikut:

```text
70, 85, 90, 60, 75
```

Program menampilkan:

- Rata-rata nilai
- Nilai tertinggi
- Nilai terendah
- Status `Lulus` jika rata-rata minimal 70
- Status `Remedial` jika rata-rata kurang dari 70

### Soal 3 - Tarif Parkir Kampus

- Tarif jam pertama: **Rp3.000**
- Tarif jam berikutnya: **Rp2.000**
- Biaya maksimum per hari: **Rp15.000**
- Durasi motor yang dihitung: **1, 4, dan 10 jam**

## Persyaratan

- Java Development Kit (JDK) 8 atau versi yang lebih baru
- Terminal atau Command Prompt

## Cara Menjalankan

Masuk ke folder repository, lalu compile semua file Java:

```powershell
New-Item -ItemType Directory -Force bin
javac -d bin Soal1FYH.java Soal2FYH.java Soal3FYH.java
```

Jalankan program yang diinginkan:

```powershell
java -cp bin Soal1FYH
java -cp bin Soal2FYH
java -cp bin Soal3FYH
```

Untuk `Soal1FYH`, masukkan jumlah kopi dan teh sesuai petunjuk di terminal.

Hasil kompilasi disimpan di folder `bin/`. Folder tersebut sudah ditambahkan
ke `.gitignore`, sehingga file `.class` tidak akan dikirim ke GitHub.

## Struktur Folder

```text
TUGASPBOLNIHBOS/
├── bin/
├── Soal1FYH.java
├── Soal2FYH.java
├── Soal3FYH.java
└── README.md
```

## Identitas

- Nama: **Farel**
- NIM: **251402069**
- Mata Kuliah: **Praktikum PBOL**
