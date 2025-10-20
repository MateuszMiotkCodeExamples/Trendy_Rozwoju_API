package com.example.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Główna klasa aplikacji Spring Boot.
 * 
 * Adnotacja @SpringBootApplication łączy w sobie:
 * - @Configuration: oznacza klasę jako źródło konfiguracji beana
 * - @EnableAutoConfiguration: włącza automatyczną konfigurację Spring Boot
 * - @ComponentScan: skanuje pakiety w poszukiwaniu komponentów Spring
 * 
 * WAŻNE: scanBasePackages musi być ustawione na "com.example", aby Spring 
 * znalazł komponenty ze wszystkich modułów (common, service, api).
 * Domyślnie Spring skanuje tylko pakiet, w którym znajduje się klasa Application
 * i jej podpakiety.
 */
@SpringBootApplication(scanBasePackages = "com.example")
public class Application {

    /**
     * Metoda main - punkt wejścia aplikacji.
     * SpringApplication.run() uruchamia kontekst Spring i embedded serwer (Tomcat).
     * 
     * @param args argumenty linii poleceń
     */
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

