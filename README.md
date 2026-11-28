# Ulya Android · 0.1.0

Push proyek ke repo GitHub dengan GitHub Actions aktif untuk membangun APK di server GitHub. Workflow **Build Ulya debug APK** berjalan saat push ke `main` dan dapat dijalankan manual dari tab **Actions**. Setelah build sukses, unduh artefak **Ulya-debug**, ekstrak, lalu buka `Ulya-debug.apk` di HP.

Ulya adalah teman melayang dengan kacamata coral dan hijau, alis kuning, dan senyum kecil. Ketuk untuk menu cepat, ketuk dua kali untuk kartu musik, geser untuk memindahkan Ulya, atau tahan tiga detik untuk menyembunyikan Ulya. Setelah didiamkan, Ulya tidur. Bubble mengikuti posisi Ulya saat melayang.

## Build APK debug

1. Buka folder proyek di Android Studio.
2. Gunakan JDK 17 atau JDK 21 dan pasang Android SDK Platform 35 serta Build Tools 35.0.0 lewat SDK Manager.
3. Sinkronkan proyek saat PC terhubung ke internet agar Gradle dapat mengambil dependensi. Proyek sudah menyertakan Gradle Wrapper 8.11.1.
4. Di terminal Windows dalam folder proyek, jalankan `.\gradlew.bat :app:assembleDebug`. Hasilnya ada di `app/build/outputs/apk/debug/app-debug.apk`.

## Coba di HP

Trial ini menargetkan Android 8.0 ke atas. Buka APK debug yang sudah dibuat, lalu ikuti langkah berikut.

1. Buka **Izin & panduan instalasi**, pilih **Tampil di atas aplikasi**, aktifkan izin untuk Ulya, lalu kembali dan pilih **Tampilkan Ulya**.
2. Dari halaman yang sama, aktifkan **Akses notifikasi dan musik**. Status izin diperbarui saat kembali dari Setelan Android. **Panduan pemasangan APK** mengarah ke unduhan build di GitHub.
3. Dengan layar terbuka, kirim pesan percakapan dari aplikasi seperti WhatsApp atau Discord. Bubble menampilkan ikon, nama pengirim jika tersedia, dan pesan. Notifikasi aplikasi biasa tampil dengan judul dan isi aslinya, sementara notifikasi sistem dan notifikasi yang berlangsung terus tetap berada di panel Android. Bubble tampil selama 3,5 detik lalu kembali ke kartu musik jika tersedia.
4. Putar lagu dari aplikasi musik untuk melihat CD berputar. Foto album muncul jika pemutar menyediakannya. Judul lagu dan nama artis tampil jika pemutar menyediakannya. Ketuk Ulya dua kali untuk menyembunyikan atau membuka kartu musik. Ulya menyimpan pilihan ini dan membuka kartu begitu sesi musik tersedia. Geser Ulya untuk melihat kartu pindah sisi. Coba juga tombol jeda, lanjut, sebelumnya, dan berikutnya.
5. Geser Ulya, putar layar, lalu tahan karakter selama tiga detik untuk menyembunyikan. Beberapa layar sistem dan aplikasi dapat menyembunyikan overlay.

Aktifkan **Mode Tenang** untuk menjeda bubble notifikasi. Buka **Notifikasi per aplikasi** untuk memilih **Sembunyikan**, **Ikon saja**, **Nama pengirim (percakapan)**, atau **Pratinjau lengkap**. Untuk notifikasi biasa, pilihan nama pengirim hanya menampilkan ikon. Perubahan membersihkan pratinjau yang masih tampil atau antre.

Ketuk bubble untuk membuka tujuan yang disediakan aplikasi, atau geser bubble ke samping untuk menutupnya. Aktifkan **Menepi otomatis** agar Ulya menepi ketika Android melaporkan keyboard atau tampilan layar penuh. Ketika **Mode Tenang** berakhir, Ulya menampilkan jumlah notifikasi per aplikasi. **Mulai fokus 25 menit** menepikan Ulya hingga sesi selesai atau dihentikan.

Izin akses notifikasi Android terpisah dari izin Ulya untuk menampilkan notifikasinya sendiri. Akses notifikasi dan sesi musik diproses di perangkat, tanpa menyimpan isi pesan. Build APK dan perilaku perangkat asli perlu diuji dengan toolchain Android dan HP yang terhubung.

## Tampilan Ulya

Dashboard menggunakan palet navy, cocoa, dan mint dengan outline serta bayangan tegas. Buka **Karakter Ulya** untuk memilih **Ulya Klasik**, **Momo · Persik**, **Piko · Awan**, atau **Lumi · Bintang**. Pilihan tersimpan dan langsung dipakai di dashboard serta saat Ulya melayang. Kacamata dua warna adalah bagian dari karakter Ulya Klasik. Opsi bingkai tipis berlaku untuk karakter alternatif. Saat melayang, Ulya tampil langsung di atas layar dengan latar transparan. **Animasi bubble** mengatur gerakan ikon pintasan serta transisi kartu.

## Menu cepat dan pengingat

Ketuk Ulya sekali untuk membuka atau menutup ikon pintasan yang menyebar ke sisi layar yang lebih lapang. Ketuk dua kali untuk membuka atau menyembunyikan kartu musik, dan tahan tiga detik untuk menyembunyikan Ulya. Kartu musik punya tombol sebelumnya, putar atau jeda, berikutnya, acak, dan ulang jika pemutar mendukungnya.

Buka **Kalender cepat**, pilih tanggal serta jam, lalu isi nama acara. Android dapat meminta izin **Alarm & pengingat** dan izin notifikasi. Saat pengingat berbunyi, Ulya mencoba muncul selama 10 detik meskipun sebelumnya tersembunyi. Notifikasi sistem menjadi cadangan ketika layar terkunci atau sistem membatasi overlay. Pengingat yang belum berbunyi dijadwalkan lagi setelah reboot.

Tombol **Daya** membuka menu daya Android. **Kunci** dan **Screenshot** memerlukan Android 9 atau lebih baru. Aktifkan **Ulya · Tombol cepat** melalui menu aksesibilitas untuk memakai ketiga aksi tersebut. Layanan tombol cepat tidak membaca isi layar. Home dan senter tersedia langsung jika didukung perangkat.

## Pintasan dan lirik

Buka **Pilih pintasan menu** untuk memilih ikon yang muncul saat Ulya diketuk. Di kartu musik, ketuk ikon lirik untuk memunculkan panel di bawah judul, artis, dan CD. Setelah izin pencarian disetujui, Ulya mencari lirik lagu aktif di LRCLIB menggunakan judul dan artis selama panel ditampilkan. Lirik mengikuti posisi lagu jika data waktu tersedia.

Jika muncul **Restricted setting**, dari **Izin & panduan instalasi** pilih **Buka info aplikasi Ulya**, ketuk ⋮, pilih **Allow restricted settings**, lalu aktifkan akses yang diminta melalui Setelan Android. Setelah Aksesibilitas **Ulya · Tombol cepat** aktif, tombol Daya, Kunci, dan Screenshot memanggil aksi sistem. Daya tetap meminta pilihan pada menu daya.
