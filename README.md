## Tp3 - Character Manager (Java Visual SIH-6406)
Aplikasi ini adalah sistem manajemen karakter sederhana berbasis teks (Console-based Game Character Manager) yang dibangun menggunakan bahasa pemrograman Java. Proyek ini menerapkan prinsip Pemrograman Berorientasi Objek (OOP), khususnya enkapsulasi (Encapsulation) dengan pembatasan hak akses atribut menggunakan setter, getter, serta fungsi validasi nilai logika. Sistem juga mendukung kalkulasi otomatis status karakter (HP dan Attack) berdasarkan level serta fitur pelacakan kondisi hidup/mati karakter.

### Screenshot Output Terminal Tp3
Screenshot ini mendokumentasikan demo sebelumnya yang menampilkan hasil `isAlive()`. `Main.java` sekarang menjalankan demo CRUD v0.2.

![Screenshot output terminal Character Manager](screenshots/Bukti_Tp3.png)

### Analisis Bagian D
[JavaVisual_253303621201_Tp3_Jeremia Prananta Ginting](https://docs.google.com/document/d/1W_AvpZpeFZfFnyn94C3Iklg6yW3_5zbWQCIOwuFNOJY/edit?usp=sharing).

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
![Screenshot output terminal Character Manager](screenshots/Bukti_Tp5.png)

### Fitur Analitik Bagian C

`CharacterManager.countByType(CharacterType type)` menghitung jumlah karakter untuk tipe yang diminta dan hanya mengembalikan `int`, bukan `ArrayList` internal. Ini menjaga encapsulation: pemanggil dapat membaca ringkasan tanpa memperoleh akses untuk mengubah koleksi manager. Method memiliki Javadoc, dan `Main` mencetak jumlah karakter `WARRIOR`.

### Analisis Bagian D
Analisis reference, primitive value, `static`, `equals()`, dan defensive copy tersedia di [Google Docs TP05 — JavaVisual_253303621201_Tp5_Jeremia Prananta Ginting](https://docs.google.com/document/d/1s2TC42Jz8gNBE-e-C2GlR1dI2ByVYUHg3CgZONLtb44/edit?usp=sharing).

## TP8 — Character Manager GUI dan Statistik Karakter

### Screenshot MainWindow

Sebelum perubahan (tiga karakter, belum ada statistik rata-rata):
![MainWindow sebelum perubahan TP8](Sebelum_Tp8.png)

Sesudah perubahan (minimal lima karakter dan statistik rata-rata level):
![MainWindow TP8 sesudah perubahan](Sesudah_Tp8.png)

### Aliran Data dan Penerapan MVC

`Main` membuat objek `Character` dan menambahkannya melalui `CharacterManager`, sehingga pengelolaan koleksi berada pada lapisan Model. `Main` kemudian mengambil salinan daftar karakter melalui `getAllCharacters()` dan meneruskannya ke `MainWindow`. `MainWindow` sebagai View melakukan loop untuk membuat JLabel karakter serta menghitung dan menampilkan rata-rata level; `Main` berperan mengoordinasikan Model dan View.

### Karakter Baru

- **Brisa — HEALER, level 6:** dipilih sebagai pendukung berlevel tinggi agar variasi tipe dan statistik pada daftar terlihat jelas.
- **Raka — WARRIOR, level 2:** dipilih sebagai petarung pemula agar ada kontras level yang menantang perhitungan rata-rata.

### Google Docs Bagian D — TP08

Analisis GUI dan MVC tersedia di [JavaVisual_Tp8_253303621201_Jeremia Prananta Ginting](https://docs.google.com/document/d/1jHux_H1N2GJDQ0PjGE_Viuxbh4arjsCe6VSF1TeBf5g/edit?usp=sharing). Dokumen dibagikan dengan akses **Anyone with the link — Viewer**.


### Struktur Folder Project
CharacterManager/
├── screenshots/
│ 
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterManager.java
│               │   └── CharacterType.java
│               └── view/
│                   ├── AppTheme.java
│                   └── MainWindow.java
│ 
├── Sebelum_Tp8.png
├── Sesudah_Tp8.png
└── README.md

## Identitas Mahasiswa

Nama: Jeremia Prananta Ginting
NIM : 253303621201
Google Docs Bagian D : [JavaVisual_Tp8_253303621201_Jeremia Prananta Ginting](https://docs.google.com/document/d/1522bXuf7yOsX-QCsWwyEu4iOyNAfk8nZphUZzhaPkmo/edit?usp=sharing)