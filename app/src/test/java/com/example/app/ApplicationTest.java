package com.example.app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test integracyjny całej aplikacji.
 * Używamy @SpringBootTest z webEnvironment.RANDOM_PORT do uruchomienia pełnego Spring Context.
 * Ten test sprawdza, czy aplikacja startuje poprawnie i czy endpointy działają end-to-end.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApplicationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void contextLoads() {
        // Test sprawdza czy Spring Context się ładuje
        assertNotNull(restTemplate);
    }

    @Test
    void shouldAccessUsersEndpoint() {
        // When
        String url = "http://localhost:" + port + "/api/users";
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().contains("Jan Kowalski"));
    }

    @Test
    void shouldAccessHealthEndpoint() {
        // When
        String url = "http://localhost:" + port + "/actuator/health";
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("UP"));
    }

    @Test
    void shouldReturnUserCount() {
        // When
        String url = "http://localhost:" + port + "/api/users/count";
        ResponseEntity<Long> response = restTemplate.getForEntity(url, Long.class);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody() > 0);
    }
}

