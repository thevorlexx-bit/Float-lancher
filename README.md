# Float Launcher (Robi Island)

Pulau melayang di atas aplikasi lain, berisi peluncur aplikasi dan robot peliharaan Robi.
Tanpa API key. Semua jalan di perangkat.

Dibangun ulang berdasarkan daftar komponen FloatLauncher (OverlayService, MusicActivity,
ScreenWatchService, NotifService, RobotAlarmReceiver, RobotSettingsActivity) ditambah fitur Robi.

## Fitur
- Pulau hitam di atas layar, ketuk untuk membuka panel (tab Robi, Toko, Tema, Apps, Lain)
- Robi: sifat happy/marah/sedih, bentuk bulat/kucing/kotak, lapar dan haus, ngobrol + suara
- Streak harian memberi koin, koin untuk beli topi, kacamata, dasi kupu, mahkota
- Tema laut, gunung, hutan, malam, atau foto galeri
- Apps: peluncur aplikasi dari dalam pulau
- Musik: putar lagu dari file di HP
- Nonton bareng: Robi mengintip layar (MediaProjection) dan berkomentar, tanpa API key
- Notifikasi masuk tampil sekilas di pulau (perlu izin akses notifikasi)
- Pengingat jam tidur dan bangun dari Robi
- Senter, pintasan kamera foto dan video (memakai aplikasi kamera bawaan HP)

## Cara menjalankan
1. Buka folder ini di Android Studio (Koala atau lebih baru), tunggu Gradle sync.
2. Run di HP Android 8.0 ke atas.
3. Tekan "Beri izin tampil di atas aplikasi lain", aktifkan, kembali, lalu "Nyalakan Robi".
4. Ketuk pil hitam di atas layar.

## Catatan
- Kode belum pernah dikompilasi; build pertama mungkin menampilkan error kecil.
- Kamera di sini hanya pintasan ke kamera bawaan, bukan kamera sendiri seperti FloatLauncher asli.
- Musik hanya dari file lokal; belum ada musik online.
- Pengingat tidur belum dijadwalkan ulang otomatis setelah HP restart; buka pengaturannya lagi.
