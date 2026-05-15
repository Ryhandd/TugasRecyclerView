# Tugas Pemrograman Mobile: Implementasi RecyclerView (Daftar Mahasiswa)

Proyek ini mendemonstrasikan penggunaan **RecyclerView** untuk menampilkan daftar data secara efisien dalam aplikasi Android. Fokus utama tugas ini adalah pembuatan custom adapter dan pengolahan layout list yang rapi.

## 📋 Deskripsi Tugas
Aplikasi menampilkan list data mahasiswa yang mencakup:
* **Foto Profil:** Diambil dari *resource* lokal (`res/drawable`) di sisi kiri.
* **Nama:** Nama lengkap mahasiswa.
* **NIM:** Nomor Induk Mahasiswa.
* **Prodi:** Program Studi.

## 🚀 Fitur & Komponen
* **RecyclerView:** Digunakan untuk menampilkan list data yang panjang dengan penggunaan memori yang efisien.
* **Custom Layout:** Menggunakan file XML tambahan (`item_mahasiswa.xml`) untuk mengatur tampilan setiap baris.
* **Adapter & ViewHolder:** Logika untuk menghubungkan data (Model) dengan tampilan (View).
* **Local Image Handling:** Menampilkan file gambar `.jpg` atau `.png` yang tersimpan di dalam folder `drawable`.

## 📂 Struktur Penting
* `MainActivity` -> Inisialisasi RecyclerView dan Data Source.
* `MahasiswaAdapter` -> Jembatan antara data dan tampilan list.
* `Mahasiswa` (Model) -> Kelas data untuk menampung Nama, NIM, Prodi, dan ID Foto.
* `item_mahasiswa.xml` -> Layout baris tunggal (menggunakan `LinearLayout` atau `ConstraintLayout`).

## ⚙️ Cara Menjalankan
1. Pastikan foto profil sudah dimasukkan ke dalam folder `app/src/main/res/drawable/`.
2. Buka proyek di **Android Studio**.
3. Sinkronkan Gradle.
4. Jalankan aplikasi pada Emulator atau Device fisik.

---

## 👤 Identitas Mahasiswa
* **Nama:** Rayhand N. U. Wumu
* **NIM:** 24024010
* **Kelas:** 4TI1
* **Program Studi:** Teknik Informatika

---
*Dokumentasi ini dibuat untuk keperluan akademik - 2026*