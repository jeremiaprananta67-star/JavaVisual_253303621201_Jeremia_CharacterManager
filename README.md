# Character Manager - TP3/AP6 (Java Visual SIH-6406)

Repository ini berisi implementasi fondasi model dan pengelolaan koleksi karakter berbasis Java console. CharacterManager menerapkan encapsulation untuk menyimpan ArrayList internal, pencarian dan penghapusan berdasarkan nama, filter berdasarkan tipe, statistik level, serta pengujian reference dan defensive copy.

## Screenshot Output Terminal AP6

![Screenshot output terminal AP6](Bukti_Ap_6.png)

## Struktur Project

```text
CharacterMaager_/
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               └── model/
│                   ├── Character.java
│                   ├── CharacterManager.java
│                   └── CharacterType.java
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
