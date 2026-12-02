# Лабораторна робота №2: Збірка проєкту за допомогою Gradle та робота з Java Collections Framework

**Дисципліна:** Розробка програмного забезпечення на платформі Java


**Виконав:** Студент групи ІО-44, Чмуленко Владислав 

**Номер залікової книжки:** 4421  

**Варіант:** $V = 4421 \bmod 3 = 2$ (Частотний аналізатор тексту `WordCounter`)

---

## Опис реалізації

У межах лабораторної роботи налаштовано систему збірки Gradle із використанням Version Catalog (`gradle/libs.versions.toml`) та реалізовано частотний аналізатор тексту у пакеті `ua.kpi.comsys.collections` виключно засобами стандартної бібліотеки `java.util.*`:

* **Конфігурація збірки (`gradle/libs.versions.toml` та `build.gradle.kts`):** залежності тестування (`junit-bom`, `junit-jupiter`, `junit-platform-launcher`) винесено у централізований каталог версій, налаштовано Java 25 Toolchain та платформу запуску тестів JUnit 5.
* **Аналізатор слів (`WordCounter`):**
    * `countWords(List<String> textLines)` — розбиває вхідні рядки на слова за межами латинських буквено-цифрових символів (`[^a-zA-Z0-9]+`), ігнорує порожні токени, нормалізує слова до нижнього регістру (`Locale.ROOT`) та підраховує частоту кожного слова у `Map<String, Integer>`;
    * `getUniqueWords(List<String> textLines)` — формує множину унікальних нормалізованих слів у `Set<String>`;
    * **Обробка винятків:** при передачі `null` у будь-який із методів генерується `IllegalArgumentException`.
* **Модульне тестування (`WordCounterTest`):** написано набір JUnit 5 тестів, що перевіряють підрахунок частот, зведення регістру, ігнорування пунктуації та нелатинських символів, роботу з порожніми колекціями та генерацію винятків при `null`.

---

## Інструкція зі збірки та запуску тестів

### Передумови
Для локальної збірки та запуску проєкту необхідно мати встановлені:
* **Java Development Kit (JDK)** версії 25 (або сумісної LTS-версії);
* **Git** для клонування репозиторію.

Перевірити активну версію Java у терміналі можна командою:

```bash
java -version
```

### Покроковий запуск через консоль (Gradle Wrapper)

Проєкт містить вбудований Gradle Wrapper, тому попередньо встановлювати Gradle у систему не потрібно.

1. **Клонуйте репозиторій та перейдіть у директорію проєкту:**

```bash
git clone https://github.com/Miniv812/platform-java-lab2.git
cd platform-java-lab2
```

2. **Виконайте очищення, збірку проєкту та запуск усіх юніт-тестів:**

* Для **Windows (PowerShell / CMD)**:

```powershell
.\gradlew.bat clean build
```

* Для **Linux / macOS / Git Bash**:

```bash
./gradlew clean build
```

*(За потреби запустити лише тести без повної перезбірки артефактів використовуйте `.\gradlew.bat test` або `./gradlew test`).*

3. **Перегляд детального HTML-звіту про тестування:**
   Після завершення виконання згенерований звіт JUnit 5 доступний у файлі:
   `build/reports/tests/test/index.html`.

### Запуск через IntelliJ IDEA
1. Відкрийте проєкт через `File` → `Open...` та оберіть кореневу папку репозиторію (або файл `build.gradle.kts`).
2. Дочекайтеся завершення синхронізації Gradle (`Load Gradle Changes`).
3. Відкрийте файл `src/test/java/ua/kpi/comsys/collections/WordCounterTest.java` та натисніть зелену іконку запуску поруч із назвою класу (**Run 'WordCounterTest'**).

---

## Результати роботи

### Запуск юніт-тестів у IntelliJ IDEA
<img width="974" height="259" alt="изображение" src="https://github.com/user-attachments/assets/0fef7643-9ca0-4359-bf0c-93b4ee95d5ad" />

### Збірка та виконання тестів у консолі через Gradle
<img width="974" height="130" alt="изображение" src="https://github.com/user-attachments/assets/8565c479-91b9-4d19-877d-96bee2fbbd68" />

### Згенерований звіт JUnit 5 в `build/reports/tests/test/index.html`
<img width="974" height="366" alt="изображение" src="https://github.com/user-attachments/assets/535eed85-4015-47ac-8f79-1fe13293cc76" />
