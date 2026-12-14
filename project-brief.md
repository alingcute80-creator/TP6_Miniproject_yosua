# Project Brief — Agenda Tugas Siswa

| Komponen | Isi |
|---|---|
| Judul proyek | Agenda Tugas Siswa |
| Masalah | Siswa dapat lupa tugas yang belum dikerjakan dan membutuhkan pencatatan sederhana. |
| Pengguna utama | Siswa |
| Tujuan | Mencatat dan memantau status tugas melalui aplikasi console. |
| Fitur wajib | Tambah, tampilkan, cari, ubah status, simpan/muat data. |
| Fitur tambahan | Hapus tugas, filter status, statistik tugas. |
| Data yang dikelola | ID, judul, status selesai. |
| Validasi penting | ID dan judul tidak boleh kosong; ID tidak boleh duplikat; pilihan menu harus valid. |
| Penyimpanan | Berkas teks `agenda_tugas_tp6.txt`. |
| Batasan | Tidak menggunakan database atau antarmuka grafis. |
| Bukti keberhasilan | Fitur berjalan sesuai skenario uji dan data tetap tersedia setelah aplikasi dibuka ulang. |

## Kebutuhan
- Fungsional: menambah, menampilkan, mencari, mengubah status, menghapus, memfilter, melihat statistik, dan menyimpan/memuat tugas.
- Nonfungsional: menu mudah dipahami, validasi input, struktur kode terpisah, dan data tersimpan secara lokal.

## Pseudocode Alur Utama
1. Mulai.
2. Muat data tugas dari berkas.
3. Tampilkan menu.
4. Baca pilihan pengguna dan validasi.
5. Jalankan fitur sesuai pilihan.
6. Simpan data saat diminta atau saat keluar.
7. Ulangi menu sampai pengguna memilih keluar, lalu selesai.

## Fitur Statistik
Aplikasi menghitung jumlah tugas selesai dan belum selesai untuk memberi ringkasan progres.
