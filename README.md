# Smart House 

## 1. Przeznaczenie aplikacji
Aplikacja **Smart House** umożliwia zarządzanie inteligentnym domem. Pozwala użytkownikom kontrolować urządzenia w poszczególnych pokojach, monitorować stan domu i włączać tryby automatyzacji.



## 2. Funkcjonalności aplikacji
- Aplikacja umożliwia rejestrację nowych użytkowników oraz logowanie istniejących do systemu zarządzania inteligentnymi urządzeniami domowymi.
- Po zalogowaniu użytkownik może definiować budynki oraz pokoje w ich obrębie. Nazwy budynków i pokoi można zmieniać w dowolnym momencie, a także usuwać je w razie potrzeby.  
- Do pokoi użytkownik może dodawać różne rodzaje urządzeń, nadając im własne nazwy. Urządzenia można również w każdej chwili usuwać lub modyfikować. Każde urządzenie posiada parametry sterujące (np. temperatura w przypadku termostatu), które można zmieniać po włączeniu urządzenia.  
- Dodatkowo zaimplementowano system trybów domu (HouseMode), który pozwala na sterowanie zachowaniem wszystkich urządzeń w zależności od wybranego trybu (przkładowo NIGHT wyłącza urządzenia). Przykładowy wygląd panelu sterowania został przedstawiony na zdjęciu.
- Aplikacja obsługuje również harmonogram trybów domu, który umożliwia automatyczną zmianę trybu o określonej godzinie. Użytkownik może zdefiniować wiele wpisów harmonogramu dla jednego domu (np. NIGHT o 22:00, HOME o 7:00). Harmonogram działa niezależnie od interfejsu użytkownika i pozwala na automatyczne sterowanie domem.
<p>
 <img src="images/przykladowy_widok_panelu_1.png" >
</p>  
<p></p>  


## Testowe dane logowania
Email: test@test.pl
Hasło: test1234  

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
<img src="images/konfiguracja_projektu.png" >
<img src="images/project.png" >
<img src="images/modules.png" >
</p>
4. Uruchom projekt z poziomu środowiska developerskiego. Jeśli chcesz uruchomić projekt z wiersza poleceń, dodaj Maven do zmiennych środowiskowych (instrukcja https://stackoverflow.com/questions/45119595/how-to-add-maven-to-the-path-variable). Uruchom backend komendą mvn spring-boot:run.
<p></p>
5. Jeśli backend uruchomi się poprawnie, wyjście z konsoli powinno wyglądać tak jak na zdjęciu poniżej.
<p align="center">
<img src="images/backend.png" >
</p>
6. Wejdź do folderu frontend i z wiersza poleceń uruchom go komendą npm run dev. Jeśli frontend uruchomi się poprawnie wyjście z konsoli powinno wyglądać tak jak na zdjęciu poniżej.
<p align="center">
 <img src="images/frontend.png" >
</p>
7. Przejdź do dowolnej przeglądarki i w pasek adresu wklej link http://localhost:5173/. 
<p> </p>
8. Możesz już korzystać z aplikacji.

## 5. Wykorzystane narzędzia i biblioteki
### Pakiety, narzędzia
- Spring Framework 4.0.0
  - Spring Boot – JPA
  - Spring Boot – WebMVC
  - Spring Boot – testowanie JPA
  - Spring Boot – testowanie WebMVC
- MySQL Connector
- Lombok
- Vite v7.3.0 (server developerski dla frontendu)
- React 19.2.3

### Wtyczki
- Maven Compiler Plugin
- Spring Boot Maven Plugin

## 6. Programowanie obiektowe
- **Dziedziczenie:** Klasa Device jest bazą dla Light, TV i Thermostat. Dzięki temu wszystkie urządzenia dziedziczą wspólne właściwości i metody. Każde urządzenie może też inaczej reagować na tryby domu (HouseMode) poprzez własną implementację metody applyMode.
- **Polimorfizm:** Metoda executeCommand zachowuje się inaczej w zależności od typu urządzenia (Light, TV, Thermostat). Podobnie działa metoda applyMode, to samo wywołanie powoduje różne efekty w zależności od typu urządzenia, co pozwala w prosty sposób zmieniać zachowanie całego domu w danym trybie. Harmonogram trybów korzysta z tego mechanizmu, zmieniając tryb domu bez wiedzy o konkretnych urządzeniach.
- **Hermetyzacja:** Pola są prywatne i dostępne przez gettery i settery. House nie ingeruje w szczegóły działania urządzeń, a logika reagowania na tryby domu jest ukryta wewnątrz poszczególnych klas urządzeń.
- **Abstrakcja:** Serwis DeviceService i repozytoria ukrywają szczegóły dostępu do danych. Interfejs ModeAware definiuje, że urządzenie reaguje na tryby domu, bez ujawniania, w jaki sposób to robi. House zarządza pokojami i urządzeniami, nie musząc znać dokładnych typów urządzeń. Mechanizm harmonogramu operuje na poziomie abstrakcyjnego trybu domu (HouseMode), nie znając implementacji urządzeń.
- **Agregacja/Kompozycja:** House zawiera Room, a Room zawiera Device. Relacje House -> Room -> Device pokazują kompozycję i kontrolę nad cyklem życia obiektów, np. usunięcie pokoju automatycznie usuwa jego urządzenia. Harmonogram jest przypisany do konkretnego domu (House) i wpływa na wszystkie jego pokoje oraz urządzenia.


## 7. Schemat bazy danych
 <p align="center">
  <img src="images/schemat_smart_house_1.png">
</p>  

## 8. Autorzy
- Aleksandra Jadzewicz
- Krzysztof Bielawski
- Andrei Bychek
- Łukasz Gilewski

