![Minecraft · Shelf Decor](docs/cover.svg)

**Minecraft Java 1.21.1 · NeoForge 21.1.268 · v1.3.3**

Предметы для интерьера с объёмными моделями и игровыми эффектами. В коде разделены размещение блока, использование предмета и клиентские эффекты.

## В игре

Бутылку можно поставить на поверхность с помощью Shift + ПКМ. Удержание ПКМ расходует одну из пяти порций. Для проверки в творческом режиме используйте команды ниже.

```text
/give @s shelfdecor:jagermeister
/give @s shelfdecor:orb
/give @s shelfdecor:pulseup
```

[Исходники](src/main/java/ru/shelf) · [Модели и текстуры](src/main/resources/assets/shelfdecor)

## Сборка и установка

1. Установите JDK 21. Gradle Wrapper входит в репозиторий.
2. Выполните `.\gradlew.bat clean build` в PowerShell или `./gradlew clean build` в Linux и macOS.
3. Скопируйте `build/libs/shelfdecor-1.3.3.jar` в папку `mods` профиля с указанным загрузчиком.

Для первой сборки нужен доступ к репозиториям зависимостей. Успешная сборка не проверяет совместимость с другими модами.
