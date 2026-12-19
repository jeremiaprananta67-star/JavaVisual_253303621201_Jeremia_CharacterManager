# Tp3 - Character Manager (Java Visual SIH-6406)
Aplikasi ini adalah sistem manajemen karakter sederhana berbasis teks (Console-based Game Character Manager) yang dibangun menggunakan bahasa pemrograman Java. Proyek ini menerapkan prinsip Pemrograman Berorientasi Objek (OOP), khususnya enkapsulasi (Encapsulation) dengan pembatasan hak akses atribut menggunakan setter, getter, serta fungsi validasi nilai logika. Sistem juga mendukung kalkulasi otomatis status karakter (HP dan Attack) berdasarkan level serta fitur pelacakan kondisi hidup/mati karakter.

### Screenshot Output Terminal Tp3
Screenshot ini mendokumentasikan demo sebelumnya yang menampilkan hasil `isAlive()`. `Main.java` sekarang menjalankan demo CRUD v0.2.

![Screenshot output terminal Character Manager](screenshots/Bukti_Tp3.png)

# Tp5 - Fitur Baru: Pencarian Karakter Terkuat (findStrongest)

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

Analisis reference, primitive value, `static`, `equals()`, dan defensive copy tersedia di [Google Docs TP05 — JavaVisual_253303621201_Tp5_Jeremia Prananta Ginting](https://docs.google.com/document/d/1y3qjkZuXPOwjQetv4rzQx8yL6N2YSM8_k1-nL1p8JIY/edit?usp=sharing).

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
![sebelum menambahkan charcter ke dalam main minimal 6 character](screenshots/Sebelum_Ditambah_Tp10.png)
### Sesudah
![sesudah menambahkan charcter ke dalam main minimal 6 character](screenshots/Sesudah_Ditambah_Tp10.png)

### Pemisahan Tema

Warna disimpan di `AppTheme` agar seluruh tampilan memakai palet yang konsisten dan perubahan tema dapat dilakukan di satu tempat. `Character` adalah bagian Model yang menyimpan data serta aturan karakter, bukan detail presentasi seperti warna layar. Pemisahan ini menjaga Model tetap dapat digunakan tanpa Swing dan mencegah logika tampilan tersebar ke dalam data domain.

### Properti tambahan

- **Tooltip berisi deskripsi role, HP, dan ATK:** memberi detail tambahan saat pengguna mengarahkan kursor tanpa membuat kartu utama lebih padat.
- **Kartu level 1 dinonaktifkan:** menandai karakter pemula yang belum aktif dan membedakannya secara visual dari karakter siap pakai.

## Bagian B
Sebelum dan sesudah perubahan dari Tp8 menjadi Tp10
### Sebelum
![sebelum Perubahan](screenshots/Sebelum_Perubahan_Tp10.png)
### Sesudah
![sesudah Perubahan](screenshots/Sesudah_Perubahan_Tp10.png)

## Analisis Bagian D
Dokumen [JavaVisual_Tp10_253303621201_Jeremia Prananta Ginting](https://docs.google.com/document/d/1522bXuf7yOsX-QCsWwyEu4iOyNAfk8nZphUZzhaPkmo/edit?usp=sharing) memuat analisis lebih dari 500 kata tentang pola JavaBeans, JLabel opaque, ukuran dan layout Swing, pemisahan warna menurut MVC, serta logical font dan `deriveFont

# TP12 — Dokumentasi Pembaruan GUI, Manajemen Tema & Pengembangan Antarmuka Grafis Terstruktur (v0.5)
## Analisis Pemilihan Layout Antarmuka (v0.5)

### 1. Mengapa GridLayout (2x2) Dipilih untuk Panel Statistik?
* **Alasan Desain:** Panel statistik menyajikan 4 metrik ringkas informasi metadata aplikasi. `GridLayout(2, 2)` dipilih karena memaksa setiap grid component memiliki ukuran kotak yang seragam secara simetris, menghasilkan visual baris-kolom yang sangat rapi untuk widget data ringkas. Ketika aplikasi dilebarkan secara horizontal, grid akan meregang merata mengikuti dinamika ukuran jendela tanpa merusak struktur baris.

### 2. Mengapa Absolute Layout (setLayout(null)) Ditolak Keras?
* **Alasan Penolakan:** Absolute Layout mengharuskan penentuan koordinat piksel secara kaku via `setBounds()`. Desain ini ditolak karena **tidak responsif**. Ketika pengguna melakukan aksi memperbesar atau memperkecil jendela, komponen di dalam Absolute Layout akan tetap membeku di ukuran asalnya, memicu teks terpotong, atau menyisakan area kosong yang mati (*dead space*). Hal ini melanggar standardisasi *multi-platform GUI architecture*.

### 3. Mengapa FlowLayout Ditolak untuk Penempatan Kartu/Statistik?
* **Alasan Penolakan:** `FlowLayout` menyusun komponen secara menyamping (horizontal) dan otomatis turun ke bawah seperti baris teks mengetik jika ruang habis. Layout ini ditolak untuk panel daftar utama dan panel statistik karena tidak menjamin keseragaman lebar elemen. Jika dipakai pada daftar karakter, orientasi susunannya akan berantakan ke samping kanan alih-alih berbaris vertikal ke bawah yang konsisten sebagai "Daftar Kartu".

### 4. Struktur Panel Bersarang (Nested Panel Architecture)
Aplikasi ini dibangun menggunakan arsitektur panel bersarang (*nested panels*) yang tersusun secara hierarkis di dalam kontainer utama `JFrame` yang ber-layout `BorderLayout`. Pada bagian atas (`NORTH`), terdapat sebuah kontainer panel utama yang membungkus dua panel vertikal sekaligus, yaitu komponen judul label di sisi atas dan panel ringkasan statistik ber-layout `GridLayout` di sisi bawahnya. Area tengah (`CENTER`) diisi oleh `JScrollPane` yang mengisolasi komponen `cardPanel` ber-layout `GridLayout(0, 1)`, sehingga aliran komponen kartu karakter tersusun vertikal terpisah dari manajemen layout luar. Terakhir, bagian samping (`EAST`) dan bawah (`SOUTH`) masing-masing diisi oleh panel legenda (`BoxLayout`) dan status bar (`BorderLayout`) sebagai komponen independen yang berdiri sendiri.

### 5. Alasan Pemilihan Panel Tambahan & Layout yang Ditolak

*   **Panel Tambahan (Stats Panel dengan `GridLayout 2x2`):** Panel statistik ini dipilih untuk mengelompokkan metrik ringkas aplikasi (jumlah karakter, rata-rata level, status, dan karakter terkuat) ke dalam posisi grid yang simetris dan presisi. `GridLayout` menjamin setiap kotak ringkasan memiliki ukuran lebar dan tinggi yang seragam secara proporsional saat diletakkan di bawah header.
*   **Alasan Penolakan Absolute Layout (`setLayout(null)`):** Layout absolut ditolak karena sifatnya yang kaku dan tidak responsif. Jika menggunakan koordinat piksel tetap (`setBounds`), komponen tidak akan bisa menyesuaikan diri saat jendela aplikasi di-resize oleh pengguna di Windows, yang mengakibatkan teks terpotong atau menyisakan ruang kosong mati (*dead space*).
*   **Alasan Penolakan FlowLayout:** `FlowLayout` ditolak untuk panel statistik maupun panel daftar karakter karena sifat alirannya yang menyamping. Jika ruang horizontal menyempit, komponen akan bergeser ke bawah secara tidak beraturan, merusak visual baris-kolom statistik serta mematahkan orientasi vertikal kartu karakter yang seharusnya konsisten berbaris ke bawah.

### 6. Tabel Pengamatan Resize Jendela

Berikut adalah analisis komparatif antara prediksi teoritis tata letak layout dan hasil aktual saat jendela aplikasi dimanipulasi ukurannya pada sistem operasi Windows:

| Komponen Wilayah | Prediksi Perilaku Layout (Saat Jendela Diresize) | Hasil Aktual Pengamatan Lapangan | Kesesuaian (Sesuai / Tidak) |
| :--- | :--- | :--- | :--- |
| **NORTH** (Header & Stats) | Lebar panel akan melebar penuh mengikuti horizontal jendela, tetapi tinggi panel akan tetap konstan sesuai isi komponen internalnya. | Panel statistik meregang mulus ke kanan secara horizontal. Kotak grid 2x2 mempertahankan proporsi tingginya tanpa merusak teks judul di atasnya. | Sesuai |
| **CENTER** (Cards List) | Mengisi sisa ruang kosong utama. Saat ditarik melebar, kartu memanjang ke kanan. Saat dikecilkan secara vertikal melewati batas tinggi pref, `JScrollPane` memunculkan scrollbar. | Kartu ber-GridLayout melebar secara horizontal mengisi ruang tengah. Saat tinggi jendela diperkecil, batang penggulung (*vertical scrollbar*) otomatis muncul di sisi kanan. | Sesuai |
| **EAST** (Legenda Role) | Tinggi panel akan memanjang mengikuti tinggi jendela. Lebar panel akan tetap statis mengikuti ukuran komponen terlebar di dalam `BoxLayout`. | Komponen label role tetap berada di tengah (`CENTER_ALIGNMENT`). `Box.createVerticalGlue()` sukses mendorong sisa ruang kosong ke bawah, menjaga susunan tetap rapi. | Sesuai |
| **SOUTH** (Status Bar) | Tetap mengunci posisi di bagian terbawah jendela. Teks sistem akan merapat ke kiri (`WEST`) dan teks versi `"v0.5"` akan merapat penuh ke sudut kanan (`EAST`). | Panel status bar tetap berada di dasar frame. Teks info dan versi terpisah secara otomatis ke ujung kiri dan kanan berkat sifat pembagian wilayah `BorderLayout`. | Sesuai |

## Screenshot Output Terminal ap16
1. Ukuran Awal (Default Window Size):
   ![Ukuran Awal](Ukuran_Perubahan.png)

2. Jendela Dilebarkan (Maximized / Resized Large):
   ![Jendela Dilebarkan](Ukuran_Diperbesar.png)

3. Jendela Dikecilkan (Minimized / Vertikal Scrollbar Aktif):
   ![Jendela Dikecilkan](Ukuran_Perubahan.png)

## Wireframe MainWindow v0.5
+------------------------------------------------------------------+
| JPanel header — BorderLayout.NORTH                               |
|   JLabel judul                                                   |
|   JPanel statistik — GridLayout(2, 2)                             |
+-----------------------------------------------+------------------+
| JScrollPane — BorderLayout.CENTER             | JPanel legenda   |
|   JPanel kartu karakter                       | BorderLayout.EAST|
|   GridLayout(0, 1)                             | BoxLayout Y_AXIS|
|                                               |                  |
+-----------------------------------------------+------------------+
| JPanel status — BorderLayout.SOUTH                               |
|   BorderLayout: status kiri, versi kanan                         |
+------------------------------------------------------------------+


Panel utama menggunakan `BorderLayout`: header berada di utara, daftar kartu yang dapat digulir di tengah, legenda role di timur, dan status di selatan. Daftar karakter memakai `GridLayout(0, 1)` agar kartu tersusun satu kolom; legenda memakai `BoxLayout` pada sumbu Y agar chip role tersusun vertikal. Bar status memakai `BorderLayout`, dengan informasi status di kiri dan versi di kanan. Saat jendela dilebarkan, kedua label tetap menempel di sisi masing-masing dan ruang tambahan berada di antara keduanya; konstanta versi yang sama juga dipakai pada judul jendela.

Diagram wireframe di atas menunjukkan header dengan ringkasan statistik, daftar kartu yang dapat digulir, legenda role, dan bar status. Struktur panel bersarang terdiri atas `headerArea` yang menampung baris judul dan panel statistik; panel statistik membagi empat metrik dalam `GridLayout(2, 2)`. Area daftar membungkus panel kartu di dalam `holder` lalu `JScrollPane`, sedangkan legenda memakai `BoxLayout` vertikal. Panel luar menggunakan `BorderLayout` agar header, daftar, legenda, dan status menempati wilayah yang terpisah.

Praktik TP12 menyempurnakan `MainWindow` v0.5 dengan menampilkan pesan status di sisi kiri bar bawah dan label versi di sisi kanan. Keduanya ditempatkan menggunakan `BorderLayout`, sehingga ketika jendela dilebarkan, label tetap berada di ujung masing-masing dan ruang tambahan mengisi bagian tengah. Nilai versi diambil dari satu konstanta `APP_VERSION` yang digunakan bersama oleh judul jendela dan label versi agar keduanya tidak berbeda. Bar status memakai `FONT_MONO` dan `TEXT_MUTED` agar tampil konsisten dengan tema aplikasi.

Panel statistik baru ditempatkan di bawah baris judul dan menggunakan `GridLayout(2, 2)` untuk menampilkan total karakter, rata-rata level, level tertinggi, dan jumlah variasi role dalam empat sel seragam. `GridLayout` dipilih karena setiap metrik mendapat ruang konsisten sehingga mudah dipindai. `FlowLayout` ditolak untuk panel ini karena ukuran dan pembungkusan komponennya mengikuti teks, sehingga ringkasan tidak tersusun sebagai kisi yang tetap. Daftar pengujian di `Main.java` memuat delapan karakter dengan variasi role dan level agar scrollbar serta statistik dapat diamati.

Screenshot jendela dilebarkan dan jendela dikecilkan hingga scrollbar tampak: **belum tersedia**.

| Ukuran jendela                     | Prediksi                                                                                        | Hasil pengamatan                                                                                                 |
| ---------------------------------- | ----------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| Ukuran awal (`pack()`)             | Status di kiri, `v0.5` di kanan; daftar delapan kartu dapat digulir.                            | Terlihat pada screenshot setelah panel statistik: versi di kanan, status di kiri, dan scrollbar ada.             |
| Dilebarkan                         | Kedua label bar status tetap di ujung kiri dan kanan; ruang tambahan berada di antara keduanya. | Belum diamati; screenshot ukuran lebar belum tersedia.                                                           |
| Dikecilkan hingga scrollbar tampak | Scrollbar vertikal terlihat pada daftar; legenda dan bar status tetap di wilayah masing-masing. | Scrollbar tampak pada screenshot yang ada, tetapi perilaku khusus setelah jendela dikecilkan belum diverifikasi. |

Praktik TP12 menyempurnakan `MainWindow` v0.5 dengan menampilkan pesan status di sisi kiri bar bawah dan label versi di sisi kanan. Keduanya ditempatkan menggunakan `BorderLayout`, sehingga ketika jendela dilebarkan, label tetap berada di ujung masing-masing dan ruang tambahan mengisi bagian tengah. Nilai versi diambil dari satu konstanta `APP_VERSION` yang digunakan bersama oleh judul jendela dan label versi agar keduanya tidak berbeda. Bar status memakai `FONT_MONO` dan `TEXT_MUTED` agar tampil konsisten dengan tema aplikasi.

### Google Docs Bagian D
Analisis Bagian D TP12 tersedia di [JavaVisual_Tp12_253303621201_Jeremia Prananta Ginting](https://docs.google.com/document/d/1SfIMGmkid2Spuj5xicZQ5YpW4DVkPNjFD8bjE1vVObg/edit?usp=sharing).

## TP14-AP19 Dokumentasi Form Input, Validasi Berlapis & Pengujian Interaktif
# 1. Screenshot Hasil Pengujian Form GUI
1. **Validasi Error Nama Kosong (Border Merah & Fokus Kembali):**
   ![Error Nama Kosong](./Eror_Nama_kosong.png)

2. **Validasi Error Nama Duplikat (Pengecekan Keunikan via `isNameTaken()`):**
   ![Error Nama Duplikat](./Eror_Nama_Duplikat.png)

3. **Sukses Menambahkan Karakter Baru (Kartu Muncul & Statistik Ter-update):**
   ![Sukses Tambah Karakter](./Tambah_karakter.png)

---

## 2. Mekanisme Mini-Challenge & Aturan Validasi Baru
* **Mini-Challenge (Batasan Level `MAGE` Maksimal 60 — Lapisan Model):**
  Aturan bahwa karakter bertipe `MAGE` tidak boleh memiliki level di atas 60 diletakkan sepenuhnya pada konstruktor dan `setLevel()` di kelas `Character`. Ketika kondisi dilanggar, Model melempar `IllegalArgumentException` yang langsung ditangkap oleh blok `try-catch` pada `CharacterFormPanel` untuk ditampilkan di label error tanpa perlu mengubah struktur kode form.
* **Aturan Tambahan 1 — Larangan Kata Terlarang Sistem (`Admin`, `System`, `GM`) di Model (`Character.java`):**
  *Alasan:* Aturan ini menjaga integritas data domain agar tidak ada karakter yang menyerupai identitas pengelola sistem, baik saat dibuat lewat antarmuka GUI maupun lewat kode backend.
* **Aturan Tambahan 2 — Batas Maksimal Kapasitas Daftar 20 Karakter di Model (`CharacterManager.java`):**
  *Alasan:* Pengelolaan batas ukuran koleksi (`characterList`) merupakan tanggung jawab langsung pengelola data (`CharacterManager`), sehingga pembatasan slot tetap konsisten dari mana pun method `addCharacter()` dipanggil.

---

## 3. Tabel Pengujian Validasi (Bagian B) & Catatan Perbaikan

| No | Input (Nama, Role, Level) | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap | Catatan Perbedaan & Tindakan Perbaikan |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `""` (kosong), `WARRIOR`, `5` | Ditolak dengan pesan nama wajib diisi, border merah, fokus ke field nama | Muncul `⚠ Nama karakter wajib diisi!`, border merah, fokus kembali ke field nama | **View** (`CharacterFormPanel.validateName`) | Sesuai harapan. Tidak diperlukan perbaikan. |
| 2 | `"Al"`, `ARCHER`, `10` | Ditolak karena panjang nama kurang dari 3 karakter | Muncul `⚠ Panjang nama harus antara 3 hingga 20 karakter!` | **View** (`CharacterFormPanel.validateName`) | Sesuai harapan. Tidak diperlukan perbaikan. |
| 3 | `"Srikandi@99"`, `HEALER`, `12` | Ditolak karena mengandung simbol `@` | Muncul `⚠ Format nama hanya boleh berisi huruf, angka, spasi, atau underscore!` | **View** (`CharacterFormPanel.validateName`) | Sesuai harapan. Tidak diperlukan perbaikan. |
| 4 | `"Arjuna"`, `WARRIOR`, `15` | Ditolak karena nama sudah terdaftar (cek *case-insensitive*) | Muncul `⚠ Nama 'Arjuna' sudah digunakan oleh karakter lain!` | **View** (`CharacterFormPanel` + `isNameTaken`) | Awalnya pengecekan memakai `equals()` yang sensitif huruf besar/kecil sehingga `"arjuna"` sempat lolos; diperbaiki dengan `equalsIgnoreCase()`. |
| 5 | `"Gandalf"`, `MAGE`, `61` | Ditolak oleh Model karena MAGE maksimal level 60 | Muncul `⚠ Role MAGE tidak boleh memiliki level di atas 60!` | **Model** (`Character` Constructor) | Sesuai harapan. Pesan Model otomatis tampil di form tanpa mengubah `CharacterFormPanel`. |
| 6 | `"Gandalf"`, `MAGE`, `60` | Diterima karena tepat di batas maksimal level MAGE (`60`) | Karakter tampil di daftar kartu, statistik ter-update, form ter-reset | **Lolos Validasi** (View & Model) | Sesuai harapan. Tidak diperlukan perbaikan. |
| 7 | `"Admin"`, `WARRIOR`, `25` | Ditolak karena menggunakan nama cadangan sistem | Muncul `⚠ Nama 'Admin' dicadangkan oleh sistem!` | **Model** (`Character` Constructor) | Sesuai harapan. Tidak diperlukan perbaikan. |
| 8 | `"  Srikandi  "`, `ARCHER`, `20` | Spasi di awal/akhir dipangkas (`trim()`), karakter diterima | Tersimpan sebagai `"Srikandi"` di daftar dan rata-rata level diperbarui | **Lolos Validasi** (View & Model) | Sesuai harapan. Tidak diperlukan perbaikan. |
| 9 | `"Ksatria21"`, `WARRIOR`, `50` (saat list berisi 20 karakter) | Ditolak karena kapasitas daftar penuh (maksimal 20) | Muncul `⚠ Kapasitas daftar penuh! Maksimal 20 karakter.` | **Model** (`CharacterManager.addCharacter`) | Sesuai harapan. Tidak diperlukan perbaikan. |
| 10 | `"Budi"`, `MAGE`, `150` (diketik manual pada `JSpinner`) | Ditolak karena level di luar rentang `1–99` | Muncul `⚠ Level tidak valid! Masukkan angka bulat 1–99.` | **View** (`JSpinner.commitEdit`) | Sebelumnya nilai ketikan manual pada spinner tidak terbaca; diperbaiki dengan memanggil `spnLevel.commitEdit()` sebelum mengambil nilai. |

---

## 4. Analisis Kompromi Arsitektur Sementara (MVC)
Pada tahap pengembangan ini, penanganan aksi tombol pada `CharacterFormPanel` masih menggunakan `ActionListener` minimal berbasis lambda yang langsung memanggil `manager.addCharacter()` serta callback `Runnable` untuk memicu `refreshList()` di `MainWindow`. Pendekatan ini merupakan kompromi sementara agar integrasi antara form input dan pembaruan tampilan dapat berjalan ringkas tanpa menambah lapisan kelas Controller terpisah. Meskipun secara fungsional efektif, pemanggilan `CharacterManager` secara langsung dari dalam komponen View membuat `CharacterFormPanel` memiliki ketergantungan (*coupling*) terhadap struktur Model. Pada tahap pengembangan berikutnya, logika alur penambahan dan pembaruan daftar ini idealnya dipindahkan ke kelas Controller khusus agar pemisahan tanggung jawab (*Separation of Concerns*) dalam pola MVC benar-benar murni.

## Screenshot Output Terminal ap19
### Sebelum
![Screenshot AP19 sesudah perubahan](./Bukti_Ap_19sesudah.png)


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
├── Ukuran_Awal.png
├── Ukuran_Diperbesar.png
├── Ukuran_Perubahan.png
└── README.md

## Identitas Mahasiswa

Nama: Jeremia Prananta Ginting
NIM : 253303621201
Google Docs Bagian D : [JavaVisual_Tp12_253303621201_Jeremia Prananta Ginting](https://docs.google.com/document/d/1SfIMGmkid2Spuj5xicZQ5YpW4DVkPNjFD8bjE1vVObg/edit?usp=sharing).
