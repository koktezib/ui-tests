# Автотесты Books to Scrape и Wikipedia

Тесты написал на Java 17 с TestNG. Для сайта использовал Selenium, для Android взял Appium. Все команды запускал в PowerShell из папки проекта. Нужны JDK 17 и доступ в интернет. Отдельно ставить Maven не нужно.

Если `JAVA_HOME` не задана, укажи путь к своему JDK в каждом терминале. Например, `$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"`.

## Сайт Books to Scrape

В [каталоге](https://books.toscrape.com/) проверил список книг, переключение страниц и возврат на главную. В карточке книги сверил название и цену с каталогом и проверил переход в категорию. Для Travel и Classics один и тот же тест запускается с разными данными.

Для запуска нужен Chrome. Драйвер подберёт WebDriverManager.

```powershell
.\mvnw.cmd test
```

По умолчанию Chrome работает без окна. Чтобы посмотреть, как идут тесты, запусти `.\mvnw.cmd test "-Dheadless=false"`.

## Wikipedia на Android

В приложении проверил поиск и открытие статьи Mars, очистку строки поиска, пустую историю и поиск языка в настройках.

Я использовал Node.js 22.20, npm 11 и эмулятор Android 16 (API 36, x86_64). В Android Studio через SDK Manager установи Platform-Tools, Build-Tools и Android Emulator.

В Device Manager создай отдельный эмулятор с Google Play и выбери English (United States). Запусти его и перетащи [APK Wikipedia 2.7.50506](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50506-r-2024-10-08.apk) в окно эмулятора для установки. Перед каждым тестом Appium сбрасывает историю и настройки Wikipedia.

Проверь путь к Android SDK и запусти Appium. Команда `npm.cmd ci` ставит Appium и драйвер UiAutomator2, её достаточно выполнить один раз.

```powershell
$env:ANDROID_HOME = "$env:USERPROFILE\AppData\Local\Android\Sdk"
$env:Path = "$env:JAVA_HOME\bin;$env:ANDROID_HOME\platform-tools;$env:Path"
adb devices
npm.cmd ci
npm.cmd run appium
```

Оставь Appium запущенным. Во втором терминале подставь номер своего эмулятора из `adb devices` и запусти тесты.

```powershell
.\mvnw.cmd test "-Dsuite=mobile" "-Dudid=emulator-5554"
```

Чтобы проверить сайт и приложение за один запуск, замени `-Dsuite=mobile` на `-Dsuite=all`. Адреса сайта и Appium, номер эмулятора, режим Chrome и время ожидания можно поменять в [config.properties](src/test/resources/config.properties).

## Результаты

На Windows 11 в Chrome 159 прошли 7 проверок, на Android 16 ещё 4. Сохранил [пример отчёта](reports/example.html) с этого запуска.

При запуске тестов через Maven новый отчёт TestNG появится в `target/surefire-reports/emailable-report.html`. Подробный отчёт можно открыть в `target/surefire-reports/index.html`.
