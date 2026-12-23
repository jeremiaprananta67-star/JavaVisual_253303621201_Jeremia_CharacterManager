# Tp3 - Character Manager (Java Visual SIH-6406)
Aplikasi ini adalah sistem manajemen karakter sederhana berbasis teks (Console-based Game Character Manager) yang dibangun menggunakan bahasa pemrograman Java. Proyek ini menerapkan prinsip Pemrograman Berorientasi Objek (OOP), khususnya enkapsulasi (Encapsulation) dengan pembatasan hak akses atribut menggunakan setter, getter, serta fungsi validasi nilai logika. Sistem juga mendukung kalkulasi otomatis status karakter (HP dan Attack) berdasarkan level serta fitur pelacakan kondisi hidup/mati karakter.

### Screenshot Output Terminal Tp3
Screenshot ini mendokumentasikan demo sebelumnya yang menampilkan hasil `isAlive()`. `Main.java` sekarang menjalankan demo CRUD v0.2.

![Screenshot output terminal Character Manager](screenshots/Bukti_Tp3.png)

### Analisis Bagian D
[JavaVisual_253303621201_Tp3_Jeremia Prananta Ginting](https://docs.google.com/document/d/1W_AvpZpeFZfFnyn94C3Iklg6yW3_5zbWQCIOwuFNOJY/edit?usp=sharing).


# Tp5 - Fitur Baru: Pencarian Karakter Terkuat (findStrongest)

1. Rasional / Alasan Fitur
Dalam pengembangan sebuah game atau sistem RPG, mengetahui entitas atau karakter mana yang memiliki statistik tertinggi (terkuat) merupakan fitur analisis data yang sangat krusial. Fitur findStrongest() ditambahkan untuk mempermudah sistem dalam menyaring karakter dengan daya serang (attackPower) paling mendominasi tanpa mengharuskan layer aplikasi melakukan pengurutan (sorting) manual di sisi luar.

2. Menjaga Prinsip OOP & Enkapsulasi
Defensive Design: Method mengembalikan satu objek Character tunggal atau nilai null apabila sistem belum memiliki data karakter sama sekali.
No Information Leakage: Struktur data internal ArrayList<Character> characterList milik CharacterManager tetap terkunci rapat di dalam class (private). Akses luar murni hanya mendapatkan hasil kalkulasi/pencarian objek spesifik tanpa diberi celah untuk memodifikasi atau menambah isi list secara ilegal.

### Fitur dan Bukti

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

# TP8 — Character Manager GUI dan Statistik Karakter
1. Aliran Data dan Penerapan MVC
Aliran data aplikasi dimulai dari Main.java, yang membuat objek Character dan menambahkan data karakter ke CharacterManager. Selanjutnya, Main.java mengambil daftar karakter melalui method getAllCharacters() dan mengirimkannya ke MainWindow untuk ditampilkan dalam antarmuka Java Swing. Dalam konsep MVC, package model bertanggung jawab terhadap data dan logika karakter, sedangkan MainWindow berperan sebagai bagian View yang menampilkan data kepada pengguna. Main.java mengatur proses inisialisasi dan menghubungkan Model dengan View, sementara statistik rata-rata level dihitung berdasarkan daftar karakter yang diterima oleh View.

2. Karakter Baru dan Alasan Pemilihan Tipe/Level
Dua karakter baru ditambahkan untuk memenuhi kebutuhan minimal lima karakter sekaligus memberikan variasi tipe dan level pada aplikasi. Srikandi — ARCHER, Level 2: Dipilih sebagai karakter pemanah dengan level awal yang relatif rendah untuk menunjukkan variasi statistik pada karakter yang masih berkembang. Bima — WARRIOR, Level 6: Dipilih sebagai karakter petarung dengan level lebih tinggi untuk memberikan perbandingan statistik dengan karakter berlevel rendah serta membantu menguji perhitungan rata-rata level. Penambahan karakter dengan tipe dan level yang berbeda memungkinkan aplikasi menampilkan data yang lebih bervariasi dan menguji apakah statistik rata-rata level dihitung berdasarkan seluruh karakter secara akurat.

### Sebelum Perubahan

Berikut tampilan sebelum daftar karakter dinamis dan statistik rata-rata ditambahkan:

![MainWindow sebelum perubahan TP8](screenshots/Sebelum_Tp8.png)

### Sesudah Perubahan

Berikut MainWindow setelah menampilkan lima karakter secara dinamis beserta statistik rata-rata level:

![MainWindow TP8 setelah perubahan: lima karakter dan statistik rata-rata level](screenshots/Sesudah_Tp8.png)

### Aliran Data dan MVC

`Main` menyiapkan data karakter melalui `CharacterManager`, yang bertindak sebagai bagian Model untuk mengelola koleksi. `Main` lalu mengambil salinan koleksi dengan `getAllCharacters()` dan meneruskannya ke constructor `MainWindow`. `MainWindow` berperan sebagai View: ia mengiterasi data tersebut untuk menampilkan lima karakter dan menghitung rata-rata level. Dengan demikian, pengelolaan data berada di Model, sedangkan penyajian antarmuka berada di View dan `Main` mengoordinasikan keduanya.

### Karakter Tambahan

- **Brisa — HEALER, level 6:** dipilih sebagai karakter pendukung dengan level lebih tinggi agar variasi tipe dan statistik di daftar lebih terlihat.
- **Raka — WARRIOR, level 2:** dipilih sebagai petarung pemula; levelnya yang rendah memberi kontras dengan karakter level tinggi seperti Brisa.

### Google Docs Bagian D — TP08

Analisis GUI dan MVC tersedia di [JavaVisual_Tp8_253303621201_Jeremia Prananta Ginting](https://docs.google.com/document/d/1jHux_H1N2GJDQ0PjGE_Viuxbh4arjsCe6VSF1TeBf5g/edit?usp=sharing). Dokumen dibagikan dengan akses **Anyone with the link — Viewer**.



# TP10 — Dokumentasi Pembaruan GUI & Manajemen Tema

## 1. Rasionalisasi Pemisahan Data Warna (AppTheme vs Character)
Penyimpanan data warna dikelola secara terpusat di dalam kelas `AppTheme` (atau `AppThema`) dan bukan di dalam kelas `Character` demi menjaga prinsip *Separation of Concerns* (Pemisahan Tanggung Jawab) pada arsitektur MVC. Kelas `Character` murni bertindak sebagai *Model* yang hanya bertanggung jawab atas logika data dan status internal karakter seperti nama, level, atau poin kesehatan. Jika warna dimasukkan ke dalam kelas `Character`, hal tersebut akan merusak enkapsulasi karena memaksa komponen *Model* untuk memahami elemen visual grafis yang merupakan ranah penuh dari komponen *View*. Dengan pendekatan ini, perubahan tema visual seluruh aplikasi di masa mendatang dapat dilakukan dengan cepat hanya melalui satu file konfigurasi saja tanpa berisiko merusak logika bisnis inti.

## 2. Daftar Properti Tambahan Visual dan Alasan Pemilihan
Untuk meningkatkan kualitas antarmuka dan pengalaman pengguna (UX), berikut adalah dua properti tambahan yang disematkan ke dalam kartu komponen GUI:

* **Restriksi Akses Karakter Pemula (`setEnabled(false)`)**
  * *Alasan:* Properti ini dipilih untuk memberikan indikasi visual yang kuat terhadap status kesiapan karakter. Karakter berlevel 1 dianggap sebagai entitas pemula (*trainee*) yang belum memiliki kapabilitas bertarung, sehingga komponen visualnya sengaja dinonaktifkan untuk menyimulasikan pembatasan akses interaksi dalam sistem permainan.
* **Mekanisme Informasi Melayang (`Dynamic HTML Tooltip`)**
  * *Alasan:* Properti ini diimplementasikan untuk mempertahankan estetika jendela aplikasi agar tetap bersih, minimalis, dan ringkas. Rincian status sekunder yang padat seperti daya tahan (`hitPoints`) dan daya serang (`attackPower`) dipindahkan ke dalam *hover tooltip* berformat HTML sehingga pengguna tetap dapat meninjau statistik mendalam tanpa membuat tata letak utama menjadi penuh sesak.

## Bagian B 
Sebelum dan Sesudah Cracter  di tambah kan 
### Sebelum
![sebelum menambahkan charcter ke dalam main minimal 6 character](Sebelum_Ditambah_Tp10.png)
### Sesudah
![sesudah menambahkan charcter ke dalam main minimal 6 character](Sesudah_Ditambah_Tp10.png)

### Pemisahan Tema

Warna disimpan di `AppTheme` agar seluruh tampilan memakai palet yang konsisten dan perubahan tema dapat dilakukan di satu tempat. `Character` adalah bagian Model yang menyimpan data serta aturan karakter, bukan detail presentasi seperti warna layar. Pemisahan ini menjaga Model tetap dapat digunakan tanpa Swing dan mencegah logika tampilan tersebar ke dalam data domain.

### Properti tambahan

- **Tooltip berisi deskripsi role, HP, dan ATK:** memberi detail tambahan saat pengguna mengarahkan kursor tanpa membuat kartu utama lebih padat.
- **Kartu level 1 dinonaktifkan:** menandai karakter pemula yang belum aktif dan membedakannya secara visual dari karakter siap pakai.

## Bagian B
Sebelum dan sesudah perubahan dari Tp8 menjadi Tp10
### Sebelum
![sebelum Perubahan](Sebelum_Perubahan_Tp10.png)
### Sesudah
![sesudah Perubahan](Sesudah_Perubahan_Tp10.png)

## Analisis Bagian D
Dokumen [JavaVisual_Tp10_253303621201_Jeremia Prananta Ginting](https://docs.google.com/document/d/1kFYJ89KQ0jCDAp9I0zqrmLfNLHgSvRVkQErF17qxKcU/edit?usp=sharing) memuat analisis lebih dari 500 kata tentang pola JavaBeans, JLabel opaque, ukuran dan layout Swing, pemisahan warna menurut MVC, serta logical font dan `deriveFont

### Struktur Folder Project
CharacterManager/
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
│                   ├── MainWindow.java
│                   └── AppTheme.java
│
├── screenshots/
│   ├── Bukti_Tp3.png
│   ├── Bukti_Tp5.png
│   ├── Sebelum_Tp8.png
│   └── Sesudah_Tp8.png
├── Sebelum_Ditambah_Tp10.png
├── Sebelum_Perubahan_Tp10.png
├── Sesudah_Ditambah_Tp10.png
├── Sesudah_Perubahan_Tp10.png
└── README.md


## Identitas Mahasiswa

Nama: Jeremia Prananta Ginting
NIM : 253303621201
Google Docs Bagian D :[JavaVisual_Tp10_253303621201_Jeremia Prananta Ginting](https://docs.google.com/document/d/1kFYJ89KQ0jCDAp9I0zqrmLfNLHgSvRVkQErF17qxKcU/edit?usp=sharing) memuat analisis lebih dari 500 kata tentang pola JavaBeans, JLabel opaque, ukuran dan layout Swing, pemisahan warna menurut MVC, serta logical font dan `deriveFont
