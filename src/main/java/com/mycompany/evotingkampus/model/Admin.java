package com.mycompany.evotingkampus.model;

/** Akun panitia yang mengelola pemilihan. */
public final class Admin extends Pengguna {
    /** Membuat akun admin.
     * @param id identitas admin
     * @param nama nama admin
     * @param password password admin
     * @throws IllegalArgumentException jika data tidak valid
     */
    public Admin(String id, String nama, String password) {
        super(id, nama, password);
    }

    /** Mengembalikan peran admin.
     * @return peran admin
     */
    @Override public String getPeran() { return "Admin"; }
}
