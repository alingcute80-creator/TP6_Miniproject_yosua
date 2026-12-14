import java.io.File

fun main() {
    val file = File("agenda_tugas_tp6.txt")
    val daftar = Penyimpanan.muat(file)
    val service = TugasService(daftar)
    var pilihan: Int

    do {
        println("\n========== AGENDA TUGAS SISWA ==========")
        println("1. Tambah tugas")
        println("2. Tampilkan semua tugas")
        println("3. Cari tugas")
        println("4. Ubah status tugas")
        println("5. Simpan data")
        println("6. Hapus tugas")
        println("7. Filter tugas berdasarkan status")
        println("8. Lihat statistik tugas")
        println("9. Urutkan tugas berdasarkan judul")
        println("0. Simpan dan keluar")
        print("Pilihan: ")
        pilihan = readlnOrNull()?.trim()?.toIntOrNull() ?: -1

        when (pilihan) {
            1 -> {
                print("ID tugas: ")
                val id = readlnOrNull().orEmpty()
                print("Judul tugas: ")
                val judul = readlnOrNull().orEmpty()
                println(if (service.tambah(id, judul)) "Tugas berhasil ditambahkan."
                else "Data tidak valid atau ID sudah digunakan.")
            }
            2 -> tampilkanDaftar(service.tampilkan())
            3 -> {
                print("ID yang dicari: ")
                val hasil = service.cari(readlnOrNull().orEmpty())
                if (hasil == null) println("Tugas tidak ditemukan.") else tampilkanDaftar(listOf(hasil))
            }
            4 -> {
                print("ID tugas: ")
                println(if (service.ubahStatus(readlnOrNull().orEmpty())) "Status tugas berhasil diubah."
                else "Tugas tidak ditemukan.")
            }
            5 -> {
                Penyimpanan.simpan(file, daftar)
                println("Data berhasil disimpan.")
            }
            6 -> {
                print("ID tugas yang akan dihapus: ")
                println(if (service.hapus(readlnOrNull().orEmpty())) "Tugas berhasil dihapus."
                else "Tugas tidak ditemukan.")
            }
            7 -> {
                print("Tampilkan (1) selesai atau (0) belum selesai? ")
                val status = readlnOrNull()?.trim()
                if (status == "1" || status == "0") tampilkanDaftar(service.filterStatus(status == "1"))
                else println("Masukkan hanya 1 atau 0.")
            }
            8 -> {
                val (selesai, belum) = service.statistik()
                println("Jumlah tugas       : ${selesai + belum}")
                println("Tugas selesai      : $selesai")
                println("Tugas belum selesai: $belum")
                println("Persentase selesai : ${service.persentaseSelesai()}%")
            }
            9 -> tampilkanDaftar(service.urutkanMenurutJudul())
            0 -> {
                Penyimpanan.simpan(file, daftar)
                println("Data disimpan. Program selesai.")
            }
            else -> println("Pilihan tidak tersedia. Masukkan angka 0 sampai 9.")
        }
    } while (pilihan != 0)
}

private fun tampilkanDaftar(data: List<Tugas>) {
    if (data.isEmpty()) {
        println("Belum ada tugas.")
        return
    }
    println("\nNo | ID | Judul | Status")
    data.forEachIndexed { indeks, tugas ->
        val status = if (tugas.selesai) "Selesai" else "Belum selesai"
        println("${indeks + 1} | ${tugas.id} | ${tugas.judul} | $status")
    }
}
