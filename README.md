# Spring Boot Multi-Module Example

Przykładowy projekt Maven demonstrujący **wielomodułową architekturę** (multi-module) z wykorzystaniem **Spring Boot 3.2**.

## 📋 Spis treści

- [Wprowadzenie](#wprowadzenie)
- [Struktura projektu](#struktura-projektu)
- [Wymagania](#wymagania)
- [Przewodnik krok po kroku](#przewodnik-krok-po-kroku)
- [Przykładowe endpointy](#przykładowe-endpointy)
- [Kluczowe elementy](#kluczowe-elementy)
- [Najlepsze praktyki](#najlepsze-praktyki)
- [Rozwiązywanie problemów](#rozwiązywanie-problemów)
- [Dodatkowe zasoby](#dodatkowe-zasoby)

---

## 🎯 Wprowadzenie

### Czym jest projekt wielomodułowy w Maven?

Projekt wielomodułowy (multi-module) w Maven to struktura, w której aplikacja jest podzielona na **wiele mniejszych, niezależnych modułów**. Każdy moduł może mieć własne zależności, testy i logikę, ale wszystkie są zarządzane przez jeden nadrzędny POM (Parent POM).

### Dlaczego warto używać modułów w projektach Spring Boot?

✅ **Separation of Concerns** - każdy moduł ma jasno określoną odpowiedzialność  
✅ **Reużywalność** - moduły można łatwo używać w innych projektach  
✅ **Łatwiejsze testowanie** - moduły można testować w izolacji  
✅ **Lepsze zarządzanie zależnościami** - zależności są dobrze zorganizowane  
✅ **Skalowalność** - łatwiej rozbudowywać duże projekty  
✅ **Współpraca zespołowa** - różne zespoły mogą pracować nad różnymi modułami

### Korzyści z podziału na moduły

- **Izolacja** - błędy w jednym module nie wpływają na inne
- **Kompilacja selektywna** - można budować tylko wybrane moduły
- **Jasna architektura** - struktura projektu odzwierciedla architekturę aplikacji
- **Łatwiejsze utrzymanie** - kod jest lepiej zorganizowany

---

## 📁 Struktura projektu

```
spring-boot-multimodule/
│
├── pom.xml                         # Parent POM - zarządza całym projektem
│
├── common/                         # Moduł współdzielony
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/example/common/
│       │   └── model/
│       │       ├── User.java       # Klasa domenowa
│       │       └── UserDto.java    # Data Transfer Object
│       └── test/java/...
│
├── service/                        # Moduł logiki biznesowej
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/example/service/
│       │   └── UserService.java   # Serwis z adnotacją @Service
│       └── test/java/...
│           └── UserServiceTest.java
│
├── api/                            # Moduł kontrolerów REST
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/example/api/
│       │   └── controller/
│       │       └── UserController.java  # REST Controller
│       └── test/java/...
│           └── UserControllerTest.java
│
└── app/                            # Moduł aplikacyjny (aggregator)
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/com/example/app/
        │   │   └── Application.java     # @SpringBootApplication
        │   └── resources/
        │       ├── application.properties
        │       └── banner.txt
        └── test/java/...
            └── ApplicationTest.java
```

### Diagram zależności między modułami

```
┌─────────────┐
│   common    │  ← Moduł bazowy (żadnych zależności)
└─────────────┘
       ↑
       │
┌─────────────┐
│   service   │  ← Zależy od common
└─────────────┘
       ↑
       │
┌─────────────┐
│     api     │  ← Zależy od service (przechodnie: common)
└─────────────┘
       ↑
       │
┌─────────────┐
│     app     │  ← Zależy od api (przechodnie: service, common)
└─────────────┘
```

---

## ⚙️ Wymagania

- **Java 17** lub nowsza
- **Maven 3.8+**
- **IDE** (IntelliJ IDEA, Eclipse, VS Code)
- Opcjonalnie: **curl** lub **Postman** do testowania API

---

## 🚀 Przewodnik krok po kroku

### Krok 1: Klonowanie repozytorium

```bash
git clone <repository-url>
cd Trendy_Rozwoju_API
git checkout feature/spring-boot-multimodule-example
```

### Krok 2: Budowanie projektu

Zbuduj cały projekt (wszystkie moduły):

```bash
mvn clean install
```

To polecenie:
- Czyści katalog `target/` we wszystkich modułach
- Kompiluje kod źródłowy
- Uruchamia testy
- Instaluje artefakty do lokalnego repozytorium Maven

**Wyjście powinno zawierać:**
```
[INFO] Reactor Summary:
[INFO] 
[INFO] Spring Boot Multi-Module Example ................... SUCCESS
[INFO] Common Module ...................................... SUCCESS
[INFO] Service Module ..................................... SUCCESS
[INFO] API Module ......................................... SUCCESS
[INFO] Application Module ................................. SUCCESS
[INFO] BUILD SUCCESS
```

### Krok 3: Uruchamianie aplikacji

**Opcja A: Uruchomienie z Maven (zalecane dla developmentu)**

```bash
cd app
mvn spring-boot:run
```

Lub z głównego katalogu:

```bash
mvn spring-boot:run -pl app
```

**Opcja B: Uruchomienie jako JAR**

```bash
java -jar app/target/app-1.0.0-SNAPSHOT.jar
```

**Aplikacja uruchomi się na porcie 8080.**

Powinieneś zobaczyć:
```
  ____             _                ____              _   
 / ___| _ __  _ __(_)_ __   __ _  | __ )  ___   ___ | |_ 
 \___ \| '_ \| '__| | '_ \ / _` | |  _ \ / _ \ / _ \| __|
  ___) | |_) | |  | | | | | (_| | | |_) | (_) | (_) | |_ 
 |____/| .__/|_|  |_|_| |_|\__, | |____/ \___/ \___/ \__|
       |_|                 |___/   

Started Application in X.XXX seconds
```

### Krok 4: Testowanie endpointów REST

#### Pobierz wszystkich użytkowników:
```bash
curl http://localhost:8080/api/users
```

**Odpowiedź:**
```json
[
  {
    "id": 1,
    "name": "Jan Kowalski",
    "email": "jan.kowalski@example.com",
    "role": "ADMIN"
  },
  {
    "id": 2,
    "name": "Anna Nowak",
    "email": "anna.nowak@example.com",
    "role": "USER"
  },
  {
    "id": 3,
    "name": "Piotr Wiśniewski",
    "email": "piotr.wisniewski@example.com",
    "role": "USER"
  }
]
```

#### Pobierz użytkownika po ID:
```bash
curl http://localhost:8080/api/users/1
```

#### Utwórz nowego użytkownika:
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Nowy Użytkownik",
    "email": "nowy@example.com",
    "role": "USER"
  }'
```

#### Aktualizuj użytkownika:
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Zaktualizowany Użytkownik",
    "email": "updated@example.com",
    "role": "ADMIN"
  }'
```

#### Usuń użytkownika:
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

#### Sprawdź liczbę użytkowników:
```bash
curl http://localhost:8080/api/users/count
```

### Krok 5: Uruchamianie testów

**Wszystkie testy:**
```bash
mvn test
```

**Testy konkretnego modułu:**
```bash
mvn test -pl service
mvn test -pl api
mvn test -pl app
```

**Raport z testów znajduje się w:**
```
<module>/target/surefire-reports/
```

### Krok 6: Budowanie pojedynczego modułu

Jeśli chcesz zbudować tylko jeden moduł:

```bash
mvn clean install -pl common
mvn clean install -pl service -am  # -am buduje również moduły zależne
```

Parametry:
- `-pl <module>` - buduje tylko wskazany moduł
- `-am` (also-make) - buduje również moduły, od których zależy wskazany moduł

### Krok 7: Dodawanie nowego modułu

1. **Utwórz katalog dla nowego modułu:**
```bash
mkdir new-module
cd new-module
```

2. **Utwórz plik `pom.xml`:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>com.example</groupId>
        <artifactId>spring-boot-multimodule</artifactId>
        <version>1.0.0-SNAPSHOT</version>
    </parent>

    <artifactId>new-module</artifactId>
    <packaging>jar</packaging>

    <dependencies>
        <!-- Dodaj zależności -->
    </dependencies>
</project>
```

3. **Dodaj moduł do parent POM:**
```xml
<modules>
    <module>common</module>
    <module>service</module>
    <module>api</module>
    <module>app</module>
    <module>new-module</module>  <!-- Nowy moduł -->
</modules>
```

4. **Zbuduj projekt ponownie:**
```bash
mvn clean install
```

---

## 🌐 Przykładowe endpointy

| Metoda | URL | Opis | Status |
|--------|-----|------|--------|
| GET | `/api/users` | Pobiera wszystkich użytkowników | 200 OK |
| GET | `/api/users/{id}` | Pobiera użytkownika po ID | 200 OK / 404 Not Found |
| POST | `/api/users` | Tworzy nowego użytkownika | 201 Created |
| PUT | `/api/users/{id}` | Aktualizuje użytkownika | 200 OK / 404 Not Found |
| DELETE | `/api/users/{id}` | Usuwa użytkownika | 204 No Content / 404 Not Found |
| GET | `/api/users/count` | Zwraca liczbę użytkowników | 200 OK |
| GET | `/actuator/health` | Health check endpoint | 200 OK |

---

## 🔑 Kluczowe elementy

### 1. Parent POM i dziedziczenie

**Plik: `pom.xml` (główny)**

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.2.0</version>
    <relativePath/>
</parent>
```

**Dlaczego dziedziczymy po Spring Boot Starter Parent?**
- Dostarcza domyślne wersje zależności Spring Boot
- Konfiguruje pluginy Maven
- Definiuje właściwości kompilacji (Java version, encoding)

### 2. Sekcja `<modules>` w parent POM

```xml
<modules>
    <module>common</module>
    <module>service</module>
    <module>api</module>
    <module>app</module>
</modules>
```

**Co robi ta sekcja?**
- Definiuje listę modułów projektu
- Określa **kolejność budowania** (reactor order)
- Maven automatycznie analizuje zależności między modułami

### 3. `<dependencyManagement>` vs `<dependencies>`

**`<dependencyManagement>` (w parent POM):**
```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>com.example</groupId>
            <artifactId>common</artifactId>
            <version>${project.version}</version>
        </dependency>
    </dependencies>
</dependencyManagement>
```

- **NIE** dodaje zależności do projektu
- Tylko **zarządza wersjami**
- Moduły dzieci mogą używać zależności bez podawania wersji

**`<dependencies>` (w module dziecka):**
```xml
<dependencies>
    <dependency>
        <groupId>com.example</groupId>
        <artifactId>common</artifactId>
        <!-- Wersja jest dziedziczona z dependencyManagement -->
    </dependency>
</dependencies>
```

### 4. Zależności między modułami

**Przykład: Moduł `service` zależy od `common`**

```xml
<!-- service/pom.xml -->
<dependencies>
    <dependency>
        <groupId>com.example</groupId>
        <artifactId>common</artifactId>
    </dependency>
</dependencies>
```

**Zależności przechodnie:**
- Moduł `api` zależy od `service`
- `service` zależy od `common`
- Więc `api` ma automatycznie dostęp do klas z `common` (zależność przechodnia)

### 5. Kolejność budowania (Reactor Order)

Maven automatycznie ustala kolejność budowania na podstawie zależności:

```
1. common     (żadnych zależności)
2. service    (zależy od common)
3. api        (zależy od service)
4. app        (zależy od api)
```

### 6. `@SpringBootApplication` i skanowanie komponentów

**Plik: `app/src/main/java/com/example/app/Application.java`**

```java
@SpringBootApplication(scanBasePackages = "com.example")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

**Dlaczego `scanBasePackages = "com.example"`?**
- Domyślnie Spring skanuje tylko pakiet, w którym znajduje się `@SpringBootApplication` i jego podpakiety
- W projekcie wielomodułowym komponenty są w różnych pakietach
- `scanBasePackages` mówi Spring, aby skanował wszystkie pakiety `com.example.*`

### 7. Konfiguracja `spring-boot-maven-plugin`

**Tylko w module `app`:**

```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
            <configuration>
                <mainClass>com.example.app.Application</mainClass>
            </configuration>
        </plugin>
    </plugins>
</build>
```

**Dlaczego tylko w module `app`?**
- Inne moduły to **biblioteki** (jar), nie aplikacje
- Tylko moduł `app` tworzy **wykonywalny JAR** (fat jar)
- Plugin dodaje wszystkie zależności do jednego JAR

---

## 💡 Najlepsze praktyki dla Spring Boot multi-module

### 1. Kiedy dzielić projekt na moduły?

✅ **Warto dzielić gdy:**
- Projekt ma więcej niż 50+ klas
- Różne części aplikacji mają różne odpowiedzialności
- Chcesz reużywać kod w innych projektach
- Pracuje wiele zespołów
- Chcesz lepszej organizacji i testowalności

❌ **Nie warto gdy:**
- To mały projekt (< 20 klas)
- Nie ma jasnego podziału odpowiedzialności
- Projekt nie będzie rozbudowywany

### 2. Jak unikać cyklicznych zależności

❌ **Źle:**
```
service → api → service  (CYKL!)
```

✅ **Dobrze:**
```
common ← service ← api ← app  (Jednokierunkowe)
```

**Zasady:**
- Zależności powinny być **jednokierunkowe**
- Moduły niższego poziomu NIE powinny zależeć od wyższych
- Wspólny kod umieszczaj w module `common`

### 3. Jak zarządzać wersjami Spring Boot

**Opcja A: Dziedziczenie po Spring Boot Starter Parent** (zalecane)
```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.2.0</version>
</parent>
```

**Opcja B: Import BOM w dependencyManagement**
```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-dependencies</artifactId>
            <version>3.2.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

### 4. Gdzie umieszczać konfigurację

✅ **Dobre praktyki:**
- Pliki `application.properties/yml` → moduł `app` (tylko w jednym miejscu)
- Klasy konfiguracyjne `@Configuration` → tam, gdzie są używane
- Konfiguracja specyficzna dla modułu → w tym module

### 5. Jeden `@SpringBootApplication` w całym projekcie

❌ **Źle:** Wiele klas z `@SpringBootApplication` w różnych modułach
✅ **Dobrze:** Tylko jedna klasa `@SpringBootApplication` w module `app`

### 6. Moduły biblioteczne nie potrzebują `spring-boot-maven-plugin`

**Tylko moduł `app` powinien mieć:**
```xml
<plugin>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-maven-plugin</artifactId>
</plugin>
```

Inne moduły są bibliotekami (jar), nie aplikacjami.

### 7. Packaging

- **Moduły biblioteczne:** `<packaging>jar</packaging>`
- **Moduł aplikacyjny:** `<packaging>jar</packaging>` (z spring-boot-maven-plugin)
- **Parent POM:** `<packaging>pom</packaging>`

---

## 🐛 Rozwiązywanie problemów

### Problem 1: "Unable to find main class"

**Objaw:**
```
Error: Could not find or load main class com.example.app.Application
```

**Rozwiązanie:**
1. Sprawdź czy klasa `Application` jest w poprawnym pakiecie
2. Upewnij się, że `spring-boot-maven-plugin` jest skonfigurowany w module `app`
3. Przebuduj projekt: `mvn clean install`
4. Sprawdź czy `mainClass` w pluginie jest poprawny:
```xml
<configuration>
    <mainClass>com.example.app.Application</mainClass>
</configuration>
```

### Problem 2: Komponenty nie są wykrywane (component scanning)

**Objaw:**
```
Field userService in UserController required a bean of type 'UserService' that could not be found.
```

**Rozwiązanie:**
1. Sprawdź `scanBasePackages` w `@SpringBootApplication`:
```java
@SpringBootApplication(scanBasePackages = "com.example")
```

2. Upewnij się, że wszystkie komponenty mają odpowiednie adnotacje:
   - `@Service` dla serwisów
   - `@RestController` dla kontrolerów
   - `@Component` dla innych komponentów

3. Sprawdź czy pakiety są poprawnie nazwane (`com.example.*`)

### Problem 3: Konflikty wersji zależności

**Objaw:**
```
java.lang.NoSuchMethodError
java.lang.ClassNotFoundException
```

**Rozwiązanie:**
1. Użyj `dependencyManagement` w parent POM do zarządzania wersjami
2. Sprawdź drzewo zależności: `mvn dependency:tree`
3. Wyklucz konfliktujące zależności:
```xml
<dependency>
    <groupId>...</groupId>
    <artifactId>...</artifactId>
    <exclusions>
        <exclusion>
            <groupId>conflicting-group</groupId>
            <artifactId>conflicting-artifact</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

### Problem 4: Błędy przy budowaniu fat jar

**Objaw:**
```
Execution default-cli of goal org.springframework.boot:spring-boot-maven-plugin:3.2.0:run failed
```

**Rozwiązanie:**
1. Upewnij się, że `spring-boot-maven-plugin` jest **tylko** w module `app`
2. Sprawdź czy inne moduły mają `<packaging>jar</packaging>` (nie `<packaging>pom</packaging>`)
3. Przebuduj: `mvn clean install -U`

### Problem 5: Port 8080 zajęty

**Objaw:**
```
Web server failed to start. Port 8080 was already in use.
```

**Rozwiązanie:**
1. Zmień port w `application.properties`:
```properties
server.port=8081
```

2. Lub uruchom z innym portem:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

3. Lub zabij proces na porcie 8080:
```bash
# macOS/Linux
lsof -ti:8080 | xargs kill -9

# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

### Problem 6: Testy nie przechodzą

**Objaw:**
```
Tests run: X, Failures: X, Errors: X, Skipped: X
```

**Rozwiązanie:**
1. Sprawdź logi testów: `<module>/target/surefire-reports/`
2. Uruchom konkretny test: `mvn test -Dtest=UserServiceTest`
3. Pomiń testy tymczasowo: `mvn clean install -DskipTests`

---

## 📚 Dodatkowe zasoby

### Dokumentacja Maven
- [Maven Multi-Module Projects](https://maven.apache.org/guides/mini/guide-multiple-modules.html)
- [Dependency Management](https://maven.apache.org/guides/introduction/introduction-to-dependency-mechanism.html)
- [Maven POM Reference](https://maven.apache.org/pom.html)

### Dokumentacja Spring Boot
- [Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
- [Testing Spring Boot Applications](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.testing)

### Polecane artykuły
- [Baeldung: Multi-Module Project with Spring Boot](https://www.baeldung.com/maven-multi-module)
- [Spring Blog: Multi-Module Projects](https://spring.io/blog/2019/11/27/multi-module-projects-with-spring-boot)

### Narzędzia
- [Spring Initializr](https://start.spring.io/) - generator projektów Spring Boot
- [Maven Repository](https://mvnrepository.com/) - wyszukiwarka zależności Maven

---

## 📝 Podsumowanie

Ten projekt demonstruje:

✅ Jak stworzyć wielomodułowy projekt Maven  
✅ Jak zintegrować Spring Boot z architekturą multi-module  
✅ Jak zarządzać zależnościami między modułami  
✅ Jak organizować kod według zasady separation of concerns  
✅ Jak pisać testy dla poszczególnych modułów  
✅ Najlepsze praktyki dla projektów Spring Boot  

**Struktura modułów:**
- `common` - klasy współdzielone (modele, DTO)
- `service` - logika biznesowa
- `api` - kontrolery REST
- `app` - główna aplikacja łącząca wszystko

**Kluczowe nauki:**
- Parent POM zarządza całym projektem
- `dependencyManagement` kontroluje wersje
- Jeden `@SpringBootApplication` w module `app`
- `scanBasePackages` skanuje wszystkie moduły
- spring-boot-maven-plugin tylko w module aplikacyjnym

---

## 📄 Licencja

Ten projekt jest udostępniony jako przykład edukacyjny i może być swobodnie używany do nauki.

---

**Autor:** Spring Boot Multi-Module Example  
**Data:** 2025  
**Wersja:** 1.0.0-SNAPSHOT
