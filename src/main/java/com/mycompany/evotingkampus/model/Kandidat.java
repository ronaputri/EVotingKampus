package com.mycompany.evotingkampus.model;

/** Data kandidat dan jumlah suara agregat tanpa identitas pemilih. */
public final class Kandidat {
    private final int nomorUrut;
    private final String nama;
    private final String visi;
    private final String misi;
    private int jumlahSuara;

    /** Membuat kandidat baru dengan nol suara.
     * @param nomorUrut nomor positif kandidat
     * @param nama nama kandidat
     * @param visi visi kandidat
     * @param misi misi kandidat
     * @throws IllegalArgumentException jika nomor atau teks tidak valid
     */
    public Kandidat(int nomorUrut, String nama, String visi, String misi) {
        if (nomorUrut <= 0) {
            throw new IllegalArgumentException("Nomor urut harus lebih dari 0!");
        }
        this.nomorUrut = nomorUrut;
        this.nama = Validasi.wajib(nama, "Nama");
        this.visi = Validasi.wajib(visi, "Visi");
        this.misi = Validasi.wajib(misi, "Misi");
    }

    /** Mengembalikan nomor urut kandidat.
     * @return nomor urut kandidat
     */
    public int getNomorUrut() { return nomorUrut; }
    /** Mengembalikan nama kandidat.
     * @return nama kandidat
     */
    public String getNama() { return nama; }
    /** Mengembalikan visi kandidat.
     * @return visi kandidat
     */
    public String getVisi() { return visi; }
    /** Mengembalikan misi kandidat.
     * @return misi kandidat
     */
    public String getMisi() { return misi; }
    /** Mengembalikan jumlah suara kandidat.
     * @return jumlah suara kandidat
     */
    public int getJumlahSuara() { return jumlahSuara; }

    void tambahSuara() { jumlahSuara++; }
}
