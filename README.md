# TUGAS5 - Aplikasi Android Pasien

Aplikasi Android Kotlin untuk login dengan API dan menampilkan daftar pasien menggunakan RecyclerView.

## Fitur

- **Login dengan API** - Autentikasi menggunakan email dan password
- **Token Authentication** - Menyimpan dan menggunakan Bearer token
- **RecyclerView** - Menampilkan daftar pasien dengan CardView
- **Logout** - Logout dan hapus session

## Struktur Project

```
app/src/main/java/com/example/tugas5/
├── model/              # Data classes
│   ├── LoginRequest.kt
│   ├── LoginResponse.kt
│   ├── LoginData.kt
│   ├── User.kt
│   ├── Pasien.kt
│   ├── PasienResponse.kt
│   └── LogoutResponse.kt
├── network/            # Retrofit setup
│   ├── ApiService.kt
│   └── RetrofitClient.kt
├── repository/         # Repository pattern
│   └── ApiRepository.kt
├── adapter/            # RecyclerView adapter
│   └── PasienAdapter.kt
├── ui/                 # Activities
│   ├── LoginActivity.kt
│   └── PasienActivity.kt
└── utils/              # Utilities
    └── SessionManager.kt
```

## API Endpoints

### Login
- **URL**: `POST https://api.pahrul.my.id/api/login`
- **Body**: `{ "email": "admin@example.com", "password": "password" }`

### Get Pasien
- **URL**: `GET https://api.pahrul.my.id/api/pasien`
- **Header**: `Authorization: Bearer {token}`

### Logout
- **URL**: `POST https://api.pahrul.my.id/api/logout`
- **Header**: `Authorization: Bearer {token}`

## Dependencies

- Retrofit 2.9.0
- Gson Converter
- OkHttp Logging Interceptor
- Kotlin Coroutines
- Material Components
- RecyclerView
- CardView

## Cara Menjalankan

1. Buka project di Android Studio
2. Sync Gradle
3. Run aplikasi

## Login Credentials

- Email: `admin@example.com`
- Password: `password`
