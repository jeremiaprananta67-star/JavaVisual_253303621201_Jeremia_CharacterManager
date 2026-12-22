<<<<<<< HEAD
# Character Manager - TP3/AP6 (Java Visual SIH-6406)

Repository ini berisi implementasi fondasi model dan pengelolaan koleksi karakter berbasis Java console. CharacterManager menerapkan encapsulation untuk menyimpan ArrayList internal, pencarian dan penghapusan berdasarkan nama, filter berdasarkan tipe, statistik level, serta pengujian reference dan defensive copy.

## Screenshot Output Terminal AP6

![Screenshot output terminal AP6](Bukti_Ap_6.png)

## Struktur Project

```text
CharacterMaager_/
=======
## Tp3 - Character Manager (Java Visual SIH-6406)
Aplikasi ini adalah sistem manajemen karakter sederhana berbasis teks (Console-based Game Character Manager) yang dibangun menggunakan bahasa pemrograman Java. Proyek ini menerapkan prinsip Pemrograman Berorientasi Objek (OOP), khususnya enkapsulasi (Encapsulation) dengan pembatasan hak akses atribut menggunakan setter, getter, serta fungsi validasi nilai logika. Sistem juga mendukung kalkulasi otomatis status karakter (HP dan Attack) berdasarkan level serta fitur pelacakan kondisi hidup/mati karakter.

### Screenshot Output Terminal Tp3
Screenshot ini mendokumentasikan demo sebelumnya yang menampilkan hasil `isAlive()`. `Main.java` sekarang menjalankan demo CRUD v0.2.

![Screenshot output terminal Character Manager](Bukti_Tp3.png)

## Tp5 - Fitur Baru: Pencarian Karakter Terkuat (findStrongest)

1. Rasional / Alasan Fitur
Dalam pengembangan sebuah game atau sistem RPG, mengetahui entitas atau karakter mana yang memiliki statistik tertinggi (terkuat) merupakan fitur analisis data yang sangat krusial. Fitur findStrongest() ditambahkan untuk mempermudah sistem dalam menyaring karakter dengan daya serang (attackPower) paling mendominasi tanpa mengharuskan layer aplikasi melakukan pengurutan (sorting) manual di sisi luar.

2. Menjaga Prinsip OOP & Enkapsulasi
Defensive Design: Method mengembalikan satu objek Character tunggal atau nilai null apabila sistem belum memiliki data karakter sama sekali.
No Information Leakage: Struktur data internal ArrayList<Character> characterList milik CharacterManager tetap terkunci rapat di dalam class (private). Akses luar murni hanya mendapatkan hasil kalkulasi/pencarian objek spesifik tanpa diberi celah untuk memodifikasi atau menambah isi list secara ilegal.

## TP5 — Fitur dan Bukti

TP5 menambahkan pengelolaan koleksi karakter dan analitik:

- `Character.equals()` membandingkan nama secara case-sensitive; `hashCode()` mengikuti atribut nama.
- `CharacterManager` menyediakan tambah, cari, hapus, hitung total, dan `getAllCharacters()` yang mengembalikan defensive copy.
- `Main` menguji penolakan nama duplikat, CRUD dasar, rata-rata level (termasuk manager kosong), pencarian berdasarkan tipe, dan eksperimen reference/list salinan.
- `getAverageLevel()` menghindari pembagian nol dan mengembalikan `0` saat koleksi kosong.
- `findByType(CharacterType type)` mengembalikan list baru berisi karakter bertipe yang diminta.
### Bukti Output CRUD dan Eksperimen Reference

Screenshot berikut menunjukkan output program, termasuk penghapusan, statistik, dan eksperimen reference:
![Screenshot output terminal Character Manager](Bukti_Tp5.png)

### Fitur Analitik Bagian C

`CharacterManager.countByType(CharacterType type)` menghitung jumlah karakter untuk tipe yang diminta dan hanya mengembalikan `int`, bukan `ArrayList` internal. Ini menjaga encapsulation: pemanggil dapat membaca ringkasan tanpa memperoleh akses untuk mengubah koleksi manager. Method memiliki Javadoc, dan `Main` mencetak jumlah karakter `WARRIOR`.

### Analisis Bagian D

Analisis reference, primitive value, `static`, `equals()`, dan defensive copy tersedia di [Google Docs TP05 — JavaVisual_253303621201_Tp5_Jeremia Prananta Ginting](https://docs.google.com/document/d/1y3qjkZuXPOwjQetv4rzQx8yL6N2YSM8_k1-nL1p8JIY/edit?usp=sharing).

### Struktur Folder Project
CharacterManager/
>>>>>>> origin/sprint-2-theming
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               └── model/
│                   ├── Character.java
│                   ├── CharacterManager.java
│                   └── CharacterType.java
<<<<<<< HEAD
├── Bukti_Ap_3.png
├── Bukti_Ap_6.png
└── README.md
```

## Fitur AP6

- `Character.equals()` membandingkan nama karakter sehingga dua object terpisah dengan nama yang sama dianggap duplikat untuk aturan manager.
- `CharacterManager` mendukung penambahan, pencarian, penghapusan, total karakter, daftar karakter, rata-rata level, dan pencarian berdasarkan tipe.
- Nama duplikat ditolak. `getAverageLevel()` mengembalikan `0` ketika tidak ada karakter.
- `getAllCharacters()` mengembalikan salinan ArrayList, sehingga perubahan pada struktur daftar hasil tidak langsung mengubah daftar internal.

### Fitur Analitik Rancangan Sendiri: `findStrongest()`

`findStrongest()` mengembalikan karakter dengan `attackPower` terbesar, atau `null` jika manager kosong. Method ini disertai Javadoc dan rasional untuk menyediakan ringkasan karakter terkuat tanpa memaksa pemanggil melakukan pencarian dan perbandingan manual. Method tidak mengekspos ArrayList internal sehingga struktur koleksi tetap terlindungi oleh encapsulation.

## Identitas Mahasiswa

- Nama lengkap: Jeremia Prananta Ginting
- NIM: 253303621201

## Bagian D - Reference dan Rancangan

- [Google Docs Bagian D Tp5](https://docs.google.com/document/d/1s2TC42Jz8gNBE-e-C2GlR1dI2ByVYUHg3CgZONLtb44/edit?usp=sharing)
- [Google Docs Bagian D Tp3](https://docs.google.com/document/d/1W_AvpZpeFZfFnyn94C3Iklg6yW3_5zbWQCIOwuFNOJY/edit?usp=sharing)
=======
├── Bukti_Tp3.png
├── Bukti_Tp5.png
└── README.md

## Identitas Mahasiswa

Nama: Jeremia Prananta Ginting
NIM : 253303621201
Google Docs Bagian D :[Google Docs TP05 — JavaVisual_253303621201_Tp5_Jeremia Prananta Ginting](https://docs.google.com/document/d/1y3qjkZuXPOwjQetv4rzQx8yL6N2YSM8_k1-nL1p8JIY/edit?usp=sharing)
>>>>>>> origin/sprint-2-theming
