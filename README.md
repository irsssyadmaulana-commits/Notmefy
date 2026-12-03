# Notmefy — Auto-Updating YouTube Music Android Client (.APK)

## Fitur Otomatis & Premium Gratis
1. **100% Auto-Update Lagu & Charts (Tanpa Input Manual)**:
   - Mengambil **Quick Picks**, **Top Charts**, **New Releases**, dan **Infinite Auto-Radio** langsung dari YouTube Music InnerTube API (`WEB_REMIX` & `ANDROID_MUSIC`) secara real-time + background sync via `WorkManager`.
2. **Dukungan YouTube Cookie (Opsional / Satu-Klik Login)**:
   - Bisa langsung dipakai tanpa login (Guest Auto-Mode).
   - Atau masuk ke tab **Studio & Sync -> One-Tap Login YouTube Music** untuk otomatis menangkap cookie (`SAPISID` / `SAPISIDHASH`) dan menyinkronkan **Liked Music** pribadi kamu secara otomatis.
3. **Semua Fitur Spotify Premium Gratis**:
   - Background playback saat layar mati (`MediaSessionService` + `ExoPlayer`), bebas iklan, 5-Band Hardware Equalizer + Bass Boost, Zero-Repeat Fisher-Yates Smart Shuffle, dan Lirik Bilingual Otomatis (EN + ID).

## Cara Build Jadi File `.apk` Otomatis (Tanpa Android Studio Berat)
1. Buat repository baru di **GitHub**, lalu upload seluruh isi folder ini ke repository tersebut.
2. Buka tab **Actions** di repository GitHub kamu -> pilih workflow **Build Notmefy Android APK** -> klik **Run workflow**.
3. Tunggu ~2–3 menit, lalu download file **`Notmefy-v1.0-debug`** di bagian **Artifacts** yang berisi file **`app-debug.apk`** siap install di HP Android!
