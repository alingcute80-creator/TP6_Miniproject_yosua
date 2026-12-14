# Agenda Tugas Siswa — JobSheet TP6

## Latar Belakang dan Masalah
Siswa perlu mencatat tugas sekolah agar tugas yang belum selesai dapat dipantau dan data tidak hilang ketika aplikasi ditutup.

## Pengguna dan Tujuan
Pengguna utama adalah siswa. Aplikasi console ini membantu mencatat, mencari, memperbarui status, menyaring, dan menghapus tugas.

## Fitur Utama
1. Menambahkan tugas dengan ID dan judul yang wajib diisi serta ID unik.
2. Menampilkan seluruh tugas.
3. Mencari tugas berdasarkan ID.
4. Mengubah status selesai/belum selesai.
5. Menyimpan dan memuat data dari `agenda_tugas_tp6.txt`.
6. Menghapus tugas berdasarkan ID.
7. Memfilter tugas berdasarkan status.
8. Menampilkan statistik tugas dan persentase penyelesaian.
9. Mengurutkan tugas berdasarkan judul.

## Teknologi dan Struktur Berkas
- Kotlin/JVM, JDK 17, Gradle Kotlin DSL.
- `src/main/kotlin/Model.kt`: data class `Tugas`.
- `src/main/kotlin/TugasService.kt`: aturan dan operasi data.
- `src/main/kotlin/Penyimpanan.kt`: baca/tulis berkas.
- `src/main/kotlin/Main.kt`: menu console dan interaksi pengguna.

## Cara Menjalankan
1. Pastikan JDK 17 atau lebih baru dan IntelliJ IDEA tersedia.
2. Buka IntelliJ IDEA, pilih **Open**, lalu pilih folder proyek ini.
3. Tunggu Gradle selesai melakukan sinkronisasi.
4. Buka `src/main/kotlin/Main.kt`, lalu jalankan `main()`.

Alternatif terminal (jika Gradle tersedia):
```bash
gradle run
```

## Contoh Penggunaan atau Output
```text
========== AGENDA TUGAS SISWA ==========
1. Tambah tugas
2. Tampilkan semua tugas
3. Cari tugas
4. Ubah status tugas
5. Simpan data
6. Hapus tugas
7. Filter tugas berdasarkan status
8. Lihat statistik tugas
0. Simpan dan keluar
Pilihan: 1
ID tugas: T01
Judul tugas: Membuat laporan Kotlin
Tugas berhasil ditambahkan.
```

## Hasil Pengujian
Daftar skenario dan kolom hasil aktual tersedia di `dokumentasi/pengujian.md`. Isi hasil aktual setelah menjalankan aplikasi di perangkat sendiri; jangan menganggap hasil yang diharapkan sebagai hasil aktual.

## Pembagian Tugas dan Branch
Proyek ini disiapkan sebagai contoh individu. Branch fitur yang disediakan: `fitur-hapus-filter` dan `fitur-statistik`. Jika dikerjakan dalam kelompok, sesuaikan pembagian tugas dengan anggota sebenarnya.

## Riwayat Pengembangan Ringkas
Repository lokal disertai riwayat commit contoh untuk memperlihatkan tahapan pengembangan. Sesuaikan nama/identitas dan tambahkan commit dari hasil pengujian serta perubahan yang benar-benar dilakukan.

## Keterbatasan dan Rencana Pengembangan
- Penyimpanan memakai berkas teks sederhana, bukan database.
- Aplikasi berjalan melalui terminal, bukan antarmuka Android.
- Pengembangan berikutnya dapat menambahkan kategori, tanggal tenggat, dan pengurutan berdasarkan tanggal.
