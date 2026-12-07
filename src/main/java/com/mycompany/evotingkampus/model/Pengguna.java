package com.mycompany.evotingkampus.model;

/** Kelas induk akun admin dan pemilih (enkapsulasi dan inheritance). */
public abstract class Pengguna {
    private final String id;
    private final String nama;
    private final String password;

    /** Membuat akun dengan data yang valid.
     * @param id identitas akun
     * @param nama nama pengguna
     * @param password password akun
     * @throws IllegalArgumentException jika data kosong atau password terlalu pendek
     */
    protected Pengguna(String id, String nama, String password) {
        this.id = Validasi.wajib(id, "ID");
        this.nama = Validasi.wajib(nama, "Nama");
        this.password = Validasi.password(password);
    }

    /** Mengembalikan identitas akun.
     * @return identitas akun
     */
    public String getId() { return id; }

    /** Mengembalikan nama pengguna.
     * @return nama pengguna
     */
    public String getNama() { return nama; }

    /** Memeriksa password tanpa memberikan akses ke atribut password.
     * @param input password masukan
     * @return true jika cocok
     */
    public boolean cekPassword(String input) { return password.equals(input); }

    /** Mengembalikan peran pengguna dalam aplikasi.
     * @return peran pengguna dalam aplikasi
     */
    public abstract String getPeran();
}
