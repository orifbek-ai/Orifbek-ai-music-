# 🎵 Orifbek AI Music: AI Studio

Tasavvuringizni musiqaga aylantiring.

Professional AI Music Generator for Android.

Version: 1.0.0
Status: 🚧 Development# Orifbek AI Music Generator

Bepul AI orqali musika yaratadigan Android ilovasi. Play Market uchun tayyor.

## 🎵 Xususiyatlar

✅ **AI Musika Yaratish** - Tavsif orqali muzika yaratish
✅ **Bepul Xizmat** - Hech qanday to'lov yo'q
✅ **Offline Qo'llab-quvvatlash** - Ba'zi xususiyatlar offline ishlaydigan qilib o'rnatilishi mumkin
✅ **Play Market Uchun Tayyor** - Barcha qaydlar bajarilgan
✅ **Modern UI** - Material Design 3

## 🚀 Boshlash

### Talablar

- Android Studio Arctic Fox yoki yangi versiya
- JDK 11+
- Android SDK 21+ (Tavsiya: 34)

### O'rnatish va Build

```bash
# Repos'ni klonlash
git clone https://github.com/orifbek-ai/Orifbek-ai-music-.git
cd Orifbek-ai-music-

# Dependenciesni o'rnatish
./gradlew build

# Debug APK yaratish
./gradlew assembleDebug

# Release APK yaratish
./gradlew assembleRelease
```

## 📦 APK Lokatsiyasi

- **Debug APK**: `app/build/outputs/apk/debug/app-debug.apk`
- **Release APK**: `app/build/outputs/apk/release/app-release.apk`

## 🔐 Play Market'ga Yuborish uchun

### 1. Keystore Yaratish

```bash
keytool -genkey -v -keystore my-music-key.keystore \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias music-key-alias
```

### 2. Build Settings'ni Yangilash

`build.gradle` faylida:

```gradle
signingConfigs {
    release {
        storeFile file("my-music-key.keystore")
        storePassword "your_password"
        keyAlias "music-key-alias"
        keyPassword "your_key_password"
    }
}

buildTypes {
    release {
        signingConfig signingConfigs.release
        minifyEnabled true
        proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
    }
}
```

### 3. Imzolangan APK Yaratish

```bash
./gradlew assembleRelease
```

### 4. Play Console'da Yuklash

1. [Google Play Console](https://play.google.com/console) ga kiring
2. Yangi ilovani yarating
3. APK ni yuklang
4. Tavsif va screenshot larini qo'shing
5. Chiqarish uchun taqdim etish

## 📱 Play Market Talab qilinadigan Ma'lumotlar

- ✅ App Icon (512x512px)
- ✅ Screenshots (2-8 ta, 1080x1920px)
- ✅ Qisqa tavsif (80 belgi)
- ✅ To'liq tavsif (4000 belgi)
- ✅ Privacy Policy URL
- ✅ Contact Email

## 🎨 AI Musik API Moslashtirish

Hozir qo'llaniladigan bepul xizmatlar:

### Option 1: OpenAI API (Pullik, lekin to'liq)
```kotlin
val apiKey = preferences.getApiKey()
```

### Option 2: Bepul Open Source Modellar
- **Jukebox** - OpenAI bepul model
- **MusicLM** - Google's open source
- **Local ML Models** - TensorFlow Lite

### Option 3: TortoiseAI
```kotlin
val response = apiService.generateMusic(prompt)
```

## 📝 Fayllar Tuzilmasi

```
app/src/main/
├── java/com/orifbek/aimusicgenerator/
│   ├── MainActivity.kt
│   ├── ui/
│   │   ├── GeneratorActivity.kt
│   │   └── PlayerActivity.kt
│   ├── network/
│   │   └── MusicApiService.kt
│   └── data/
│       └── MusicPreferences.kt
├── res/
│   ├── layout/
│   ├── drawable/
│   ├── values/
│   └── AndroidManifest.xml
```

## 🔧 Konfiguratsiya

### API Kaliti O'rnatish

`local.properties` da:

```properties
MUSIC_API_KEY=your_api_key_here
AI_MODEL=gpt-3.5-turbo
```

## 📊 Versiya Raqamlari

- **versionCode**: 1 (Play Market uchun avtomatik o'sadi)
- **versionName**: 1.0.0

## 🐛 Muammolarni Bartaraf Etish

### Build xatosi
```bash
./gradlew clean build --stacktrace
```

### Emulator'da sinab ko'rish
```bash
./gradlew installDebug
```

### Real qurilmada sinab ko'rish
1. USB Debugging'ni yoqish (Settings > Developer Options)
2. Kabel orqali ulanish
3. `./gradlew installRelease`

## 📄 Litsenziya

MIT License - Bepul foydalanish va tarqatish

## 👤 Muallif

Orifbek AI Team
- GitHub: [@orifbek-ai](https://github.com/orifbek-ai)
- Email: info@orifbek-ai.uz

## 🤝 Hissa Qo'shish

1. Fork qiling
2. Feature branch yarating (`git checkout -b feature/amazing`)
3. Commit qiling (`git commit -m 'Add amazing feature'`)
4. Push qiling (`git push origin feature/amazing`)
5. Pull Request yarating

## ✅ Play Market Muvofiqlashuvi

- ✅ Google Play Siyosatlari muvofiq
- ✅ Privacy Policy mavjud
- ✅ Terms of Service mavjud
- ✅ Targetobili reklama yo'q
- ✅ Dangerous Permissions noto'g'ri foydalanilmagan

---

**APK Yaratish Buyruqlari:**

```bash
# Debug (Testlash uchun)
./gradlew assembleDebug

# Release (Play Market)
./gradlew assembleRelease
```

**Tayyor APK locationlari:**
- Debug: `app/build/outputs/apk/debug/`
- Release: `app/build/outputs/apk/release/`

Yutuq! 🎉 Ilovangiz tayyor
