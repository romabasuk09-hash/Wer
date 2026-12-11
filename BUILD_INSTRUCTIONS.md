# Інструкція зі збірки iOS Style Launcher

## Швидкий старт

### 1. Вимоги

Перед початком переконайтесь, що у вас встановлено:

- **Android Studio** (рекомендується Electric Eel або новіша)
- **JDK 17** або новіша
- **Android SDK** з API Level 24 (Android 7.0) або вище
- **Kotlin Plugin** версії 1.9.20 або новіша

### 2. Відкриття проекту

1. Запустіть Android Studio
2. Оберіть `File` → `Open`
3. Виберіть папку `ios-style-android-launcher`
4. Дочекайтесь синхронізації Gradle (може зайняти 5-10 хвилин при першому запуску)

### 3. Збірка проекту

#### Через Android Studio GUI:

1. Дочекайтесь завершення синхронізації Gradle
2. Натисніть `Build` → `Make Project` (або Ctrl+F9)
3. Дочекайтесь успішної збірки

#### Через командний рядок:

```bash
cd ios-style-android-launcher

# Linux/Mac
./gradlew build

# Windows
gradlew.bat build
```

### 4. Запуск на пристрої/емуляторі

#### На реальному пристрої:

1. Увімкніть режим розробника на Android пристрої:
   - Перейдіть в `Налаштування` → `Про телефон`
   - Натисніть 7 разів на "Номер збірки"
   
2. Увімкніть налагодження по USB:
   - `Налаштування` → `Параметри розробника` → `Налагодження по USB`

3. Підключіть пристрій до комп'ютера через USB

4. У Android Studio натисніть на зелену кнопку "Run" (або Shift+F10)

5. Виберіть ваш пристрій зі списку

#### На емуляторі:

1. Створіть емулятор Android:
   - `Tools` → `Device Manager` → `Create Device`
   - Виберіть будь-який телефон (рекомендується Pixel 5)
   - Виберіть API 30 або вище
   - Завершіть створення

2. Запустіть емулятор

3. Натисніть зелену кнопку "Run"

### 5. Створення APK для встановлення

#### Debug APK (для тестування):

```bash
./gradlew assembleDebug
```

APK буде створено у: `app/build/outputs/apk/debug/app-debug.apk`

#### Release APK (для публікації):

```bash
./gradlew assembleRelease
```

APK буде створено у: `app/build/outputs/apk/release/app-release-unsigned.apk`

**Примітка**: Для підпису release APK потрібен keystore файл.

### 6. Встановлення APK на пристрій

#### Через ADB:

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

#### Через файловий менеджер:

1. Перенесіть APK файл на пристрій
2. Відкрийте файл через файловий менеджер
3. Дозвольте встановлення з невідомих джерел (якщо потрібно)
4. Натисніть "Встановити"

## Налаштування після встановлення

### Встановлення як лаунчер за замовчуванням:

1. Відкрийте додаток "iOS Launcher"
2. Натисніть на іконку налаштувань внизу екрану
3. Натисніть "Встановити як лаунчер за замовчуванням"
4. У діалозі виберіть "iOS Launcher"
5. Виберіть "Завжди"

### Надання дозволів для шторки:

1. У налаштуваннях додатку натисніть "Дозвіл на накладання вікон"
2. Знайдіть "iOS Launcher" у списку
3. Увімкніть перемикач "Дозволити накладання поверх інших додатків"
4. Поверніться назад

## Усунення проблем

### Gradle синхронізація не вдається

**Рішення**:
```bash
# Очистити Gradle кеш
./gradlew clean

# Видалити .gradle папку
rm -rf .gradle/

# Синхронізувати знову у Android Studio
```

### Помилка "SDK location not found"

**Рішення**:
Створіть файл `local.properties` у корені проекту:

```properties
sdk.dir=/шлях/до/вашого/Android/Sdk
```

Або у Android Studio:
- `File` → `Project Structure` → `SDK Location`

### Помилка компіляції Kotlin

**Рішення**:
Перевірте версію Kotlin:
- `File` → `Settings` → `Languages & Frameworks` → `Kotlin`
- Оновіть до версії 1.9.20 або новішої

### Пристрій не визначається

**Рішення**:
```bash
# Перевірте з'єднання
adb devices

# Перезапустіть ADB сервер
adb kill-server
adb start-server
```

### Помилка при збірці: "Could not resolve dependencies"

**Рішення**:
1. Перевірте інтернет-з'єднання
2. Використайте VPN якщо є проблеми з доступом до Maven Central
3. Спробуйте:
```bash
./gradlew build --refresh-dependencies
```

## Структура проекту

```
ios-style-android-launcher/
├── app/                          # Модуль додатку
│   ├── src/
│   │   └── main/
│   │       ├── java/             # Kotlin код
│   │       ├── res/              # Ресурси
│   │       └── AndroidManifest.xml
│   └── build.gradle              # Конфігурація модулю
├── gradle/                       # Gradle wrapper
├── build.gradle                  # Конфігурація проекту
├── settings.gradle               # Налаштування Gradle
└── README.md                     # Документація
```

## Корисні команди Gradle

```bash
# Очистити проект
./gradlew clean

# Зібрати проект
./gradlew build

# Запустити на підключеному пристрої
./gradlew installDebug

# Показати залежності
./gradlew dependencies

# Запустити lint перевірку
./gradlew lint

# Створити bundle для Play Store
./gradlew bundleRelease
```

## Підписання APK для релізу

### 1. Створити keystore:

```bash
keytool -genkey -v -keystore my-release-key.keystore -alias my-key-alias -keyalg RSA -keysize 2048 -validity 10000
```

### 2. Додати конфігурацію підпису у `app/build.gradle`:

```gradle
android {
    ...
    signingConfigs {
        release {
            storeFile file("my-release-key.keystore")
            storePassword "password"
            keyAlias "my-key-alias"
            keyPassword "password"
        }
    }
    buildTypes {
        release {
            signingConfig signingConfigs.release
            ...
        }
    }
}
```

### 3. Зібрати підписаний APK:

```bash
./gradlew assembleRelease
```

## Додаткові ресурси

- [Офіційна документація Android](https://developer.android.com/)
- [Kotlin документація](https://kotlinlang.org/docs/home.html)
- [Material Design](https://material.io/design)

## Підтримка

Якщо у вас виникли проблеми:
1. Перевірте версії SDK та Gradle
2. Очистіть проект (`./gradlew clean`)
3. Інвалідуйте кеші Android Studio (`File` → `Invalidate Caches`)
4. Перезапустіть Android Studio

---

**Успішної збірки! 🚀**
