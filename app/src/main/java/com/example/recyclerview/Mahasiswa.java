package com.example.recyclerview;

public class Mahasiswa {
    private String nim;
    private String nama;
    private String jurusan;
    private int foto;
    public Mahasiswa(String nim, String nama, String jurusan, int foto) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.foto = foto;
    }
    public int getFoto() {
        return foto;
    }
    public String getNim() {
        return nim;
    }
    public String getNama() {
        return nama;
    }
    public String getJurusan() {
        return jurusan;
    }
}
