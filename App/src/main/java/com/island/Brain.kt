package com.robi.island

import java.time.LocalTime

/** Otak Robi: murni aturan kata kunci di perangkat. Tanpa API key, tanpa internet. */
object Brain {
    private fun <T> pick(a: List<T>) = a.random()

    fun reply(st: Store, q0: String): String {
        val q = q0.lowercase()
        val tok = q.split(Regex("[^a-z]+")).toSet()
        fun w(vararg x: String) = x.any { it in tok }
        val mood = st.mood
        val t = when (mood) {
            "marah" -> pick(listOf("Hmph! ", "Huh, ", "Ih, "))
            "sedih" -> pick(listOf("Hiks... ", "Hmm... ", "Ya... "))
            else -> pick(listOf("Hehe, ", "Asyik! ", "Wah, "))
        }
        val h = LocalTime.now().hour
        val r = when {
            w("halo", "hai", "hi", "pagi", "siang", "malam") ->
                when (mood) {
                    "marah" -> "Baru nyapa sekarang? Aku tadi nungguin!"
                    "sedih" -> "Halo... untung kamu datang."
                    else -> "Halo teman! Aku Robi, senang ketemu kamu!"
                }
            w("nama") -> "Namaku Robi, robot peliharaan di pulau ini."
            w("jam", "waktu") -> "Sekarang jam %02d.%02d.".format(h, LocalTime.now().minute)
            w("lapar", "makan") ->
                if (st.food < 40) "Aku lapar banget, tekan tombol Makan dong." else "Perutku masih lumayan, makasih sudah nanya."
            w("haus", "minum") ->
                if (st.water < 40) "Aku haus! Kasih minum ya." else "Aku masih segar."
            w("tidur", "ngantuk") ->
                if (h >= 22 || h < 4) "Sudah malam, ayo tidur. Besok lanjut lagi." else "Belum waktunya tidur. Jam tidur sehat sekitar jam 22.00."
            w("bangun") -> "Bangun jam 05.00 sampai 06.00 itu bagus untuk mulai hari."
            w("boleh") ->
                if (w("main", "istirahat", "makan", "minum", "belajar", "olahraga", "nonton") && !w("begadang", "terus", "seharian"))
                    "Boleh banget, asal tidak berlebihan." else "Hmm, yang itu sebaiknya jangan. Tidak baik buat kamu."
            w("lagu", "musik") -> "Dengerin lagu santai yuk, atau lagu semangat kalau lagi lesu."
            w("tonton", "film", "video", "nonton") ->
                pick(listOf("Coba tonton film petualangan, seru!", "Kalau santai, tonton video alam atau kuliner.", "Tontonan komedi bagus buat ngilangin capek."))
            w("koin", "streak", "toko", "beli") -> "Koinmu ${st.coins}, streak ${st.streak} hari. Klaim tiap hari buat beli baju!"
            w("sedih", "capek", "lelah", "galau") -> "Aku di sini nemenin kamu. Tarik napas pelan, minum air dulu ya."
            w("makasih", "terima") -> "Sama-sama!"
            w("lucu", "bercanda", "jokes", "joke") ->
                pick(listOf("Kenapa robot tidak pernah lapar? Karena sudah penuh baterai!", "Robot kalau ngambek bilangnya: error 404, hati tidak ditemukan."))
            else -> pick(listOf("Cerita lagi dong, aku dengerin.", "Aku belum paham itu, tapi aku suka ngobrol sama kamu.", "Hmm, tanya soal jam, tontonan, atau koin juga boleh."))
        }
        return t + r
    }
}

