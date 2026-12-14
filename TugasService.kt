class TugasService(private val daftar: MutableList<Tugas>) {
    fun tambah(id: String, judul: String): Boolean {
        val idBersih = id.trim()
        val judulBersih = judul.trim()
        if (idBersih.isBlank() || judulBersih.isBlank()) return false
        if (daftar.any { it.id.equals(idBersih, ignoreCase = true) }) return false
        daftar.add(Tugas(idBersih, judulBersih))
        return true
    }

    fun tampilkan(): List<Tugas> = daftar.toList()

    fun cari(id: String): Tugas? =
        daftar.find { it.id.equals(id.trim(), ignoreCase = true) }

    fun ubahStatus(id: String): Boolean {
        val tugas = cari(id) ?: return false
        tugas.selesai = !tugas.selesai
        return true
    }

    fun hapus(id: String): Boolean {
        val tugas = cari(id) ?: return false
        return daftar.remove(tugas)
    }

    fun filterStatus(selesai: Boolean): List<Tugas> =
        daftar.filter { it.selesai == selesai }

    fun urutkanMenurutJudul(): List<Tugas> =
        daftar.sortedBy { it.judul.lowercase() }

    fun persentaseSelesai(): Int =
        if (daftar.isEmpty()) 0 else (daftar.count { it.selesai } * 100) / daftar.size

    fun statistik(): Pair<Int, Int> {
        val jumlahSelesai = daftar.count { it.selesai }
        return jumlahSelesai to (daftar.size - jumlahSelesai)
    }
}
