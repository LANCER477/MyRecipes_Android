# CookMate — Розумна книга рецептів (Android)

Фінальний проєкт з розробки мобільних застосунків для **Android** (Одеський технологічний університет «ШАГ», група **КНП-231**).

**CookMate** — це сучасний кулінарний асистент на **Kotlin + Jetpack Compose (Material Design 3)**, який допомагає швидко знаходити ідеї страв, масштабувати порції та інгредієнти, зберігати обрані рецепти й вести зручний список покупок.

---

## Скриншоти (Етап 1)

| Стартовий екран (Lottie #1) | Головний екран (Світла тема) | «Мені пощастить!» (Lottie #3) |
| :---: | :---: | :---: |
| <img src="docs/screenshots/01_splash_lottie.png" width="230" alt="Splash Lottie" /> | <img src="docs/screenshots/02_home_light.png" width="230" alt="Home Light" /> | <img src="docs/screenshots/03_surprise_dialog.png" width="230" alt="Surprise Dialog" /> |

| Порожній стан (Lottie #2) | Список покупок | Налаштування та Темна тема |
| :---: | :---: | :---: |
| <img src="docs/screenshots/04_favorites_empty_lottie.png" width="230" alt="Favorites Empty Lottie" /> | <img src="docs/screenshots/05_shopping_list.png" width="230" alt="Shopping List" /> | <img src="docs/screenshots/06_settings_dark.png" width="230" alt="Settings Dark" /> |

> **Коротка відео-демонстрація (Етап 1):** [`docs/demo/cookmate_demo.mp4`](docs/demo/cookmate_demo.mp4)

---

## Що вже реалізовано (Етап 1)

- **3 векторні Lottie-анімації (`res/raw/*.json`, `lottie-compose`)**:
  1. `lottie_cooking_splash.json` — анімована каструля з парою та вогнем на стартовому екрані (також можна переглянути повторно з налаштувань);
  2. `lottie_empty_plate.json` — анімована тарілка зі столовими приборами й іскрами для порожніх станів («Обране», «Покупки», порожній пошук);
  3. `lottie_surprise_sparkle.json` — інтерактивна анімація-конфеті на банері **«Мені пощастить!»** та у кастомному діалоговому вікні рецепта.
- **Material Design 3 + Світла / Темна / Системна теми** у теплій кулінарній палітрі (`Terracotta`, `Basil`, `Saffron`) зі збереженням вибору в `SharedPreferences`.
- **Багатомовність (3 мови):** Українська (за замовчуванням), Русский, English — миттєве перемикання в налаштуваннях без перезапуску.
- **Кастомне діалогове вікно рецепта** зі слайдером перерахунку порцій (1–8 порцій), динамічним перерахунком калорій та додаванням інгредієнтів до списку покупок одним натисканням.
- **Пошук і фільтрація за категоріями** (`FilterChip` + пошук за назвою, описом та інгредієнтами).
- **Обрані рецепти та список покупок** з валідацією введення, індикатором прогресу покупок (`LinearProgressIndicator`) і збереженням стану між запусками.
- **Підтримка Android 5.0+ (`minSdk = 21`, `targetSdk = 37`)**.

---

## Технології та стек

- **Мова:** Kotlin `2.2.10`
- **UI:** Jetpack Compose + Material Design 3
- **Навігація:** Jetpack Navigation Compose (`navigation-compose`)
- **Анімації:** Airbnb Lottie (`lottie-compose`) + Compose Spring Animations
- **Локальне збереження:** `SharedPreferences` (Етап 1) → Room Database (Етап 2)
- **Мінімальна версія Android:** API 21 (Android 5.0 Lollipop)

---

## Структура проєкту

```text
app/src/main/
├── java/dev/project/myrecipes/
│   ├── MainActivity.kt               # Точка входу, навігація, локалізація та тема
│   ├── data/
│   │   ├── mock/SampleRecipes.kt     # Демо-рецепти для Етапу 1 (до підключення TheMealDB)
│   │   └── prefs/AppPreferences.kt   # Робота з SharedPreferences (тема, мова, обране, покупки)
│   ├── model/Models.kt               # Моделі даних, категорії, масштабування інгредієнтів
│   └── ui/
│       ├── components/               # Lottie-компоненти, картки рецептів, кастомний діалог
│       ├── navigation/               # Маршрути нижньої навігації
│       ├── screens/                  # Splash, Home, Favorites, ShoppingList, Settings
│       └── theme/                    # Палітра кольорів, типографіка, Material 3 Theme
└── res/
    ├── raw/                          # 3 Lottie JSON-анімації
    ├── values/                       # Українська локалізація (базова)
    ├── values-ru/                    # Російська локалізація
    └── values-en/                    # Англійська локалізація
```

---

## Дорожня карта (Наступні етапи)

- [x] **Етап 1:** Каркас проєкту (`minSdk = 21`), Material 3 (світла/темна теми), 3 Lottie-анімації, навігація, 3 мови, `SharedPreferences`, список покупок, перерахунок порцій.
- [ ] **Етап 2:** Інтеграція публічного REST API **TheMealDB** (`Retrofit` + `Gson` + `Coil` для фотографій страв), асинхронні запити через Kotlin Coroutines, обробка помилок мережі та оффлайн-стану.
- [ ] **Етап 3:** Локальна база даних **Room** (CRUD для власних рецептів, обраного та списку покупок).
- [ ] **Етап 4:** Таймер готування із системним сповіщенням (`NotificationChannel`, дозвіл `POST_NOTIFICATIONS` для Android 13+ та перехід у рецепт через `PendingIntent`).
- [ ] **Етап 5:** Тестування, фінальна поліровка, SRS-документація та презентація (15 слайдів) до захисту.

---

## Збирання та запуск

1. Клонуйте репозиторій:
   ```bash
   git clone https://github.com/LANCER477/MyRecipes_Android.git
   ```
2. Відкрийте папку проєкту в **Android Studio** та дочекайтеся синхронізації Gradle.
3. Запустіть на емуляторі або фізичному пристрої (Android 5.0 / API 21 або новіше), або зберіть через консоль:
   ```bash
   ./gradlew assembleDebug
   ```
