# Zadanie dla ambitnych: Spring Boot + publiczny hosting

## Zespół
* **Nazwa zespołu:** hello-dev-artem
* **Skład:** Artem Harbar (Indeks: pl75663)

## Opis aplikacji
Bardzo prosta aplikacja webowa napisana w języku Java z wykorzystaniem frameworka Spring Boot. Celem projektu było przetestowanie deploymentu w chmurze. 

## Działający endpoint
* `GET /hello` - zwraca prostą stronę HTML z nazwą zespołu i numerem indeksu w stopce.

## Publiczne wdrożenie
Aplikacja została z powodzeniem wdrożona na platformie **Railway**.
* **Publiczny URL:** https://spring-boot-hosting-artem-production.up.railway.app/hello

## Instrukcja uruchomienia lokalnego
Aby uruchomić projekt lokalnie, sklonuj repozytorium i użyj narzędzia Maven:
1. `git clone https://github.com/PL75663/spring-boot-hosting-artem.git`
2. `cd spring-boot-hosting-artem`
3. `./mvnw spring-boot:run`
Aplikacja będzie dostępna pod adresem: `http://localhost:8080/hello`

## Sprawdzone platformy deploymentowe
W trakcie prac zespół przeanalizował dwie platformy:
1. **Render**
2. **Railway**

## Co się udało, a co nie?
* **Udało się:** Błyskawicznie i bezbłędnie uruchomić aplikację na platformie **Railway**. Serwis automatycznie wykrył plik `pom.xml`, rozpoznał aplikację Spring Boot i zbudował obraz bez konieczności pisania skryptów Dockerfile czy konfiguracji CI/CD.
* **Nie udało się:** Uruchomić aplikacji na darmowym planie na platformie **Render**. Choć plan jest darmowy, platforma na nowym koncie wymusiła podanie danych karty płatniczej w celu weryfikacji anty-spamowej, co stanowiło dla nas barierę.

## Wnioski i porównanie
Platforma **Railway** okazała się znacznie bardziej przyjazna dla studentów i projektów testowych. Daje darmowy budżet ($5 lub 30 dni) bez pytania o kartę kredytową. Proces wdrożenia (integracja z GitHubem) jest intuicyjny, a czas budowania (Build) jest bardzo krótki. Zdecydowanie polecamy tę platformę do szybkich projektów na uczelnię.
