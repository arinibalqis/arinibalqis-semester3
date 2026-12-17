# Character Manager — TP3 sampai TP5

Mata Kuliah: Pemrograman Java  
Nama: Arini Balqis  
NIM: 253303621263  

## Deskripsi Project

Character Manager adalah aplikasi sederhana berbasis Java untuk mengelola data karakter. Project ini menerapkan konsep Object-Oriented Programming (OOP), seperti encapsulation, constructor, enum, method, dan pengelolaan koleksi menggunakan ArrayList.

## TP3 — Character Manager Sprint #1

### Fitur yang dibuat

1. `CharacterType` sebagai enum yang berisi WARRIOR, MAGE, ARCHER, dan ASSASSIN.
2. Class `Character` untuk menyimpan informasi karakter.
3. Dua constructor, yaitu constructor tanpa parameter dan constructor dengan parameter.
4. Atribut menggunakan access modifier `private`.
5. Getter dan setter untuk mengakses serta mengubah data.
6. Validasi agar mana, level, attack, dan hit points tidak memiliki nilai yang tidak diperbolehkan.
7. Method `isAlive()` untuk memeriksa apakah karakter masih hidup.
8. Method `toString()` untuk menampilkan informasi karakter.
9. Method `equals()` untuk membandingkan karakter berdasarkan nama.

### Konsep OOP

Encapsulation diterapkan dengan menjadikan atribut sebagai `private` dan menyediakan getter serta setter. Validasi dilakukan melalui setter agar perubahan data tetap sesuai aturan.

## TP5 — Character Manager Sprint #2

### Fitur yang dibuat

1. `addCharacter()` untuk menambahkan karakter.
2. `findByName()` untuk mencari karakter berdasarkan nama.
3. `removeCharacter()` untuk menghapus karakter.
4. `getTotalCharacters()` untuk menghitung jumlah karakter.
5. `getAllCharacters()` untuk mengembalikan salinan daftar karakter.
6. `getAverageLevel()` untuk menghitung rata-rata level.
7. `findByType()` untuk mencari karakter berdasarkan tipe.
8. `findStrongest()` untuk mencari karakter dengan attack tertinggi.

### Pengujian

Pengujian dilakukan melalui class `Main.java`, meliputi penambahan karakter, penolakan nama duplikat, pencarian, penghapusan, perhitungan rata-rata level, pencarian berdasarkan tipe, pencarian karakter terkuat, dan defensive copy.

### Fitur tambahan: findStrongest()

Method `findStrongest()` digunakan untuk mencari karakter dengan nilai attack tertinggi. Method mengembalikan `null` apabila daftar karakter masih kosong.

Fitur ini dibuat untuk membantu mengetahui karakter yang memiliki nilai attack paling tinggi tanpa harus memeriksa daftar secara manual.

### Defensive Copy

Method `getAllCharacters()` mengembalikan objek daftar baru menggunakan `new ArrayList<>(characters)`. Dengan demikian, perubahan pada daftar hasil pemanggilan method tidak mengubah daftar internal milik `CharacterManager`.

## Struktur Project

```text
JavaCHARACTERMANAGER/
├── src/
│   └── com/unpri/charactermanager/
│       ├── model/
│       │   ├── CharacterType.java
│       │   ├── Character.java
│       │   └── CharacterManager.java
│       └── Main.java
├── screenshots/
└── README.md
```

## Screenshots


### TP5
Masukkan screenshot hasil pengujian TP5, termasuk pengujian CRUD, duplicate, defensive copy, dan fitur `findStrongest()` [![![alt text](screenshots/TP5.png)]].

## Dokumentasi Google Docs

[https://docs.google.com/document/d/15CF2SieaXuLtPEREpwlK6MXO5XlRL1l3rD_S1a2Jryw/edit?usp=sharing]
