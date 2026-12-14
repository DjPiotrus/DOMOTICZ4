# Domoticz Wall (Android Tablet Kiosk)

Aplikacja na tablet ścienny w orientacji poziomej (landscape) napisana w **Kotlin + Jetpack Compose** do obsługi systemu **Domoticz**.

## Funkcje
- **Clean Architecture + MVVM** z obsługą *Optimistic UI* (natychmiastowa reakcja kafelków).
- **Tryb pełnoekranowy (Immersive Mode)** z blokadą wygaszania ekranu (`FLAG_KEEP_SCREEN_ON`).
- **Klient sieciowy Retrofit2 + OkHttp** z obsługą **Basic Auth**.
- Automatyczne odświeżanie stanu urządzeń co 5 sekund.
- Automatyczne budowanie pliku `.apk` przez **GitHub Actions** (zakładka *Actions* -> *Artifacts*).

## Konfiguracja przed uruchomieniem
W pliku `app/src/main/java/com/example/domoticzwall/MainActivity.kt` ustaw adres IP oraz dane logowania do swojego serwera Domoticz:
```kotlin
val api = DomoticzApi.create(
    baseUrl = "http://192.168.1.100:8080/",
    username = "admin",
    password = "haslo"
)
```
