# EVotingKampus

Aplikasi desktop JavaFX untuk pemilihan ketua organisasi kampus. Project ini merupakan pengembangan EVotingKampus sebelumnya untuk Ujian Akhir Praktikum PBO (Pertemuan 14 dan 15).

## Fitur

- Login admin (panitia) dan pemilih (mahasiswa).
- Admin: beranda, tambah, lihat, dan hapus kandidat, tambah/lihat/hapus pemilih, buka/tutup sesi, dan rekapitulasi suara.
- Penghapusan kandidat: melalui menu Lihat / Hapus Kandidat dengan nomor urut dan konfirmasi. Sesi harus tertutup dan kandidat belum memperoleh suara. Jika semua kandidat dihapus, sesi tidak dapat dibuka sampai kandidat baru ditambahkan.
- Pemilih: ambil kode unik, verifikasi kode milik sendiri, pilih nomor kandidat, konfirmasi dan kirim suara.
- Satu akun hanya dapat mengambil satu kode dan memberikan satu suara. Kode tidak dapat digunakan kembali.
- Validasi input dan dialog Alert ketika proses berhasil atau ditolak.
- Rekap menghitung total, persentase dan kandidat unggul, termasuk apabila hasil seri atau belum ada suara.

Data contoh dan tampilan dasar dipertahankan. Seperti versi sebelumnya, data disimpan di memori selama aplikasi berjalan, bukan database. Menutup aplikasi akan mengembalikan data ke kondisi awal saat dijalankan lagi. Akun dan password di bawah adalah data demo, bukan kredensial nyata. Ini aplikasi praktikum lokal, bukan sistem pemilu produksi: password belum di-hash, dan kerahasiaan suara tidak dijamin secara kriptografis. Pilihan hanya dicatat sebagai jumlah suara agregat, bukan sebagai pasangan NPM dan kandidat. Kode sementara terikat pada akun sampai digunakan untuk mencegah pertukaran kode.

## Prasyarat

- JDK 21 (gunakan JDK, bukan JRE saja).
- Apache NetBeans dengan dukungan Maven, atau Maven 3.9.x melalui terminal.
- Koneksi internet pada saat pertama kali Maven mengunduh dependensi.
- JavaFX 21.0.9 dan JUnit Jupiter 5.11.4 sudah didefinisikan di `pom.xml`; tidak perlu memasang JavaFX SDK secara manual jika dependensi Maven dapat diunduh.

## Menjalankan aplikasi

### Apache NetBeans

1. Ekstrak ZIP dan pilih File > Open Project.
2. Pilih folder `EVotingKampus` yang berisi `pom.xml`.
3. Pastikan project menggunakan JDK 21 (Tools > Java Platforms, lalu Properties project jika perlu).
4. Tunggu dependensi Maven selesai diunduh. Klik kanan project > Clean and Build.
5. Klik kanan project > Run. Konfigurasi `nbactions.xml` menjalankan goal `javafx:run` dengan kelas utama `Main`.

### Terminal (jika Maven tersedia di PATH)

```bash
java -version
mvn -version
mvn clean javafx:run
```

Jika IDE menanyakan main class, gunakan `com.mycompany.evotingkampus.Main`, bukan main class pada versi console lama. Program tidak menggunakan FXML; layout dibuat langsung dengan JavaFX (pendekatan Pure Java pada Modul 14). File FXML contoh dan `module-info.java` lama tidak diperlukan untuk project Maven nonmodular ini.

## Akun demo

| Role | ID / NPM | Password |
| --- | --- | --- |
| Admin | admin | admin123 |
| Pemilih | 2517052053 | 123 |
| Pemilih | 2517052054 | 123 |

Kandidat awal: 1. Andi, 2. Budi. Sesi awal tertutup.

### Contoh alur

1. Login sebagai admin, buka sesi voting, lalu logout.
2. Login sebagai Rona, klik Ambil Kode Pemilihan dan catat kode yang muncul.
3. Masukkan kode tersebut dan klik Verifikasi Kode.
4. Masukkan nomor kandidat 1 atau 2, klik Kirim Suara dan konfirmasi OK.
5. Login lagi sebagai admin dan buka menu Rekapitulasi.
6. Uji dengan akun Sinta untuk melihat rekap hasil seri jika memilih kandidat berbeda. Jika pemilih logout sebelum selesai, ia dapat login ulang dan memasukkan kode lama.

## Struktur MVC (Pertemuan 14)

```text
EVotingKampus/
├── pom.xml
├── nbactions.xml
├── README.md
├── src/
│   ├── main/java/com/mycompany/evotingkampus/
│   │   ├── Main.java
│   │   ├── EVotingApp.java
│   │   ├── model/
│   │   ├── view/
│   │   └── controller/
│   └── test/java/com/mycompany/evotingkampus/
│       ├── model/
│       └── controller/
├── docs/
└── tools/SmokeCheck.java
```

| Lapisan | File | Tanggung jawab |
| --- | --- | --- |
| Model | Pengguna, Admin, Pemilih, Kandidat | Data objek dan enkapsulasi; Admin dan Pemilih mewarisi Pengguna serta override getPeran() |
| Model | Validasi, DataPemilihan | Aturan input, daftar akun dan kandidat, pencarian, duplikasi dan hapus |
| Model | SesiVoting, Rekapitulasi, VotingModel | Kode sekali pakai, aturan sesi, pengiriman suara, perhitungan dan akses model |
| View | LoginView, AdminView, PemilihView | Layout JavaFX sesuai halaman masing-masing |
| View | FormView, DaftarDataView, KomponenView, JendelaView | Form bersama, komponen tampilan, Scene dan dialog |
| Controller | AppController, AdminController, PemilihController | Event handling setOnAction, navigasi, pengiriman input ke model dan hasil ke view |
| Controller | EventController, InputController, FormatTampilan | Penanganan exception, konversi input angka, penyusunan teks untuk view |
| Entry point | Main, EVotingApp | Inisialisasi aplikasi dan perangkaian Model, View, Controller |

Contoh alur kirim suara: klik tombol pada PemilihView → PemilihController.kirimSuara() → VotingModel.kirimSuara() → SesiVoting.kirimSuara() → jumlah suara kandidat bertambah dan kode dihapus → controller meminta JendelaView menampilkan Alert. Model tidak mengimpor JavaFX; View tidak menjalankan aturan voting.

## Unit testing JUnit 5 (Pertemuan 15)

Klik kanan project > Test (atau Run > Test Project) di NetBeans. Jika menggunakan terminal:

```bash
mvn clean test
```

Terdapat 32 method `@Test`, dengan skenario normal, batas, dan exception:

| Kelas test | Jumlah | Fokus |
| --- | ---: | --- |
| AkunDanDataTest | 9 | Login, tambah kandidat, nomor urut batas, password batas, duplikasi NPM, hapus pemilih, daftar hanya baca |
| VotingModelTest | 15 | Voting, kode unik, penyalahgunaan kode, sesi tertutup, suara ganda, login ulang, hasil seri, rekap |
| HapusKandidatTest | 5 | Hapus normal, nomor tidak ditemukan, sesi terbuka, suara yang sudah masuk, batas daftar kosong |
| InputControllerTest | 3 | Konversi angka normal, batas integer, format salah dan overflow |

Test menginisialisasi ulang model melalui `@BeforeEach` atau membuat model baru, tidak mengubah data GUI, serta menggunakan `assertEquals`, `assertTrue`, `assertThrows`, dan assertion lain mengikuti konsep Arrange–Act–Assert. Target hasil: 32 tests, 0 failures, 0 errors, 0 skipped. Ini target yang harus dikonfirmasi dari output nyata IDE, bukan klaim hasil JUnit yang sudah dijalankan.

## Dokumentasi dan debugging

- Javadoc tersedia pada kelas dan method publik; tag @param, @return dan @throws digunakan jika sesuai dengan kontrak method.
- Untuk menghasilkan dokumentasi HTML: `mvn javadoc:javadoc` (memerlukan plugin Maven).
- Catatan refactoring, code review, debugging, serta panduan screenshot ada di `docs/PANDUAN_UAP.md`.
- `docs/smoke-check.txt` berisi hasil pemeriksaan tambahan yang benar-benar dijalankan dengan JDK 21 (42 pemeriksaan berhasil, **bukan hasil JUnit**).
- `docs/debugger-jdb.txt` berisi transkrip breakpoint debugger JDK pada proses kirim suara. Data kode pada transkrip merupakan kode demo sekali pakai dari proses pengujian yang telah berakhir.

## Status verifikasi

Kompilasi Model dan helper controller non-GUI dengan javac JDK 21 berhasil. Parsing sintaks semua file Java dan pemeriksaan XML konfigurasi berhasil. Smoke check berhasil dan debugger JDK berhasil berhenti pada breakpoint. Lingkungan pemeriksaan tidak menyediakan Maven, JavaFX, atau JUnit dan tidak dapat mengunduh dependensi. Karena itu, kompilasi penuh JavaFX, menjalankan GUI, hasil JUnit resmi, serta debugger seluruh alur di NetBeans belum terverifikasi. Jalankan Clean and Build, Run, dan Test di IDE sebelum mengumpulkan; jangan mengganti bukti dengan screenshot simulasi.
