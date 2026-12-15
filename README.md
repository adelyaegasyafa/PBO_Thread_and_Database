<div align="center">

# 🎵 Euphonia - Music Library

### Java Swing · Thread · JDBC · MySQL

![Java](https://img.shields.io/badge/JAVA-SWING-ED7733?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MYSQL-JDBC-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![VS Code](https://img.shields.io/badge/VS%20CODE-EDITOR-007ACC?style=for-the-badge&logo=visualstudiocode&logoColor=white)
![Status](https://img.shields.io/badge/STATUS-SELESAI-44CC11?style=for-the-badge)

**Java Coding Practice 3B – Thread and Database – 2026**

</div>

---

## Identitas

| | |
|---|---|
| **NIM** | (F1D02510033) |
| **Nama** | (Adelya Ega Syafa) |
| **Mata Kuliah** | Pemrograman Berorientasi Objek |

## Tentang Proyek

Euphonia adalah aplikasi desktop berbasis Java Swing untuk mengelola data lagu pada database MySQL (tabel `songs`, berelasi dengan artis dan genre). Proses database dijalankan di **thread terpisah** supaya tampilan tidak freeze, dan hasilnya ditampilkan kembali ke UI lewat `SwingUtilities.invokeLater()`.

## Fitur

- **CRUD lagu**: tambah, lihat, ubah, dan hapus data lagu.
- **Pola DAO** dengan `Connection`, `PreparedStatement`, `ResultSet`, dan **transaction** (`commit` / `rollback`).
- **Thread**: saat tombol diklik, tombol di-disable dan label status menampilkan "Saving song...", lalu proses database berjalan di thread lain.
- Tabel data lagu dan label **Total Songs**.
- Genre boleh dikosongkan (disimpan sebagai `NULL`).

## Konsep PBO

| Konsep | Penerapan di project |
|---|---|
| **Class dan Object** | `Song`, `SongDAO`, `DBConnection`, `MainFrame`; objek dibuat dengan `new` |
| **Encapsulation** | Atribut `private` pada `Song`, diakses lewat getter dan setter |
| **Constructor** | `Song(...)` mengisi data awal, `MainFrame()` menyusun tampilan |
| **Inheritance** | `MainFrame extends JFrame` |
| **Abstraction (DAO)** | `SongDAO` menyembunyikan SQL dan JDBC dari `MainFrame` |
| **Interface** | `ActionListener`, `ListSelectionListener`, dan `Runnable` (ditulis dengan lambda) |
| **Static** | `DBConnection.getConnection()` dan `main` |
| **Collection** | `ArrayList<Song>` menampung hasil query |
| **Exception handling** | `try-catch-finally`, `throws`, dan `rollback()` |
| **Nullable** | `genreId` bertipe `Integer` agar bisa bernilai `null` |

## Alur Kerja Aplikasi

```mermaid
flowchart LR
    A["MainFrame<br/>(UI / EDT)"] -->|"Jalankan di Thread baru"| B["SongDAO<br/>(DAO)"]
    B -->|"Ambil koneksi"| C["DBConnection"]
    C -->|"JDBC"| D[("MySQL: Euphonia")]
    B -->|"Hasil query / status"| E["SwingUtilities.invokeLater()"]
    E -->|"Perbarui tabel & status"| A
```

Pola yang dipakai: **click handler → disable tombol → label "Saving song..." → DB di thread → invokeLater → UI**.

```java
setControlsEnabled(false);              // disable tombol
lblStatus.setText("Saving song...");    // tampilkan label

new Thread(() -> {
    try {
        dao.insert(song);               // proses database di thread lain

        SwingUtilities.invokeLater(() -> {   // kembali ke UI
            lblStatus.setText("Song added successfully!");
            clearForm();
            loadTable();
            setControlsEnabled(true);
        });
    } catch (Exception ex) {
        SwingUtilities.invokeLater(() -> {
            lblStatus.setText("Error: " + ex.getMessage());
            setControlsEnabled(true);
        });
    }
}).start();
```

Pola yang sama dipakai pada Update dan Delete. Setiap operasi tulis di `SongDAO` memakai transaction: `setAutoCommit(false)`, `commit()` jika berhasil, dan `rollback()` jika gagal.

## Struktur Project

```
Thread/
├── lib/
│   └── mysql-connector-j-x.x.x.jar
├── src/
│   ├── DBConnection.java    # koneksi JDBC
│   ├── Song.java            # model data lagu
│   ├── SongDAO.java         # query CRUD
│   ├── MainFrame.java       # GUI Swing + thread
│   └── TestKoneksi.java     # tes koneksi database
├── screenshots/
├── Euphonia.sql             # script database
└── README.md
```

## Skema Database

Database **Euphonia** terdiri dari 8 tabel. Tabel `songs` dipakai untuk CRUD di aplikasi.

```mermaid
erDiagram
    ARTISTS ||--o{ ALBUMS : merilis
    ARTISTS ||--o{ SONGS : menyanyikan
    ALBUMS |o--o{ SONGS : memuat
    GENRES |o--o{ SONGS : mengelompokkan
    USERS ||--o{ PLAYLISTS : membuat
    PLAYLISTS ||--o{ PLAYLIST_SONGS : berisi
    SONGS ||--o{ PLAYLIST_SONGS : masuk_ke
    USERS ||--o{ FAVORITES : menyukai
    SONGS ||--o{ FAVORITES : disukai
    USERS ||--o{ PLAY_HISTORY : memutar
    SONGS ||--o{ PLAY_HISTORY : diputar

    SONGS {
        int id PK
        string title
        int artist_id FK
        int album_id FK
        int genre_id FK
        int duration_seconds
        string file_path
        int play_count
    }
```

| Tabel | Fungsi |
|---|---|
| `songs` | Data lagu (`album_id` dan `genre_id` boleh `NULL`) |
| `artists`, `albums`, `genres` | Data artis, album, dan genre |
| `users` | Akun pengguna |
| `playlists`, `playlist_songs` | Playlist dan isinya |
| `favorites` | Lagu yang di-like |
| `play_history` | Riwayat pemutaran |

Hapus artis maka album dan lagunya ikut terhapus (`CASCADE`). Hapus album atau genre maka kolom terkait pada lagu menjadi `NULL`. Data contoh: 16 artis, 37 album, 48 lagu, 14 genre.

## Cara Menjalankan

1. **Prasyarat**: JDK 17+, VS Code dengan *Extension Pack for Java*, dan XAMPP.
2. **Clone project**: `git clone https://github.com/USERNAME/NAMA-REPO.git`, lalu buka foldernya di VS Code.
3. **Jalankan MySQL** lewat XAMPP Control Panel (tombol Start).
4. **Import database**: buka `http://localhost/phpMyAdmin`, tab **Import**, pilih `Euphonia.sql`, klik **Go**.
5. **Daftarkan jar**: di panel *JAVA PROJECTS*, klik **+** pada *Referenced Libraries*, pilih file jar di folder `lib/`.
6. **Cek koneksi** di `DBConnection.java` (`localhost:3306`, database `Euphonia`, user `root`, password kosong). Sesuaikan jika berbeda.
7. **Jalankan** `MainFrame.java` lewat tombol **Run**.

Cara memakai: isi Title, Artist ID (contoh `1` = Raisa), dan Duration (detik), lalu klik **Add Song**. Untuk Update atau Delete, klik satu baris di tabel dulu.

## Screenshot

| | |
|---|---|
| ![Tampilan awal](screenshots/tampilanawal.png) | ![Saving](screenshots/add.png) |
| Tampilan awal aplikasi | Proses penambahan lagu baru ke dalam database |
| ![Saved](screenshots/update.png) | ![phpMyAdmin](screenshots/delete.png) |
| Proses perubahan informasi lagu yang sudah tersimpan | Proses penghapusan lagu dari database |
