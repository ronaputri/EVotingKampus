package com.mycompany.evotingkampus.model;

/** Akun mahasiswa dengan status pengambilan kode dan pemberian suara. */
public final class Pemilih extends Pengguna {
    private boolean sudahMengambilKode;
    private boolean sudahMemilih;

    /** Membuat akun pemilih.
     * @param npm nomor pokok mahasiswa berupa angka
     * @param nama nama mahasiswa
     * @param password password minimal tiga karakter
     * @throws IllegalArgumentException jika data tidak valid
     */
    public Pemilih(String npm, String nama, String password) {
        super(Validasi.npm(npm), nama, password);
    }

    /** Mengembalikan peran pemilih.
     * @return peran pemilih
     */
    @Override public String getPeran() { return "Pemilih"; }

    /** Memeriksa status terkait.
     * @return true jika kode sudah diterbitkan
     */
    public boolean isSudahMengambilKode() { return sudahMengambilKode; }

    /** Memeriksa status terkait.
     * @return true jika suara sudah dikirim
     */
    public boolean isSudahMemilih() { return sudahMemilih; }

    void tandaiMengambilKode() { sudahMengambilKode = true; }
    void tandaiMemilih() { sudahMemilih = true; }
}
