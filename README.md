# GIWAHWEB Android App - Proyek Eclipse

## Deskripsi
Aplikasi Android sederhana untuk GIWAHWEB dengan tampilan:
- Header dengan avatar dan nama
- Deskripsi website
- 3 tombol untuk hosting dan domain
- Dekorasi awan di bagian bawah

## Cara Import ke Eclipse

### Prasyarat
1. **Eclipse IDE** dengan plugin Android Development Tools (ADT)
2. **Android SDK** terinstall
3. **Java JDK** terinstall

### Langkah Import Proyek

1. **Buka Eclipse**

2. **Import Proyek:**
   - Klik menu `File` → `Import...`
   - Pilih `Android` → `Existing Android Code Into Workspace`
   - Klik `Next`

3. **Pilih Folder Proyek:**
   - Klik tombol `Browse...`
   - Navigasi ke folder `android-project` dari workspace ini
   - Klik `Finish`

4. **Clean & Build:**
   - Klik menu `Project` → `Clean...`
   - Pilih proyek `GiwahwebApp`
   - Klik `OK`

5. **Generate R.java:**
   - Jika folder `gen` belum muncul, klik kanan pada proyek
   - Pilih `Android Tools` → `Fix Project Properties`

### Struktur Proyek

```
android-project/
├── AndroidManifest.xml          # Manifest aplikasi
├── project.properties           # Properties proyek Android
├── .project                     # File konfigurasi Eclipse
├── .classpath                   # Classpath Eclipse
├── res/                         # Resource folder
│   ├── layout/
│   │   └── activity_main.xml    # Layout utama (GIWAHWEB UI)
│   ├── values/
│   │   ├── strings.xml          # String resources
│   │   └── colors.xml           # Color resources
│   └── mipmap/                  # Icon aplikasi (perlu ditambahkan)
└── src/
    └── com/giwahweb/app/
        └── MainActivity.java    # Activity utama
```

## Fitur Layout (activity_main.xml)

### Komponen UI:
1. **RelativeLayout** sebagai root dengan background biru muda
2. **Header Box** dengan:
   - ImageView untuk avatar (lingkaran oranye)
   - TextView "GIWAHWEB"
3. **TextView Deskripsi**: "WEBSITE CEPAT DAN AMAN"
4. **3 Tombol dengan warna berbeda:**
   - Orange: "BELI HOSTING MURAH"
   - Red: "CEO DOMAIN MURAH"
   - Green: "BELI HOSTING UNTUK SEMUA"
5. **Dekorasi Awan** di bagian bawah (3 ImageView)

### Warna yang Digunakan:
- Background: `#87CEEB` (Sky Blue)
- Header: `#B0E0E6` (Powder Blue)
- Button Orange: `#FF6F3C`
- Button Red: `#E63946`
- Button Green: `#52B788`

## Fungsi MainActivity.java

- Mengatur event listener untuk setiap tombol
- Menampilkan Toast message saat tombol diklik
- Dapat dikembangkan lebih lanjut untuk integrasi API

## Catatan Penting

### Icon Aplikasi
Anda perlu menambahkan icon aplikasi ke folder `res/mipmap/`. Buat folder berikut:
```
res/mipmap-mdpi/ic_launcher.png
res/mipmap-hdpi/ic_launcher.png
res/mipmap-xhdpi/ic_launcher.png
res/mipmap-xxhdpi/ic_launcher.png
```

### Avatar Image
Untuk avatar di header, Anda bisa:
1. Menambahkan file gambar ke `res/drawable/`
2. Update ImageView di layout:
   ```xml
   android:src="@drawable/avatar"
   ```

### Cloud Icons
Untuk dekorasi awan yang lebih bagus:
1. Tambahkan icon awan ke `res/drawable/`
2. Update ImageView cloud:
   ```xml
   android:src="@drawable/cloud_icon"
   ```

## Troubleshooting

### Error: "R cannot be resolved"
- Clean project: `Project` → `Clean...`
- Fix project: Klik kanan proyek → `Android Tools` → `Fix Project Properties`

### Error: "Android SDK not found"
- Buka `Window` → `Preferences` → `Android`
- Set SDK Location ke folder Android SDK Anda

### Error: "Target Android API not found"
- Edit `project.properties`
- Ubah `target=android-29` ke versi API yang terinstall

## Pengembangan Selanjutnya

1. **Tambahkan Intent** untuk navigasi ke activity lain
2. **Integrasi API** untuk data hosting/domain real-time
3. **Tambahkan animasi** saat button diklik
4. **Implementasi RecyclerView** untuk menampilkan paket hosting
5. **Tambahkan SharedPreferences** untuk menyimpan preferensi user

## Lisensi
Proyek ini dibuat untuk keperluan pembelajaran.

---
**Dibuat oleh Agent Emergent** 🚀
**Untuk: GIWAHWEB Project**