# Character Manager – TP12

## Character Manager Sprint #5
### Layout, UI Responsif & Analisis MVC

**Mata Kuliah:** Java Visual (SIH-6406)  
**CPMK:** 2  
**SCPMK:** 5  
**Universitas:** Universitas Prima Indonesia

---

## 1. Identitas Mahasiswa

- **Nama:** Arini Balqis
- **NIM:** 253303621263
- **Kelas:** 3 Pagi B
- **Program Studi:** Sistem Informasi
- **Tahun:** 2026

---

## 2. Deskripsi Project

Character Manager merupakan aplikasi desktop berbasis Java Swing yang digunakan untuk menampilkan dan mengelola informasi karakter.

Pada TP12, aplikasi dikembangkan dengan menerapkan layout yang lebih responsif menggunakan BorderLayout. Tampilan aplikasi dibagi menjadi empat wilayah, yaitu header, daftar karakter, legenda role, dan status bar.

Aplikasi juga menggunakan JScrollPane agar daftar karakter dapat digeser ketika ukuran jendela diperkecil.

## 3. Struktur Project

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
│   ├── TP12_SEBELUM.png
│   ├── TP12_SESUDAH.png
│   └── TP12_SCROLLBAR.png
│
└── README.md
```

## 4. Implementasi Layout TP12

Aplikasi menggunakan BorderLayout sebagai layout utama dengan empat wilayah:

| Wilayah | Komponen | Fungsi |
|---|---|---|
| NORTH | Header dan statistik | Menampilkan judul dan informasi karakter |
| CENTER | JScrollPane | Menampilkan daftar kartu karakter |
| EAST | Role Legend | Menampilkan daftar role karakter |
| SOUTH | Status Bar | Menampilkan status aplikasi dan versi |

### A. Header – NORTH

Bagian header menampilkan judul Character Manager dan panel statistik.

Panel statistik menggunakan GridLayout dengan satu baris dan dua kolom untuk menampilkan total karakter dan rata-rata level.

### B. Daftar Karakter – CENTER

Daftar karakter ditampilkan menggunakan JPanel dengan GridLayout dan ditempatkan dalam JScrollPane.

Penggunaan JScrollPane memungkinkan pengguna melihat seluruh kartu karakter ketika ukuran jendela lebih kecil daripada area konten.

### C. Role Legend – EAST

Legenda role menggunakan BoxLayout dengan orientasi Y_AXIS.

Data legenda diambil secara dinamis menggunakan `CharacterType.values()`, sehingga daftar role mengikuti isi enum CharacterType.

### D. Status Bar – SOUTH

Status bar menggunakan BorderLayout.

- Bagian kiri menampilkan teks "Character Manager siap digunakan".
- Bagian kanan menampilkan versi aplikasi "v0.5".

## 5. Data Karakter

Aplikasi menampilkan delapan karakter dengan variasi level dan role.

| No. | Nama | Level | Role |
|---|---|---:|---|
| 1 | Arthur | 20 | WARRIOR |
| 2 | Merlin | 15 | MAGE |
| 3 | Robin | 3 | ARCHER |
| 4 | Luna | 22 | MAGE |
| 5 | Arjuna | 25 | WARRIOR |
| 6 | Raven | 4 | ARCHER |
| 7 | Diana | 8 | ARCHER |
| 8 | Thor | 12 | WARRIOR |

**Total karakter:** 8

**Rata-rata level:** 13,63

## 6. Panel Tambahan

Panel tambahan yang digunakan adalah panel statistik dengan GridLayout berukuran 1 baris dan 2 kolom.

Layout ini dipilih karena informasi total karakter dan rata-rata level perlu ditampilkan secara sejajar dan memiliki ukuran ruang yang seimbang.

FlowLayout tidak dipilih karena posisi komponen dapat berubah mengikuti ruang yang tersedia dan kurang sesuai untuk tampilan statistik yang ingin dibuat sejajar.

## 7. Struktur Panel Bersarang

Aplikasi menggunakan JPanel utama dengan BorderLayout sebagai wadah seluruh komponen tampilan. Di bagian NORTH terdapat panel header yang menggunakan BorderLayout dan panel statistik yang menggunakan GridLayout. Bagian CENTER berisi JScrollPane yang membungkus panel kartu karakter. Sementara itu, bagian EAST menggunakan BoxLayout untuk legenda role dan bagian SOUTH menggunakan BorderLayout untuk status aplikasi.

## 8. Screenshot TP12

### A. Sebelum TP12 (v0.4)

Screenshot ini menunjukkan tampilan aplikasi sebelum penerapan layout TP12.

![TP12 Sebelum](screenshots/TP12_SEBELUM.png)

### B. Sesudah TP12 (v0.5)

Screenshot ini menunjukkan tampilan aplikasi setelah menggunakan BorderLayout, legenda role, panel statistik, dan status bar.

![TP12 Sesudah](screenshots/TP12_SESUDAH.png)

### C. Tampilan Scrollbar

Screenshot ini menunjukkan aplikasi setelah ukuran jendela diperkecil sehingga scrollbar dapat digunakan untuk melihat daftar karakter.

![TP12 Scrollbar](screenshots/TP12_SCROLLBAR.png)

## 9. Pengamatan Resize Jendela

| Kondisi | Prediksi | Hasil Pengamatan |
|---|---|---|
| Ukuran awal | Komponen tampil pada empat wilayah | Header, daftar karakter, legenda, dan status bar terlihat |
| Jendela dilebarkan | Area CENTER memperoleh ruang lebih luas | Kartu karakter memiliki ruang tampilan lebih besar |
| Jendela dikecilkan | Scrollbar membantu melihat konten | Daftar karakter dapat digeser untuk melihat konten |

## 10. Penggunaan Layout Manager

Beberapa layout manager digunakan sesuai kebutuhan masing-masing panel:

- **BorderLayout:** mengatur empat wilayah utama aplikasi.
- **GridLayout:** menyusun kartu karakter dan statistik secara teratur.
- **BoxLayout:** menyusun legenda role secara vertikal.

Layout manager dipilih agar komponen dapat menyesuaikan ukuran jendela tanpa menggunakan `setLayout(null)` dan pengaturan posisi manual melalui `setBounds()`.

## 11. Pemisahan Model dan View

Seluruh kode layout ditempatkan di package `view` karena layout berkaitan dengan tampilan antarmuka pengguna.

Package `model` tetap bertanggung jawab terhadap data karakter, seperti nama, level, HP, attack, mana, dan role.

Pemisahan ini membuat perubahan tampilan dapat dilakukan tanpa mengubah struktur data karakter. Contohnya, daftar karakter yang awalnya ditampilkan menggunakan JLabel dapat dikembangkan menjadi JTable tanpa harus mengubah class Character.

## 12. Teknologi yang Digunakan

- Java
- Java Swing
- BorderLayout
- GridLayout
- BoxLayout
- JScrollPane
- Object-Oriented Programming
- Git dan GitHub
- Visual Studio Code

## 13. Google Docs – Analisis TP12

Dokumen Google Docs berisi analisis minimal 500 kata mengenai:

1. Masalah penggunaan setLayout(null) dan setBounds().
2. Layout default JPanel dan content pane JFrame.
3. Perilaku lima wilayah BorderLayout.
4. Perbandingan GridLayout dan BoxLayout.
5. Pemisahan Model dan View serta fungsi revalidate() dan repaint().

**Link Google Docs:**

(https://docs.google.com/document/d/1jILKZAvlQfe4SmCK_O3M76NmIVxPFF4VCrKsiCA-ceA/edit?usp=sharing)

## 14. Kesimpulan

Melalui TP12, aplikasi Character Manager dikembangkan dengan tata letak yang lebih terstruktur dan responsif menggunakan BorderLayout, GridLayout, dan BoxLayout.

Penggunaan JScrollPane membantu pengguna melihat daftar karakter ketika ukuran jendela berubah. Pemisahan kode tampilan dan data juga membuat aplikasi lebih mudah dipelihara serta dikembangkan.

