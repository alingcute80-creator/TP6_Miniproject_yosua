import java.io.File

object Penyimpanan {
    fun muat(file: File): MutableList<Tugas> {
        val hasil = mutableListOf<Tugas>()
        if (!file.exists()) return hasil

        file.forEachLine { baris ->
            val bagian = baris.split(";", limit = 3)
            if (bagian.size == 3) {
                val id = bagian[0].trim()
                val judul = bagian[1].trim()
                val selesai = bagian[2].trim().toBooleanStrictOrNull()
                if (id.isNotBlank() && judul.isNotBlank() && selesai != null &&
                    hasil.none { it.id.equals(id, ignoreCase = true) }) {
                    hasil.add(Tugas(id, judul, selesai))
                }
            }
        }
        return hasil
    }

    fun simpan(file: File, data: List<Tugas>) {
        file.parentFile?.mkdirs()
        val teks = data.joinToString("\n") {
            "${it.id};${it.judul.replace(";", ",")};${it.selesai}"
        }
        file.writeText(teks)
    }
}
