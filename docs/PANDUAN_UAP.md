# Panduan UAP EVotingKampus

## 1. Pemetaan ketentuan

| Ketentuan | Implementasi | Status verifikasi |
| --- | --- | --- |
| Program final dan validasi | Validasi, DataPemilihan, SesiVoting, InputController, EventController | Model dan helper non-GUI berhasil dikompilasi, 42 pemeriksaan tambahan berhasil; GUI perlu diuji di NetBeans |
| MVC | Package model, view, controller; EVotingApp menghubungkan ketiganya | Struktur dan dependensi ditinjau |
| Clean Code dan refactoring | Extract Method, Replace Magic Number, Rename Method, pemisahan tanggung jawab dan penghapusan kode console/FXML tidak terpakai | Review statis; tidak menjamin seluruh code smell sudah hilang |
| Debugging dan Code Review | Breakpoint dan locals pada SesiVoting.kirimSuara; catatan review di bawah | Debugger JDK benar-benar dijalankan untuk skenario utama; verifikasi semua event GUI masih perlu dilakukan |
| Unit testing | 32 method JUnit 5 pada src/test/java | File telah dibuat, eksekusi Maven/JUnit belum dilakukan karena dependensi tidak tersedia |
| Dokumentasi | Javadoc dan README.md | Javadoc Model berhasil digenerate, dokumentasi publik tersedia; Javadoc seluruh GUI belum digenerate |

## 2. Catatan Code Review dan Refactoring

| Temuan kode lama | Perubahan pada kode final | Alasan |
| --- | --- | --- |
| EVotingApp menangani layout, autentikasi, penyimpanan dan voting sekaligus (God Class) | Pecah menjadi Model, View dan Controller | Separation of Concerns dan SRP |
| Method halaman pemilih sangat panjang | PemilihView, PemilihController.ambilKode(), verifikasi(), kirimSuara() | Extract Method dan pemisahan UI/aturan bisnis |
| Main masih menjalankan console, padahal ada EVotingApp | Main hanya meluncurkan JavaFX; console lama dan FXML template yang tidak digunakan dihapus | Menghindari dua implementasi dan dead code |
| Validasi form dan dialog berulang | Validasi, InputController, EventController, FormView, KomponenView | Mengurangi duplicated code |
| Password pendek dan nomor urut salah diam-diam diganti default | Lempar IllegalArgumentException dan tampilkan Alert | Data salah tidak tersimpan |
| Angka acak dan minimal password langsung ditulis | KODE_MIN, JUMLAH_KODE, MIN_PASSWORD, PERSEN_PENUH | Konstanta bernama |
| Kode yang aktif bisa dipakai oleh pemilih lain | Kode terikat pada akun hingga dipakai, kemudian hubungan akun-kode dihapus | Mencegah penggunaan kode orang lain |
| Sesi tidak diperiksa ulang saat kirim suara | Model memvalidasi sesi dan kode lagi sebelum menambah suara | Menolak voting saat sesi tertutup |
| Logout setelah mengambil kode membuat langkah verifikasi terkunci | Login ulang dapat memasukkan kode lama | Melanjutkan voting tanpa menerbitkan kode baru |
| Rekap memilih kandidat pertama jika suara seri | Rekapitulasi.getKandidatUnggul() mengembalikan semua kandidat dengan suara terbanyak | Hasil seri ditampilkan dengan benar |

Checklist review lanjutan: pastikan input kosong, angka negatif, login salah, duplikasi, kode salah, sesi tertutup dan pemilihan ganda menghasilkan pesan yang sesuai; pastikan tidak ada catch kosong; pastikan semua test berjalan hijau di IDE. Perubahan perilaku di tabel adalah perbaikan bug/validasi, sedangkan refactoring struktural mempertahankan fungsi utama. NPM sekarang hanya menerima angka; panjang tetap fleksibel karena modul tidak menentukan panjang NPM. Data tidak dipersistenkan ke disk karena versi awal juga menggunakan data di memori.

## 3. Debugging di NetBeans

Sebelum mulai, buka sesi dengan akun admin. Untuk menyiapkan breakpoint sebelum membuka GUI, buka file yang tercantum di bawah dan klik margin kiri pada baris executable, kemudian klik kanan project > Debug. Konfigurasi Maven debug sudah tersedia pada `nbactions.xml`.

| File | Breakpoint | Amati |
| --- | --- | --- |
| VotingModel.java | `if (!admin.getId().equals(identitas) ...` | `identitas`, hasil kecocokan login |
| DataPemilihan.java | `if (kandidat.putIfAbsent(...) != null)` | nomor kandidat baru dan duplikasi |
| SesiVoting.java | `kodeAktif.put(pemilih.getId(), kode);` | kode diterbitkan, akun terkait, status sesi |
| SesiVoting.java | `if (!kode.equals(kodeAktif.get(pemilih.getId())))` | kode sesuai akun atau tidak |
| SesiVoting.java | `kandidat.tambahSuara();` | jumlah suara sebelum dan sesudah Step Over (F8) |
| Rekapitulasi.java | `return total == 0 ? 0 : ...` | total suara dan persentase |

Gunakan Continue/F5 untuk melanjutkan breakpoint (shortcut dapat berbeda sesuai IDE), Step Into/F7 untuk masuk ke method yang dipanggil, Step Over/F8 untuk menjalankan satu baris, dan Window > Debugging > Variables untuk melihat nilai. Nonaktifkan breakpoint yang tidak sedang digunakan. Uji kasus normal dan gagal, lalu catat hasil yang benar-benar muncul. Untuk tahap kirim suara, nilai jumlah suara berubah 0 menjadi 1 setelah berhasil; kode bekas tidak dapat dipakai kembali.

Transkrip `debugger-jdb.txt` berasal dari debugger JDK di lingkungan pengerjaan, bukan dari NetBeans. Jangan mengklaim seluruh alur GUI telah didiagnosis berdasarkan transkrip tersebut.

## 4. Screenshot untuk pengumpulan

Modul 15 secara eksplisit mewajibkan screenshot output GUI JavaFX dan hasil unit test di IDE. Tidak menentukan jumlah gambar. Berikut rekomendasi yang cukup mewakili fungsi, bukan jumlah wajib:

1. **SS 1 – Login**: jalankan project, ambil tampilan login admin/pemilih.
2. **SS 2 – Dashboard admin**: login admin; tampilkan beranda dan status sesi, klik Buka Sesi Voting.
3. **SS 3 – Pengelolaan data** (opsional): tambah kandidat atau pemilih; tampilkan daftar setelah berhasil.
4. **SS 4 – Voting pemilih**: logout admin, login Rona, ambil kode, verifikasi, lalu tampilkan halaman pemilihan. Gunakan hanya akun demo.
5. **SS 5 – Rekap suara**: setelah kirim suara, login admin kembali dan buka Rekapitulasi.
6. **SS 6 – Unit test (wajib)**: klik kanan project > Test. Ambil screenshot jendela Test Results atau Output yang menunjukkan hasil seluruh test. Pastikan 0 failures dan 0 errors sebelum submit.
7. **SS 7 – Debugging** (opsional untuk bukti tambahan): screenshot breakpoint dan Variables pada SesiVoting.kirimSuara().

Tidak perlu membuat screenshot untuk setiap method JUnit. Satu screenshot ringkasan seluruh test dapat mewakili hasil pengujian. Jika tidak bisa menampilkan semua hasil dalam satu screenshot, gunakan tambahan screenshot sesuai kebutuhan. Tidak ada screenshot output GUI atau hasil JUnit yang dibuat secara palsu dalam ZIP ini.

## 5. Push ke GitHub

Buka terminal pada folder yang langsung berisi pom.xml. Jika sudah ada repo project di GitHub, periksa terlebih dahulu `git remote -v` dan riwayat lokal. Pertahankan riwayat lama; salin file final ke folder repo lokal (hapus file sumber lama yang sudah digantikan agar tidak ikut dikompilasi), kemudian:

```bash
git status
git add -A
git diff --cached --stat
git commit -m "Finalisasi MVC, refactoring, dan unit testing EVotingKampus"
git push
```

Untuk repo baru yang kosong:

```bash
git init
git add .
git commit -m "Final project EVotingKampus UAP PBO"
git branch -M main
git remote add origin https://github.com/USERNAME/NAMA-REPO.git
git push -u origin main
```

Ganti USERNAME dan NAMA-REPO dengan milik sendiri. Jangan gunakan perintah force push untuk menimpa repo lama. Pastikan repository Public dan berisi pom.xml, src/main, src/test serta README.md. Folder target tidak perlu diunggah.

Kumpulkan URL repository dan screenshot melalui https://forms.gle/vhEJu1m2k3tFQyEx7. Berdasarkan Modul 15, deadline 7 Desember 2026 pukul 23.59.
