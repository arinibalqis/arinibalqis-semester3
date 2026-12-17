## TP8 — Character Manager Sprint #3
### MainWindow, Data Dinamis, dan Analisis MVC

Mata Kuliah: Java Visual Programming (SIH-6406)  
Nama: Arini Balqis  
NIM: 253303621263  
Universitas: Universitas Prima Indonesia

### 1. Deskripsi TP8

Pada TP8, aplikasi Character Manager dikembangkan dari program berbasis console menjadi aplikasi berbasis Graphical User Interface (GUI) menggunakan Java Swing.

Pengembangan ini bertujuan untuk memahami pembuatan jendela aplikasi, menampilkan data karakter secara dinamis, menghitung statistik karakter, serta menerapkan konsep Model-View-Controller (MVC).

### 2. Fitur yang Diimplementasikan

Beberapa fitur yang ditambahkan pada TP8 adalah:

1. **MainWindow:** Membuat jendela utama aplikasi dengan menggunakan `JFrame`.
2. **Data Dinamis:** Menampilkan daftar karakter menggunakan perulangan `for`, sehingga jumlah karakter tidak ditentukan melalui JLabel satu per satu.
3. **Statistik Total Karakter:** Menampilkan jumlah seluruh karakter yang tersimpan di `CharacterManager`.
4. **Statistik Rata-rata Level:** Menghitung rata-rata level seluruh karakter secara otomatis.
5. **SwingUtilities.invokeLater():** Menjalankan pembuatan GUI melalui Event Dispatch Thread (EDT).
6. **ScrollPane:** Memungkinkan daftar karakter tetap dapat dilihat ketika jumlah data bertambah.

### 3. Struktur File TP8

```text
src/
└── com/
    └── unpri/
        └── charactermanager/
            ├── model/
            │   ├── Character.java
            │   ├── CharacterType.java
            │   └── CharacterManager.java
            │
            ├── view/
            │   └── MainWindow.java
            │
            └── Main.java
```

**Keterangan:**

- `Character.java` mengelola atribut dan informasi setiap karakter.
- `CharacterType.java` menentukan tipe karakter.
- `CharacterManager.java` mengelola kumpulan karakter dan perhitungan statistik.
- `MainWindow.java` bertanggung jawab menampilkan data karakter dalam GUI.
- `Main.java` membuat data karakter dan menjalankan aplikasi.

### 4. Implementasi MainWindow

Class `MainWindow` berada pada package `view` dan menggunakan inheritance dengan `extends JFrame`.

Data karakter ditampilkan menggunakan perulangan `for` berdasarkan hasil pemanggilan `getAllCharacters()` dari `CharacterManager`.

Statistik rata-rata level diperoleh melalui method `getAverageLevel()`. Dengan demikian, informasi yang ditampilkan berasal dari data yang dikelola oleh Model, bukan ditulis secara manual satu per satu.

### 5. Data Karakter yang Digunakan

| No. | Nama Karakter | Tipe | Level |
|---:|---|---|---:|
| 1 | Arthur | WARRIOR | 10 |
| 2 | Merlin | MAGE | 15 |
| 3 | Robin | ARCHER | 8 |
| 4 | Lancelot | WARRIOR | 12 |
| 5 | Luna | MAGE | 9 |
| 6 | Shadow | ASSASSIN | 11 |

Jumlah karakter: **6**

Rata-rata level:

\[
\frac{10+15+8+12+9+11}{6}=10.83
\]

### 6. Screenshot Hasil Implementasi

**A. Tampilan MainWindow**

Masukkan screenshot aplikasi yang menampilkan enam karakter beserta statistik total dan rata-rata level.

![Screenshot MainWindow](screenshots/SEBELUM TP8.png)

**B. Tampilan Setelah Perubahan Data**

Untuk menguji sifat dinamis aplikasi, tambahkan karakter baru bernama Athena dengan level 20. Jalankan ulang aplikasi dan masukkan screenshot hasilnya.

![Screenshot setelah perubahan data](screenshots/SESUDAH TP8.png)

Hasil yang diharapkan:

- Total karakter berubah dari 6 menjadi 7.
- Rata-rata level berubah dari 10.83 menjadi 12.14.
- Karakter Athena muncul pada daftar karakter.

### 7. Alur Data dan Penerapan MVC

Aplikasi menggunakan pembagian tanggung jawab berdasarkan konsep MVC:

1. **Model:** `Character` dan `CharacterManager` bertanggung jawab mengelola data karakter, operasi data, dan perhitungan statistik.
2. **View:** `MainWindow` bertanggung jawab menampilkan data karakter dan statistik melalui komponen GUI Swing.
3. **Controller:** Pada implementasi TP8 ini, Controller khusus belum dibuat. Class `Main` menyiapkan data dan memberikan objek `CharacterManager` kepada `MainWindow`.

Alur data dimulai dari `Main`, yang membuat objek `CharacterManager` dan menambahkan data karakter. Selanjutnya, objek tersebut diberikan kepada `MainWindow`. View mengambil daftar karakter melalui `getAllCharacters()` dan menampilkan setiap karakter menggunakan perulangan. Statistik total dan rata-rata level juga diambil dari Model.

Pemisahan tanggung jawab ini membuat kode lebih terorganisasi, mudah dipahami, dan lebih mudah dikembangkan.

### 8. Pengujian

Pengujian dilakukan untuk memastikan fitur TP8 berjalan sesuai kebutuhan.

| No. | Pengujian | Hasil yang Diharapkan |
|---:|---|---|
| 1 | Menjalankan MainWindow | Jendela GUI muncul |
| 2 | Menampilkan daftar karakter | Enam karakter muncul |
| 3 | Menghitung total karakter | Menampilkan 6 |
| 4 | Menghitung rata-rata level | Menampilkan 10.83 |
| 5 | Menambahkan karakter Athena | Total menjadi 7 |
| 6 | Menghitung ulang rata-rata | Menampilkan 12.14 |

### 9. Link Google Docs — Analisis TP8

**Dokumen analisis GUI dan MVC:**  
[https://docs.google.com/document/d/1GW5QQ2DsBKiOWNkFsy8MwOIQVPapip_UMeQ-sIxsrjw/edit?usp=sharing]

Dokumen tersebut berisi pembahasan mengenai:

1. Perbedaan program sekuensial dan event-driven.
2. Fungsi `SwingUtilities.invokeLater()` dan Event Dispatch Thread.
3. Penyebab jendela JFrame tidak muncul dan perbaikan menggunakan `setVisible(true)`.
4. Perbedaan relasi is-a dan has-a.
5. Penempatan tanggung jawab pengambilan dan penampilan data berdasarkan prinsip MVC.

### 10. Kesimpulan Pengembangan

Melalui TP8, aplikasi Character Manager telah dikembangkan menggunakan Java Swing. Aplikasi dapat menampilkan data karakter secara dinamis, menghitung jumlah karakter, serta menghitung rata-rata level berdasarkan data yang dikelola oleh `CharacterManager`.

Pengembangan ini memberikan pemahaman mengenai GUI, event-driven programming, penggunaan Event Dispatch Thread, dan pembagian tanggung jawab dalam konsep MVC.

---

**Repository GitHub:**  
https://github.com/arinibalqis/arinibalqis-semester3

**Project:** Character Manager — TP3, TP5, dan TP8  
**Mata Kuliah:** Java Visual Programming (SIH-6406)