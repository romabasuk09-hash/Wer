# 📑 Навігація по проекту iOS Style Launcher

## 🚀 Швидкий старт

| Документ | Опис | Для кого |
|----------|------|----------|
| 👉 [QUICK_START.md](QUICK_START.md) | **Швидкий старт за 5 хвилин** | Всі |
| 📖 [README.md](README.md) | Основна документація | Всі |
| 📋 [SUMMARY.md](SUMMARY.md) | Підсумок проекту | Всі |

---

## 📚 Повна документація

### Для користувачів

| Файл | Зміст |
|------|-------|
| [QUICK_START.md](QUICK_START.md) | Встановлення за 3 хвилини |
| [README.md](README.md) | Огляд проекту, функції, використання |
| [FEATURES.md](FEATURES.md) | Детальний опис всіх функцій |

### Для розробників

| Файл | Зміст |
|------|-------|
| [BUILD_INSTRUCTIONS.md](BUILD_INSTRUCTIONS.md) | Як зібрати проект |
| [PROJECT_INFO.md](PROJECT_INFO.md) | Технічна інформація |
| [PROJECT_STRUCTURE.txt](PROJECT_STRUCTURE.txt) | Структура файлів |

### Довідкова інформація

| Файл | Зміст |
|------|-------|
| [SUMMARY.md](SUMMARY.md) | Підсумок і статистика |
| [INDEX.md](INDEX.md) | Цей файл (навігація) |

---

## 🗂️ Структура проекту

### 📱 Kotlin код (5 файлів)

```
app/src/main/java/com/iostyle/launcher/
├── MainActivity.kt                    # Головний екран
├── SettingsActivity.kt                # Налаштування
├── NotificationPanelService.kt        # Шторка повідомлень
├── adapters/
│   └── AppGridAdapter.kt              # Адаптер сітки додатків
└── models/
    └── AppInfo.kt                     # Модель даних
```

### 🎨 XML інтерфейс

#### Layouts (4 файли)
```
app/src/main/res/layout/
├── activity_main.xml          # Головний екран
├── activity_settings.xml      # Налаштування
├── notification_panel.xml     # Шторка
└── item_app_icon.xml          # Іконка додатку
```

#### Drawables (17 файлів)
```
app/src/main/res/drawable/
├── Фони (9):
│   ├── ios_wallpaper_gradient.xml
│   ├── app_icon_background.xml
│   ├── dock_background.xml
│   ├── notification_panel_bg.xml
│   ├── control_button_bg.xml
│   ├── round_button_bg.xml
│   ├── settings_item_bg.xml
│   ├── button_bg.xml
│   └── button_danger_bg.xml
└── Іконки (8):
    ├── ic_settings.xml
    ├── ic_close.xml
    ├── ic_back.xml
    ├── ic_wifi.xml
    ├── ic_bluetooth.xml
    ├── ic_airplane.xml
    ├── ic_mobile_data.xml
    └── ic_flashlight.xml
```

#### Values (3 файли)
```
app/src/main/res/values/
├── colors.xml    # Кольори
├── strings.xml   # Текстові ресурси
└── themes.xml    # Теми
```

### ⚙️ Конфігурація (7 файлів)

```
Корінь проекту:
├── build.gradle              # Gradle проекту
├── settings.gradle           # Налаштування
├── gradle.properties         # Властивості
└── gradlew                   # Gradle wrapper

app/:
├── build.gradle              # Gradle модулю
├── proguard-rules.pro        # ProGuard
└── src/main/AndroidManifest.xml  # Маніфест
```

---

## 🎯 Що де знаходиться

### Хочу зібрати проект
→ [BUILD_INSTRUCTIONS.md](BUILD_INSTRUCTIONS.md)

### Хочу дізнатись про функції
→ [FEATURES.md](FEATURES.md)

### Хочу швидко почати
→ [QUICK_START.md](QUICK_START.md)

### Хочу технічні деталі
→ [PROJECT_INFO.md](PROJECT_INFO.md)

### Хочу побачити структуру
→ [PROJECT_STRUCTURE.txt](PROJECT_STRUCTURE.txt)

### Хочу загальний огляд
→ [README.md](README.md)

### Хочу статистику
→ [SUMMARY.md](SUMMARY.md)

---

## 🔍 Пошук по темах

### Дизайн та UI
- Кольори: `app/src/main/res/values/colors.xml`
- Градієнт фону: `app/src/main/res/drawable/ios_wallpaper_gradient.xml`
- Layout головного екрану: `app/src/main/res/layout/activity_main.xml`
- Теми: `app/src/main/res/values/themes.xml`
- Докладний опис: [FEATURES.md → Дизайн інтерфейсу](FEATURES.md)

### Функціональність
- Запуск додатків: `MainActivity.kt`
- Шторка повідомлень: `NotificationPanelService.kt`
- Налаштування: `SettingsActivity.kt`
- Список функцій: [FEATURES.md → Функціональні можливості](FEATURES.md)

### Збірка
- Інструкції: [BUILD_INSTRUCTIONS.md](BUILD_INSTRUCTIONS.md)
- Gradle конфігурація: `build.gradle`, `app/build.gradle`
- Усунення проблем: [BUILD_INSTRUCTIONS.md → Усунення проблем](BUILD_INSTRUCTIONS.md)

### Налаштування та кастомізація
- Код налаштувань: `SettingsActivity.kt`
- Layout налаштувань: `app/src/main/res/layout/activity_settings.xml`
- SharedPreferences: в `SettingsActivity.kt`
- Опис налаштувань: [FEATURES.md → Налаштування](FEATURES.md)

---

## 📊 Швидкі факти

| Параметр | Значення |
|----------|----------|
| Загальна кількість файлів | 47 |
| Kotlin файлів | 5 |
| XML файлів | 26 |
| Документації | 7 файлів |
| Рядків коду | ~1800+ |
| Розмір APK | ~2-3 MB |
| Min Android | 7.0 (API 24) |
| Target Android | 14 (API 34) |

---

## 🌟 Корисні команди

### Збірка
```bash
# Збірка проекту
./gradlew build

# Створення APK
./gradlew assembleDebug

# Встановлення
./gradlew installDebug

# Очистка
./gradlew clean
```

### Навігація по проекту
```bash
# Список всіх файлів
find . -type f -not -path '*/.*'

# Kotlin файли
find . -name "*.kt"

# XML layouts
find . -path "*/layout/*.xml"

# Drawables
find . -path "*/drawable/*.xml"

# Статистика
find . -name "*.kt" | xargs wc -l
```

---

## 🎓 Навчальні матеріали

### Для початківців
1. Прочитайте [README.md](README.md)
2. Прочитайте [QUICK_START.md](QUICK_START.md)
3. Зберіть проект за [BUILD_INSTRUCTIONS.md](BUILD_INSTRUCTIONS.md)
4. Експериментуйте з кодом

### Для досвідчених
1. Перегляньте [PROJECT_INFO.md](PROJECT_INFO.md)
2. Вивчіть [PROJECT_STRUCTURE.txt](PROJECT_STRUCTURE.txt)
3. Прочитайте [FEATURES.md](FEATURES.md)
4. Змінюйте та розширюйте

---

## 🗺️ Карта проекту

```
📁 ios-style-android-launcher/
│
├── 📚 Документація (7 файлів)
│   ├── README.md              ← Почніть звідси
│   ├── QUICK_START.md         ← Швидкий старт
│   ├── BUILD_INSTRUCTIONS.md  ← Як зібрати
│   ├── FEATURES.md            ← Всі функції
│   ├── PROJECT_INFO.md        ← Технічна інформація
│   ├── SUMMARY.md             ← Підсумок
│   └── INDEX.md               ← Ви тут
│
├── 📱 Код додатку
│   ├── 🔧 Kotlin (5 файлів)
│   │   ├── MainActivity.kt
│   │   ├── SettingsActivity.kt
│   │   ├── NotificationPanelService.kt
│   │   ├── AppGridAdapter.kt
│   │   └── AppInfo.kt
│   │
│   └── 🎨 Resources (26 XML файлів)
│       ├── Layouts (4)
│       ├── Drawables (17)
│       └── Values (3)
│
└── ⚙️ Конфігурація (7 файлів)
    ├── Gradle файли (5)
    ├── Маніфест (1)
    └── ProGuard (1)
```

---

## 📞 Допомога

### Маю питання про:

**Встановлення** → [QUICK_START.md](QUICK_START.md)  
**Збірку** → [BUILD_INSTRUCTIONS.md](BUILD_INSTRUCTIONS.md)  
**Функції** → [FEATURES.md](FEATURES.md)  
**Код** → [PROJECT_INFO.md](PROJECT_INFO.md)  
**Структуру** → [PROJECT_STRUCTURE.txt](PROJECT_STRUCTURE.txt)  

---

## ✅ Контрольний список

Якщо ви новачок, пройдіться по цьому списку:

- [ ] Прочитав README.md
- [ ] Прочитав QUICK_START.md
- [ ] Відкрив проект в Android Studio
- [ ] Дочекався Gradle синхронізації
- [ ] Зібрав проект успішно
- [ ] Запустив на емуляторі/пристрої
- [ ] Встановив як лаунчер за замовчуванням
- [ ] Дав дозволи для шторки
- [ ] Перевірив всі функції
- [ ] Прочитав документацію

---

## 🎉 Готово!

Тепер ви знаєте, де що знаходиться!

**Успіхів у розробці! 🚀**

---

*Версія: 1.0 | Оновлено: 2024*
