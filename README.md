# Hex Demo (Spring Boot) — minimalny przykład architektury heksagonalnej

## Uruchomienie

```bash
cd hex-demo
./mvnw spring-boot:run
# lub: mvn spring-boot:run
```

Otwórz w przeglądarce:
```
http://localhost:8080/greet?name=Jan
```
Odpowiedź:
```
Hello, Jan!
```

## Struktura (ports & adapters)

```
hex-demo/src/main/java/com/example/hexdemo/
├── HexDemoApplication.java
├── application/
│   ├── GreetService.java                # Use case (implements port IN)
│   └── port/
│       ├── in/
│       │   └── GreetUseCase.java        # Port IN
│       └── out/
│           └── GreetingTemplatePort.java# Port OUT
├── adapters/
│   ├── persistence/
│   │   └── InMemoryGreetingAdapter.java # Adapter OUT (implements Port OUT)
│   └── web/
│       └── GreetingController.java      # Adapter IN (HTTP)
```

## Zasada
- Web (adapter IN) woła use-case przez port IN.
- Use-case (service) zależy od portu OUT.
- Adapter OUT implementuje port OUT (tu: in-memory szablon powitania).


# Trendy_Rozwoju_API
