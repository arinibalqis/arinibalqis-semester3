# Character Manager – TP10

## Character Manager Sprint #4
### Theming, Properti Komponen & Analisis MVC

**Mata Kuliah:** Java Visual (SIH-6406)  
**CPMK:** 2  
**SCPMK:** 4

## Identitas Mahasiswa

- **Nama:** Arini Balqis
- **NIM:** 253303621263
- **Kelas:** 3 Pagi B
- **Universitas:** Universitas Prima Indonesia
- **Tahun:** 2026

---

## 1. Deskripsi Project

Character Manager merupakan aplikasi desktop berbasis Java Swing yang digunakan untuk menampilkan dan mengelola informasi karakter. Pada TP10, aplikasi dikembangkan dengan menerapkan sistem tema terpusat menggunakan class `AppTheme.java`.

Pengembangan ini bertujuan membuat tampilan aplikasi lebih konsisten melalui pengaturan warna, font, dan border. Selain itu, aplikasi memiliki kartu karakter dengan warna berdasarkan role, highlight untuk level tinggi, tooltip informasi karakter, dan scrollbar untuk memudahkan pengguna melihat seluruh data.

## 2. Struktur Project

```text
JavaCHARACTERMANAGER
│
├── src
│   └── com
│       └── unpri
│           └── charactermanager
│               ├── Main.java
│               │
│               ├── model
│               │   ├── Character.java
│               │   ├── CharacterManager.java
│               │   └── CharacterType.java
│               │
│               └── view
│                   ├── AppTheme.java
│                   └── MainWindow.java
│
├── screenshots
│   ├── SEBELUM TP10.png
│   └── SESUDAH TP10.png
│
└── README.md
```

## 3. Implementasi AppTheme

Class `AppTheme.java` ditempatkan di package `view` untuk mengatur tampilan aplikasi secara terpusat.

Implementasi AppTheme mencakup:

- Minimal tiga warna.
- Minimal tiga jenis font.
- Border untuk kartu dan panel.
- Method `colorFor()` untuk menentukan warna berdasarkan role karakter.
- Warna khusus untuk teks level tinggi.

Dengan adanya AppTheme, pengaturan tampilan tidak perlu ditulis berulang kali di dalam MainWindow.

## 4. Tampilan Aplikasi

### Screenshot Sebelum TP10 (v0.3)

Masukkan screenshot tampilan aplikasi sebelum penerapan tema TP10.

![Screenshot Sebelum TP10](screenshots/SEBELUM%20TP10.png)

### Screenshot Sesudah TP10 (v0.4)

Masukkan screenshot aplikasi setelah menggunakan AppTheme, warna berdasarkan role, dan highlight level.

![Screenshot Sesudah TP10](screenshots/SESUDAH%20TP10.png)

## 5. Implementasi Mini-Challenge

Mini-Challenge pada TP10 adalah memberikan tampilan khusus kepada karakter yang memiliki level minimal 5.

Ketentuan implementasi:

- Level minimal 5 menggunakan teks berwarna emas.
- Teks level tinggi menggunakan font tebal.
- Batas level disimpan dalam konstanta bernama `HIGH_LEVEL_LIMIT`.
- Karakter dengan level di bawah 5 menggunakan warna teks normal.

Konstanta tersebut membuat aturan highlight lebih mudah dikelola dan diubah.

## 6. Data Karakter

Aplikasi menampilkan enam karakter dengan variasi level dan role.

| No. | Nama | Level | Role |
|---|---|---:|---|
| 1 | Arthur | 20 | WARRIOR |
| 2 | Merlin | 15 | MAGE |
| 3 | Robin | 3 | ARCHER |
| 4 | Luna | 22 | MAGE |
| 5 | Arjuna | 25 | WARRIOR |
| 6 | Raven | 4 | ARCHER |

Total karakter: **6**

Rata-rata level: **14,83**

## 7. Dua Properti Tambahan

### a. Tooltip

Setiap kartu karakter memiliki tooltip yang menampilkan informasi HP, Attack, dan Mana. Properti ini memudahkan pengguna melihat informasi tambahan tanpa membuat tampilan kartu terlalu penuh.

### b. Border Berdasarkan Role

Setiap kartu karakter memiliki border berwarna sesuai role. Warna tersebut membantu pengguna membedakan karakter WARRIOR, MAGE, dan ARCHER dengan lebih mudah.

## 8. Scrollbar

Aplikasi menggunakan `JScrollPane` untuk menyediakan scrollbar horizontal dan vertikal. Dengan fitur ini, pengguna dapat menggeser tampilan ke kanan, kiri, atas, dan bawah ketika area konten lebih besar daripada area jendela.

## 9. Pemisahan Model dan View

Pengaturan warna, font, dan border diletakkan pada package `view`, khususnya class `AppTheme`, karena semuanya berkaitan dengan tampilan aplikasi.

Class `Character` pada package `model` bertanggung jawab menyimpan data karakter seperti nama, level, HP, Attack, Mana, dan role. Model tidak perlu mengetahui warna atau jenis font yang digunakan untuk menampilkan karakter.

Pemisahan ini membuat kode lebih terorganisasi dan memungkinkan perubahan desain tanpa mengubah struktur data karakter.

## 10. Alur Aplikasi

1. `Main.java` membuat objek CharacterManager.
2. Main menambahkan enam data karakter.
3. Main membuat objek MainWindow dan memberikan CharacterManager.
4. MainWindow mengambil data karakter dari CharacterManager.
5. MainWindow menampilkan kartu karakter menggunakan pengaturan AppTheme.
6. Pengguna dapat melihat informasi karakter dan menggunakan scrollbar.

## 11. Teknologi yang Digunakan

- Java
- Java Swing
- Object-Oriented Programming (OOP)
- Model dan View
- Git
- GitHub
- Visual Studio Code

## 12. Google Docs – Analisis TP10

Dokumen Google Docs berisi analisis minimal 500 kata mengenai:

1. Getter dan setter pada komponen Swing (JavaBeans).
2. Penggunaan `setBackground()` dan `setOpaque()`.
3. Perbedaan `setSize()`, `setPreferredSize()`, dan `pack()`.
4. Alasan pemetaan warna role ditempatkan pada AppTheme.
5. Logical font dan penggunaan `deriveFont()`.

**Link Google Docs:**

https://docs.google.com/document/d/1XYF6heQZkCtV-_6eRr6Ozkwap8r4VWcENli-8Owduys/edit?usp=sharing
## 13. Kesimpulan

Melalui TP10, aplikasi Character Manager dikembangkan dengan sistem tema terpusat menggunakan AppTheme. Pengaturan warna berdasarkan role, highlight level tinggi, tooltip, border, dan scrollbar membuat aplikasi lebih informatif dan mudah digunakan.

Pemisahan pengaturan tampilan pada View dan data karakter pada Model juga membantu menjaga struktur program agar lebih terorganisasi serta mudah dikembangkan.

---
