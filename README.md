# FormMaster - Aplikasi Input Data Android dengan Kotlin

## Deskripsi
FormMaster adalah aplikasi Android sederhana untuk input dan manajemen data menggunakan Kotlin. Aplikasi ini memungkinkan pengguna untuk:
- Input data (Nama, Email, Telepon, Alamat, Pesan)
- Validasi input secara real-time
- Menyimpan data ke database SQLite lokal
- Menampilkan daftar data dalam RecyclerView
- Menghapus data dengan konfirmasi
- Animasi UI yang menarik

## Fitur Utama

### ✅ Input Data
- Form input dengan Material Design
- Validasi lengkap untuk semua field wajib
- Clear error saat user mulai mengetik
- Loading state saat menyimpan data

### ✅ Penyimpanan Data
- Database SQLite dengan DatabaseHelper
- CRUD operations (Create, Read, Delete)
- Auto-generated timestamp

### ✅ Tampilan Data
- RecyclerView dengan card-based layout
- Format nomor telepon otomatis
- Format tanggal yang user-friendly
- Badge jumlah data
- Empty state saat tidak ada data

### ✅ User Experience
- Animasi fade-in untuk item RecyclerView
- Toast notifications untuk feedback
- Dialog konfirmasi sebelum hapus
- Material Design components

## Teknologi

- **Bahasa:** Kotlin
- **Min SDK:** API 21 (Android 5.0 Lollipop)
- **Target SDK:** API 34 (Android 14)
- **Database:** SQLite
- **UI:** Material Design Components

## Dependencies

```gradle
// AndroidX Core
implementation 'androidx.core:core-ktx:1.12.0'
implementation 'androidx.lifecycle:lifecycle-runtime-ktx:2.7.0'

// UI Components
implementation 'com.google.android.material:material:1.10.0'
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.cardview:cardview:1.0.0'

// ViewModel
implementation 'androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0'

// Testing
testImplementation 'junit:junit:4.13.2'
```

## Struktur Proyek

```
app/src/main/
├── java/com/example/formmaster/
│   ├── DatabaseHelper.kt          # SQLite database helper
│   ├── FormEntry.kt               # Data class + validation
│   ├── MainActivity.kt            # Form input activity
│   ├── DataListActivity.kt        # Data list activity
│   └── FormAdapter.kt             # RecyclerView adapter
│
├── res/
│   ├── layout/
│   │   ├── activity_main.xml      # Form input layout
│   │   ├── activity_data_list.xml # Data list layout
│   │   └── item_form_entry.xml    # RecyclerView item
│   ├── drawable/
│   │   ├── gradient_background.xml
│   │   ├── button_gradient.xml
│   │   ├── button_outline.xml
│   │   ├── badge_background.xml
│   │   ├── ic_email.xml
│   │   ├── ic_phone.xml
│   │   ├── ic_location.xml
│   │   ├── ic_calendar.xml
│   │   └── ic_delete.xml
│   └── values/
│       └── colors.xml
│
└── AndroidManifest.xml
```

## Cara Menggunakan

### 1. Import ke Android Studio

1. Buka Android Studio
2. File → Open
3. Pilih folder `kotlin-formmaster`
4. Tunggu Gradle sync selesai

### 2. Run Aplikasi

1. Pastikan emulator atau device sudah tersambung
2. Klik tombol Run (▶) di Android Studio
3. Pilih device target
4. Aplikasi akan terinstall dan berjalan

### 3. Gunakan Aplikasi

**Input Data:**
1. Isi form dengan data yang valid
2. Field dengan tanda (*) wajib diisi
3. Klik "Simpan Data"
4. Data akan tersimpan ke database

**Lihat Data:**
1. Klik tombol "Lihat Data Tersimpan"
2. Semua data akan ditampilkan dalam list
3. Klik icon hapus untuk menghapus data
4. Konfirmasi penghapusan akan muncul

## Validasi Input

### Nama Lengkap
- ✅ Wajib diisi
- ✅ Minimal 2 karakter
- ✅ Maksimal 50 karakter

### Email
- ✅ Wajib diisi
- ✅ Format email valid
- ✅ Maksimal 100 karakter

### Nomor Telepon
- ✅ Wajib diisi
- ✅ 10-15 digit (setelah pembersihan)
- ✅ Hanya angka yang dihitung

### Alamat Lengkap
- ✅ Wajib diisi
- ✅ Minimal 5 karakter
- ✅ Maksimal 200 karakter

### Pesan (Opsional)
- ⚪ Tidak wajib diisi
- ✅ Maksimal 500 karakter

## Database Schema

**Table: form_entries**

| Column     | Type    | Description              |
|------------|---------|---------------------------|
| id         | INTEGER | Primary key (auto)        |
| name       | TEXT    | Nama lengkap              |
| email      | TEXT    | Alamat email              |
| phone      | TEXT    | Nomor telepon             |
| address    | TEXT    | Alamat lengkap            |
| message    | TEXT    | Pesan (nullable)          |
| created_at | TEXT    | Timestamp (YYYY-MM-DD HH:mm:ss) |

## Testing

Proyek ini dilengkapi dengan unit tests untuk validasi FormEntry.

### Menjalankan Tests

```bash
./gradlew test
```

Atau di Android Studio:
1. Klik kanan pada `FormEntryTest.kt`
2. Pilih "Run 'FormEntryTest'"

### Test Coverage

- ✅ Valid input test
- ✅ Empty name test
- ✅ Short name test
- ✅ Empty email test
- ✅ Invalid email format test
- ✅ Empty phone test
- ✅ Short phone test
- ✅ Empty address test
- ✅ Short address test
- ✅ Multiple errors test

## Tips Pengembangan Lebih Lanjut

### 1. Fitur Edit Data
```kotlin
fun updateForm(id: Int, formEntry: FormEntry): Int {
    val db = writableDatabase
    val values = ContentValues().apply {
        put(COLUMN_NAME, formEntry.name)
        put(COLUMN_EMAIL, formEntry.email)
        // ... other fields
    }
    return db.update(TABLE_FORM_ENTRIES, values, "$COLUMN_ID = ?", arrayOf(id.toString()))
}
```

### 2. Fitur Pencarian
```kotlin
fun searchForms(query: String): List<FormEntry> {
    val db = readableDatabase
    val cursor = db.rawQuery(
        "SELECT * FROM $TABLE_FORM_ENTRIES WHERE $COLUMN_NAME LIKE ? OR $COLUMN_EMAIL LIKE ?",
        arrayOf("%$query%", "%$query%")
    )
    // ... parse results
}
```

### 3. Export ke CSV
```kotlin
fun exportToCSV(context: Context) {
    val forms = dbHelper.getAllForms()
    val csv = forms.joinToString("\n") {
        "${it.name},${it.email},${it.phone},${it.address}"
    }
    // ... save to file
}
```

### 4. Dark Mode
Tambahkan `res/values-night/colors.xml` untuk dark theme

### 5. Internationalization (i18n)
Pindahkan semua string ke `strings.xml` dan buat versi bahasa lain

## Troubleshooting

### Error: "R cannot be resolved"
**Solusi:**
- Build → Clean Project
- Build → Rebuild Project

### Error: Database corrupted
**Solusi:**
- Clear app data di device settings
- Atau uninstall dan install ulang aplikasi

### Layout tidak sesuai
**Solusi:**
- Pastikan semua drawable resources ada
- Periksa R.id references di Kotlin code

## Lisensi

Proyek ini dibuat untuk keperluan pembelajaran.

---

**Dibuat dengan ❤️ menggunakan Kotlin dan Android Studio**

**Agent:** Emergent E1  
**Tahun:** 2025  
**Platform:** Android
