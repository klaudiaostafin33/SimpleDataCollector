# Simple Data Collector – Projekt Mobilny Android

## Opis aplikacji
Aplikacja mobilna na platformę Android stworzona w ramach projektu z przedmiotu Programowanie Aplikacji Mobilnych.  
Celem aplikacji jest akwizycja danych z różnych źródeł telefonu, ich zapis oraz
prezentacja użytkownikowi w czytelnej formie.

Aplikacja została wykonana w języku Kotlin z wykorzystaniem Jetpack Compose
oraz Navigation Compose.

## Wykorzystane źródła danych (akwizycja)
Aplikacja wykorzystuje trzy różne źródła danych:
1. Sieć (API)
    - Pobieranie danych z publicznego API `https://jsonplaceholder.typicode.com`
    - Dane w formacie JSON
    - Przykładowe posty tekstowe
2. Pamięć urządzenia
    - Zapis pobranych danych przy użyciu **DataStore Preferences**
    - Dane są dostępne po ponownym uruchomieniu aplikacji
3. E-mail
    - Udostępnianie danych poprzez klienta pocztowego użytkownika
    - Automatyczne uzupełnienie tematu i treści wiadomości

## Funkcjonalności aplikacji
- pobieranie danych z API po kliknięciu przycisku
- prezentacja danych w postaci listy kart
- zapis danych do pamięci urządzenia
- przeglądanie zapisanej historii danych
- możliwość wyczyszczenia zapisanych danych
- wysyłanie raportu e-mail

## Struktura aplikacji
- HomeScreen – pobieranie i prezentacja danych
- HistoryScreen – wyświetlanie zapisanych danych
- Nawigacja między ekranami z wykorzystaniem Navigation Compose
- Logika biznesowa oparta o ViewModel

## Wymagania techniczne
- Android Studio
- Minimalny SDK: zgodny z domyślną konfiguracją projektu
- Połączenie z Internetem (do pobierania danych z API)

## Instrukcja uruchomienia
1. Otworzyć projekt w Android Studio
2. Zsynchronizować projekt z Gradle
3. Uruchomić aplikację na emulatorze lub urządzeniu fizycznym
4. Kliknąć przycisk **„Pobierz dane z API”**

## Autor
Klaudia Ostafin
Projekt wykonany w ramach zajęć laboratoryjnych.
