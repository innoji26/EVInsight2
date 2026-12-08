package com.innoji.evinsight2.ui.education

data class EvEducationTopic(
    val id: String,
    val title: String,
    val summary: String,
    val content: String
)

object EvEducationContent {
    const val EXTRA_TOPIC_ID = "extra_topic_id"

    val topics = listOf(
        EvEducationTopic(
            id = "history",
            title = "Sejarah Kendaraan Listrik",
            summary = "Perjalanan EV dari eksperimen abad ke-19 sampai era baterai modern.",
            content = """
                Kendaraan listrik bukan teknologi baru. Gagasan kendaraan bertenaga listrik sudah muncul sejak abad ke-19, bahkan sebelum mobil bensin menjadi dominan.

                Awal perkembangan
                - Pada 1820-an hingga 1830-an, penemu di Eropa mulai bereksperimen dengan motor listrik dan kendaraan kecil bertenaga baterai.
                - Robert Anderson dari Skotlandia sering disebut sebagai salah satu tokoh awal yang membuat kereta listrik kasar pada periode 1832-1839.
                - Tahun 1881, Gustave Trouve mendemonstrasikan kendaraan roda tiga listrik di Paris.
                - Tahun 1888, Flocken Elektrowagen dari Jerman sering disebut sebagai salah satu mobil listrik awal yang benar-benar menyerupai mobil.

                Masa populer awal
                Pada akhir 1800-an sampai awal 1900-an, mobil listrik sempat populer karena lebih senyap, lebih mudah dinyalakan, dan tidak mengeluarkan asap langsung. Di kota besar, kendaraan listrik juga pernah digunakan sebagai taksi dan kendaraan pengiriman.

                Mengapa sempat kalah?
                Mobil bensin kemudian menjadi dominan karena beberapa faktor: produksi massal membuat harga lebih murah, bahan bakar bensin mudah didapat, jarak tempuh lebih jauh, dan proses isi ulang energi jauh lebih cepat dibanding baterai masa itu.

                Kebangkitan modern
                Minat terhadap EV kembali naik ketika teknologi baterai lithium-ion berkembang, isu polusi udara makin serius, dan efisiensi motor listrik terbukti sangat tinggi. EV modern juga didukung software, regenerative braking, fast charging, dan jaringan charging station yang terus berkembang.

                Intinya, EV bukan tren tiba-tiba. EV adalah teknologi lama yang menjadi semakin relevan karena baterai, elektronik daya, dan infrastruktur charging sudah jauh lebih matang.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "definition",
            title = "Pengertian dan Cara Kerja",
            summary = "Dasar EV: baterai, motor listrik, inverter, dan regenerative braking.",
            content = """
                Kendaraan listrik adalah kendaraan yang menggunakan energi listrik untuk menggerakkan motor. Energi biasanya disimpan di baterai bertegangan tinggi, lalu dikontrol oleh sistem elektronik agar motor bisa menghasilkan torsi untuk memutar roda.

                Komponen utama
                - Baterai traksi: menyimpan energi listrik untuk berkendara.
                - Motor listrik: mengubah energi listrik menjadi gerak.
                - Inverter/controller: mengatur aliran listrik dari baterai ke motor.
                - On-board charger: mengubah listrik AC dari rumah atau charger AC menjadi DC untuk baterai.
                - DC-DC converter: menurunkan tegangan tinggi menjadi tegangan rendah untuk sistem 12V.
                - Port charging: tempat kendaraan menerima daya dari charger.

                Cara kerja singkat
                Saat pedal akselerator diinjak, sistem membaca permintaan tenaga, lalu mengatur listrik dari baterai ke motor. Motor listrik dapat menghasilkan torsi besar sejak putaran rendah, sehingga EV terasa responsif dan halus.

                Regenerative braking
                Saat deselerasi, sebagian energi gerak dapat diubah kembali menjadi listrik dan disimpan ke baterai. Ini membantu mengurangi energi terbuang dan bisa membuat kampas rem lebih awet, terutama di lalu lintas perkotaan.

                Emisi
                EV murni tidak menghasilkan emisi gas buang dari knalpot karena tidak memiliki pembakaran di kendaraan. Namun, total emisi tetap bergantung pada sumber listrik yang digunakan untuk mengisi baterai.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "types",
            title = "Jenis Kendaraan Listrik",
            summary = "BEV, HEV, PHEV, dan FCEV punya karakter penggunaan yang berbeda.",
            content = """
                Tidak semua kendaraan listrik bekerja dengan cara yang sama. Ada beberapa kategori yang perlu dipahami sebelum memilih.

                BEV atau Battery Electric Vehicle
                BEV adalah kendaraan listrik murni. Kendaraan ini tidak memakai mesin bensin, tidak punya knalpot, dan seluruh tenaga geraknya berasal dari baterai. Cocok untuk pengguna yang punya akses charging dan ingin biaya operasional lebih efisien.

                HEV atau Hybrid Electric Vehicle
                HEV menggabungkan mesin bensin dan motor listrik, tetapi baterainya tidak diisi dari colokan eksternal. Sistem akan mengisi baterai dari mesin dan regenerative braking. Cocok untuk transisi dari kendaraan bensin karena pengguna tidak perlu mencari charger.

                PHEV atau Plug-in Hybrid Electric Vehicle
                PHEV punya mesin bensin, motor listrik, dan baterai yang bisa diisi dari luar. Untuk perjalanan pendek, PHEV bisa berjalan dalam mode listrik. Untuk perjalanan jauh, mesin bensin tetap bisa digunakan.

                FCEV atau Fuel Cell Electric Vehicle
                FCEV menghasilkan listrik dari hidrogen di dalam kendaraan. Emisi langsungnya berupa uap air, tetapi infrastrukturnya masih jauh lebih terbatas dibanding charging EV baterai.

                Mana yang paling cocok?
                - Pilih BEV jika rute harian jelas dan akses charging tersedia.
                - Pilih HEV jika ingin efisiensi lebih baik tanpa mengubah kebiasaan isi energi.
                - Pilih PHEV jika ingin mode listrik untuk harian tetapi tetap fleksibel untuk jarak jauh.
                - FCEV cocok untuk wilayah dengan infrastruktur hidrogen yang mendukung.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "pros_cons",
            title = "Kelebihan dan Kekurangan",
            summary = "EV punya efisiensi tinggi, tetapi tetap punya kompromi di harga dan charging.",
            content = """
                Kelebihan
                - Biaya energi per kilometer sering lebih rendah dibanding bensin, terutama jika charging dilakukan di rumah atau pada tarif listrik yang lebih murah.
                - Motor listrik punya torsi instan, sehingga akselerasi terasa halus dan responsif.
                - EV murni punya lebih sedikit komponen bergerak dibanding mesin pembakaran, sehingga beberapa kebutuhan servis rutin berkurang.
                - Regenerative braking dapat mengurangi keausan rem.
                - Kabin cenderung lebih senyap karena tidak ada getaran mesin pembakaran.
                - Tidak ada emisi knalpot pada BEV, sehingga membantu mengurangi polusi lokal di area perkotaan.

                Kekurangan
                - Harga beli awal masih bisa lebih tinggi, terutama karena biaya baterai.
                - Waktu charging lebih lama dibanding isi BBM.
                - Pengalaman perjalanan jauh sangat bergantung pada ketersediaan charging station dan kompatibilitas konektor.
                - Jarak tempuh bisa turun karena kecepatan tinggi, beban berat, tanjakan, penggunaan AC/heater, atau suhu ekstrem.
                - Penggantian baterai di luar garansi dapat menjadi biaya besar.

                Cara melihatnya secara realistis
                EV paling terasa manfaatnya ketika pola perjalanan harian bisa diprediksi dan pengguna punya akses charging yang nyaman. Untuk perjalanan antarkota, perencanaan rute dan waktu charging menjadi bagian penting dari pengalaman berkendara.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "charging",
            title = "Charging dan Infrastruktur",
            summary = "Kenali Level 1, Level 2, DC fast charging, port, dan konektor.",
            content = """
                Charging EV dibedakan berdasarkan sumber listrik, daya, dan kecepatan pengisian. Waktu charging dipengaruhi kapasitas baterai, sisa baterai, daya charger, kemampuan on-board charger, suhu baterai, dan kurva charging kendaraan.

                Level 1
                Menggunakan listrik AC 120V di standar Amerika Serikat. Dayanya rendah dan cocok untuk kebutuhan sangat ringan. AFDC mencatat contoh sekitar 5 mil jarak per 1 jam charging pada asumsi daya tertentu.

                Level 2
                Menggunakan listrik AC 240V untuk rumah atau 208V untuk fasilitas komersial. Ini umum dipakai untuk charging rumah, kantor, dan publik. AFDC memberi contoh sekitar 25 mil jarak per 1 jam charging, tergantung daya dan kendaraan.

                DC fast charging
                Charger DC mengirim daya langsung ke baterai melalui sistem fast charging kendaraan. Cocok untuk perjalanan jauh atau isi cepat di rest area. AFDC memberi kisaran sekitar 100 sampai 200+ mil per 30 menit, tetapi angka nyata sangat bergantung pada kendaraan dan charger.

                Istilah penting
                - Station location: lokasi fisik tempat charger berada.
                - Charging port: unit/port yang mengisi satu kendaraan pada satu waktu.
                - Connector: colokan yang masuk ke kendaraan, misalnya CCS, CHAdeMO, J1772, atau NACS/J3400 di beberapa pasar.

                Tips charging
                - Untuk harian, charging di rumah biasanya paling praktis.
                - Untuk perjalanan jauh, cek rute, tipe konektor, daya charger, dan status charger sebelum berangkat.
                - Jangan menganggap semua fast charger punya kecepatan sama; kendaraan juga punya batas penerimaan daya.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "battery",
            title = "Baterai dan Perawatan",
            summary = "Lithium-ion, siklus baterai, suhu, garansi, dan second life.",
            content = """
                Baterai adalah komponen paling penting dan paling mahal dalam EV. Mayoritas BEV dan PHEV modern memakai baterai lithium-ion karena kepadatan energi tinggi, efisiensi baik, rasio daya terhadap bobot bagus, dan self-discharge rendah.

                Hal yang memengaruhi baterai
                - Siklus charge-discharge: baterai punya jumlah siklus terbatas.
                - Suhu ekstrem: panas tinggi dan dingin ekstrem dapat memengaruhi performa serta usia baterai.
                - Kebiasaan charging: sering membiarkan baterai kosong total atau penuh 100% terlalu lama bisa mempercepat degradasi pada sebagian kimia baterai.
                - Fast charging berlebihan: berguna saat perlu, tetapi penggunaan terlalu sering dapat menambah panas dan beban pada baterai.

                Praktik perawatan
                - Ikuti rekomendasi pabrikan di buku manual.
                - Untuk penggunaan harian, gunakan batas charging yang disarankan kendaraan jika tersedia.
                - Hindari membiarkan baterai 0% dalam waktu lama.
                - Jika kendaraan lama tidak dipakai, simpan pada level baterai sedang sesuai manual.
                - Pastikan sistem pendingin baterai dicek jika pabrikan mewajibkan pemeriksaan berkala.

                Garansi dan umur pakai
                Banyak pabrikan memberi garansi baterai EV sekitar 8 tahun atau 100.000 mil di pasar tertentu. AFDC juga mencatat baterai EV dirancang untuk umur panjang, walau akhirnya tetap akan mengalami penurunan kapasitas.

                Second life dan daur ulang
                Baterai yang tidak lagi ideal untuk kendaraan masih bisa punya kapasitas tersisa untuk penyimpanan energi statis. Daur ulang baterai penting karena dapat mengembalikan material bernilai ke rantai pasok dan mengurangi limbah berbahaya.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "tips",
            title = "Tips Penggunaan Harian",
            summary = "Cara berkendara agar range lebih stabil dan komponen lebih awet.",
            content = """
                Range EV bukan angka tetap. Jarak tempuh dapat berubah karena gaya berkendara, suhu, kontur jalan, tekanan ban, beban, kondisi lalu lintas, dan penggunaan AC/heater.

                Tips efisiensi
                - Akselerasi halus dan hindari pengereman mendadak.
                - Gunakan regenerative braking dengan bijak di lalu lintas kota.
                - Jaga tekanan ban sesuai rekomendasi pabrikan.
                - Kurangi barang tidak perlu di bagasi.
                - Gunakan mode Eco saat ingin range lebih jauh.
                - Rencanakan rute, terutama jika melewati tol, tanjakan, atau daerah minim charger.
                - Pre-condition kabin saat mobil masih terhubung charger jika fitur tersedia, agar energi baterai saat berkendara tidak banyak dipakai untuk pendinginan/pemanasan awal.

                Kebiasaan perjalanan jauh
                - Mulai perjalanan dengan baterai cukup.
                - Siapkan charger alternatif di rute.
                - Perhatikan estimasi tiba di charger, bukan hanya persentase baterai saat berangkat.
                - Jangan menunggu terlalu rendah jika area charger berikutnya belum pasti.

                Yang perlu dipahami
                Kecepatan tinggi biasanya membuat konsumsi energi meningkat tajam karena hambatan udara. Karena itu, berkendara stabil dan tidak terlalu agresif sering lebih efektif daripada sekadar mengejar charger berikutnya dengan cepat.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "operational_cost",
            title = "Biaya Operasional",
            summary = "Komponen biaya EV: listrik, servis, ban, asuransi, dan depresiasi.",
            content = """
                Biaya operasional EV biasanya dilihat dari total biaya pemakaian, bukan hanya harga beli. Dalam banyak kondisi, biaya energi per kilometer EV bisa lebih rendah dibanding kendaraan bensin, terutama jika pengguna sering mengisi daya di rumah.

                Komponen biaya utama
                - Biaya listrik: dipengaruhi tarif listrik, efisiensi kendaraan, gaya berkendara, dan tempat charging.
                - Biaya charging publik: fast charging biasanya lebih mahal daripada charging rumah, tetapi berguna untuk perjalanan jauh.
                - Servis rutin: BEV tidak membutuhkan oli mesin, busi, filter oli, atau komponen mesin pembakaran lain.
                - Ban: EV cenderung lebih berat dan torsi instannya besar, sehingga tekanan ban dan rotasi ban perlu diperhatikan.
                - Rem: regenerative braking dapat mengurangi keausan kampas rem.
                - Asuransi: bisa berbeda tergantung harga kendaraan, biaya komponen, dan kebijakan perusahaan asuransi.
                - Depresiasi: nilai jual kembali dipengaruhi merek, kondisi baterai, garansi, dan perkembangan teknologi.

                Contoh cara menghitung sederhana
                Jika EV memakai 15 kWh untuk 100 km, maka konsumsi energinya 0,15 kWh per km. Biaya per km dapat dihitung:
                tarif listrik per kWh x 0,15.

                Jika tarif listrik Rp1.500 per kWh, estimasi biaya energi menjadi sekitar Rp225 per km. Angka ini hanya contoh, karena tarif, efisiensi, dan kondisi jalan bisa berbeda.

                Mengapa BEV bisa lebih murah dirawat?
                Menurut AFDC/US Department of Energy, kendaraan listrik murni umumnya membutuhkan lebih sedikit perawatan dibanding kendaraan konvensional karena punya lebih sedikit komponen bergerak, lebih sedikit fluida rutin, dan brake wear dapat berkurang karena regenerative braking.

                Hal yang tetap perlu dianggarkan
                EV tetap butuh servis ban, rem, suspensi, filter kabin, wiper, cairan pendingin tertentu, alignment, dan pengecekan software/sistem baterai sesuai rekomendasi pabrikan.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "myths_facts",
            title = "Mitos dan Fakta",
            summary = "Meluruskan anggapan umum tentang EV dengan penjelasan praktis.",
            content = """
                Mitos: EV selalu tidak ramah lingkungan karena listriknya bisa berasal dari batu bara.
                Fakta: EV murni tidak menghasilkan emisi knalpot. Emisi total memang bergantung pada sumber listrik, tetapi efisiensi powertrain listrik tinggi dan emisi lokal di jalan berkurang.

                Mitos: Baterai EV cepat rusak dan pasti mahal diganti.
                Fakta: Baterai EV dirancang untuk umur panjang. Banyak pabrikan memberi garansi baterai bertahun-tahun. Kapasitas akan menurun seiring waktu, tetapi penurunannya tidak selalu berarti kendaraan langsung tidak bisa dipakai.

                Mitos: EV tidak bisa dipakai hujan atau melewati genangan.
                Fakta: EV produksi massal dirancang dengan standar keselamatan dan sistem tegangan tinggi yang terisolasi. Pengguna tetap harus mengikuti batas aman kendaraan dan tidak menerobos banjir, sama seperti kendaraan lain.

                Mitos: Charging harus selalu sampai 100%.
                Fakta: Untuk harian, banyak kendaraan menyediakan rekomendasi batas charging yang lebih rendah agar baterai lebih awet. Charging 100% tetap berguna sebelum perjalanan jauh jika pabrikan mengizinkan.

                Mitos: Fast charging adalah cara terbaik setiap hari.
                Fakta: Fast charging sangat membantu di perjalanan jauh, tetapi charging lambat atau sedang di rumah/kantor biasanya lebih nyaman dan dapat mengurangi panas berlebih pada baterai.

                Mitos: EV tidak punya perawatan.
                Fakta: EV punya lebih sedikit perawatan mesin, tetapi tetap butuh perawatan ban, rem, suspensi, filter kabin, cairan tertentu, sistem pendingin, dan update software.

                Mitos: Semua charger EV sama.
                Fakta: Charger berbeda berdasarkan level, daya, konektor, jaringan, dan kompatibilitas kendaraan. Karena itu, pengguna perlu mengecek jenis konektor dan daya charger sebelum perjalanan.
            """.trimIndent()
        ),
        EvEducationTopic(
            id = "dos_donts",
            title = "Do and Don't",
            summary = "Kebiasaan aman saat charging, berkendara, dan merawat EV.",
            content = """
                Do
                - Gunakan charger dan kabel yang sesuai standar kendaraan.
                - Cek kondisi kabel, konektor, dan port sebelum charging.
                - Pastikan konektor terpasang rapat sebelum memulai charging.
                - Ikuti instruksi pabrikan untuk batas charging harian.
                - Gunakan aplikasi atau panel kendaraan untuk memantau status charging.
                - Pahami lokasi emergency release charger jika kendaraan menyediakannya.
                - Servis kendaraan sesuai jadwal, termasuk ban, rem, cairan pendingin, filter kabin, dan update software jika tersedia.

                Don't
                - Jangan mencabut konektor secara paksa saat proses charging masih terkunci.
                - Jangan memakai adaptor atau kabel yang kualitas dan rating dayanya tidak jelas.
                - Jangan menutup peringatan suhu baterai, sistem charging, atau high voltage.
                - Jangan mencuci area port charging dengan tekanan air tinggi saat port terbuka.
                - Jangan membiarkan baterai kosong total dalam waktu lama.
                - Jangan mengandalkan satu charger saja untuk perjalanan jauh.

                Saat terjadi masalah
                Jika muncul peringatan high voltage, bau terbakar, charger panas berlebihan, atau kendaraan tidak normal setelah charging, hentikan penggunaan dan ikuti panduan manual. Sistem tegangan tinggi EV bukan area untuk dibongkar sendiri.
            """.trimIndent()
        )
    )

    fun getTopic(id: String?): EvEducationTopic {
        return topics.firstOrNull { it.id == id } ?: topics.first()
    }
}
