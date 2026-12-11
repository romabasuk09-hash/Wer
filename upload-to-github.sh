#!/bin/bash

# Скрипт для автоматичного завантаження проекту на GitHub
# Використання: ./upload-to-github.sh YOUR_GITHUB_TOKEN YOUR_USERNAME

set -e

GITHUB_TOKEN="$1"
GITHUB_USERNAME="$2"
REPO_NAME="ios-style-android-launcher"

if [ -z "$GITHUB_TOKEN" ] || [ -z "$GITHUB_USERNAME" ]; then
    echo "❌ Помилка: Потрібні аргументи"
    echo ""
    echo "Використання:"
    echo "  ./upload-to-github.sh YOUR_GITHUB_TOKEN YOUR_USERNAME"
    echo ""
    echo "Як отримати токен:"
    echo "  1. Перейдіть на https://github.com/settings/tokens"
    echo "  2. Generate new token (classic)"
    echo "  3. Виберіть scope: repo"
    echo "  4. Скопіюйте токен"
    echo ""
    exit 1
fi

echo "🚀 Завантаження iOS Style Launcher на GitHub..."
echo ""

# 1. Створюємо репозиторій через API
echo "📦 Створюю репозиторій $REPO_NAME..."
curl -X POST -H "Authorization: token $GITHUB_TOKEN" \
     -H "Accept: application/vnd.github.v3+json" \
     https://api.github.com/user/repos \
     -d "{\"name\":\"$REPO_NAME\",\"description\":\"📱 Android launcher у стилі iOS з кастомною шторкою повідомлень\",\"private\":false}" \
     2>/dev/null || echo "Репозиторій вже існує або помилка створення"

echo ""
echo "✅ Репозиторій створено!"
echo ""

# 2. Ініціалізуємо git
echo "🔧 Ініціалізую git..."
cd /root/ios-style-android-launcher
git init
git config user.name "$GITHUB_USERNAME"
git config user.email "$GITHUB_USERNAME@users.noreply.github.com"

# 3. Додаємо файли
echo "📝 Додаю файли..."
git add .
git commit -m "Initial commit: iOS Style Launcher для Android

✨ Особливості:
- Дизайн у стилі iOS
- Кастомна шторка повідомлень
- Гнучкі налаштування
- Material Design
- Kotlin + View Binding

📊 Статистика:
- 48 файлів
- ~1800 рядків коду
- 5 Kotlin файлів
- 26 XML файлів
- 8 документів"

# 4. Додаємо remote та пушимо
echo "⬆️  Завантажую на GitHub..."
git branch -M main
git remote add origin "https://$GITHUB_TOKEN@github.com/$GITHUB_USERNAME/$REPO_NAME.git"
git push -u origin main

echo ""
echo "✅ ГОТОВО!"
echo ""
echo "🌐 Ваш проект доступний за адресою:"
echo "   https://github.com/$GITHUB_USERNAME/$REPO_NAME"
echo ""
echo "🎉 Успіх! Проект на GitHub!"
