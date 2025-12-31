# Smart House 

## 1. Przeznaczenie aplikacji
Aplikacja **Smart House v1** umożliwia zarządzanie inteligentnym domem. Pozwala użytkownikom kontrolować urządzenia w poszczególnych pokojach, monitorować stan domu i włączać tryby automatyzacji.



## 2. Funkcjonalności aplikacji
 



## 3. Wymagania systemowe i sprzętowe
- **System operacyjny:** Windows 10/11, Linux, macOS  
- **JDK:** Java 21  
- **Maven:** 3.9.x  
- **Baza danych:** MySQL 8.x  
- **IDE:** IntelliJ IDEA 2023.x  



## 4. Instalacja
1. Pobierz xampp control panel ze strony https://www.apachefriends.org/pl/index.html i zainstaluj przynajmniej z modułami Apache i MySQL.
2. Sklonuj repo projektu do dowolnego foldera i otwórz w dowolnym środowisku programistycznym jako projekt Maven.
3. Upewnij się, że konfiguracja projektu wygląda podobne jak na zdjęciach poniżej:
<p>
<img src="images/konfiguracja_projektu.png" width="200">
<img src="images/project.png" width="200">
<img src="images/modules.png" width="200">
</p>
4. Uruchom projekt z poziomu środowiska developerskiego. Jeśli chcesz uruchomić projekt z wiersza poleceń, dodaj Maven do zmiennych środowiskowych (instrukcja https://stackoverflow.com/questions/45119595/how-to-add-maven-to-the-path-variable). Uruchom backend komendą mvn spring-boot:run.
5. Jeśli backend uruchomi się poprawnie, wyjście z konsoli powinno wyglądać tak jak na zdjęciu poniżej.
<p align="center">
<img src="images/backend.png" width="200">
</p>
6. Wejdź do folderu frontend i z wiersza poleceń uruchom go komendą npm run dev. Jeśli frontend uruchomi się poprawnie wyjście z konsoli powinno wyglądać tak jak na zdjęciu poniżej.
<p align="center">
 <img src="images/frontend.png" width="200">
</p>
7. Przejdź do dowolnej przeglądarki i w pasek adresu wklej link http://localhost:5173/.
8. Możesz już korzystać z aplikacji.

## 5. Wykorzystane narzędzia i biblioteki


## 6. Programowanie obiektowe
- **Dziedziczenie:** Device: Light, TV, Thermostat
- **Polimorfizm:** metoda executeCommand działa różnie w zależności od typu urządzenia
- **Hermetyzacja:** prywatne pola z getterami/setterami
- **Abstrakcja:** serwis DeviceService i repozytoria ukrywają implementację
- **Agregacja/Kompozycja:** House zawiera Room, a Room zawiera Device


## 7. Schemat bazy danych
 <p align="center">
  <img src="images/schemat_smart_house.png" width="200">
</p>
## 8. Autorzy


