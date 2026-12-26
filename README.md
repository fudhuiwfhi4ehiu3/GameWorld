# GameWorld — каталог игр

Android-приложение на Kotlin + Jetpack Compose. Главный экран оформлен как поезд-каталог с категориями игр и двумя вариантами оформления. Исходный Compose-дизайн в `MainActivity.kt` сохранён.

## Состав проекта

- `app/src/main/java/com/gameworld/app/MainActivity.kt` — интерфейс, поезд, темы и WebView.
- `app/src/main/java/com/gameworld/app/Catalog.kt` — категории и ссылки на игры.
- `app/src/main/AndroidManifest.xml` — разрешение на интернет и launcher activity.
- `app/src/main/res/` — XML-ресурсы адаптивной иконки.
- `icon.svg` — исходная иконка приложения.
- `icons/` — дополнительные SVG-варианты и foreground для adaptive icon.
- `tools/generate_icons.py` — экспорт SVG в PNG и генерация Android launcher PNG по плотностям.
- `.github/workflows/android-debug.yml` — облачная сборка debug APK на GitHub Actions.
- `CATALOG_SOURCES.md` — источники каталога и результаты проверки ссылок.

## Сборка APK на GitHub

Workflow запускается при каждом `push`, `pull_request` и вручную через **Actions → Android debug APK → Run workflow**.

1. Устанавливает JDK 17, Android SDK platform 34 и Gradle 8.7.
2. Устанавливает CairoSVG и генерирует PNG-иконки из SVG.
3. Выполняет `gradle :app:assembleDebug`.
4. Сохраняет `app/build/outputs/apk/debug/*.apk` как artifact `GameWorld-debug-apk` на 14 дней.

Чтобы скачать APK: **GitHub → Actions → успешный запуск Android debug APK → Artifacts → GameWorld-debug-apk**.

## Локальная сборка

Требуются JDK 17, Gradle 8.7 и Android SDK platform 34. На 32-битной Windows-системе современная Android-сборка может быть недоступна; для такого компьютера используйте GitHub Actions.

## Иконка

Adaptive icon использует `mipmap-anydpi-v26/ic_launcher.xml` и `ic_launcher_round.xml`. Перед сборкой `tools/generate_icons.py` создаёт foreground и обычные launcher PNG в `mipmap-mdpi`, `hdpi`, `xhdpi`, `xxhdpi` и `xxxhdpi`, а также экспорт `icons/icon_512.png` размером 512×512.

## Каталог

Каталог содержит бесплатные браузерные игры и четыре страницы Google Play: Geometry Dash Lite, Subway Surfers, Temple Run 2 и Minecraft. Minecraft — платная игра. Наличие рекламы, покупок, цена и доступность могут меняться. См. `CATALOG_SOURCES.md`.

Браузерные игры открываются внутри WebView, страницы Google Play — во внешнем приложении или браузере.
