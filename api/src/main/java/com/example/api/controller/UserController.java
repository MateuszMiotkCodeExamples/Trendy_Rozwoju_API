package com.example.api.controller;

import com.example.common.model.User;
import com.example.common.model.UserDto;
import com.example.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Kontroler REST API obsługujący operacje na użytkownikach.
 * 
 * Adnotacje:
 * - @RestController - łączy @Controller i @ResponseBody, automatycznie serializuje zwracane obiekty do JSON
 * - @RequestMapping - definiuje bazową ścieżkę URL dla wszystkich endpointów w tym kontrolerze
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    /**
     * Wstrzykiwanie zależności przez konstruktor (zalecana praktyka).
     * Spring automatycznie przekaże instancję UserService.
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * GET /api/users
     * Pobiera listę wszystkich użytkowników.
     * 
     * @return lista użytkowników z kodem HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * GET /api/users/{id}
     * Pobiera użytkownika po ID.
     * 
     * @param id identyfikator użytkownika z URL
     * @return użytkownik z kodem 200 OK lub 404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /api/users
     * Tworzy nowego użytkownika.
     * 
     * @param userDto dane użytkownika z body requestu
     * @return utworzony użytkownik z kodem 201 Created
     */
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDto userDto) {
        User createdUser = userService.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    /**
     * PUT /api/users/{id}
     * Aktualizuje istniejącego użytkownika.
     * 
     * @param id identyfikator użytkownika do aktualizacji
     * @param userDto nowe dane użytkownika
     * @return zaktualizowany użytkownik z kodem 200 OK lub 404 Not Found
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody UserDto userDto) {
        return userService.updateUser(id, userDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /api/users/{id}
     * Usuwa użytkownika.
     * 
     * @param id identyfikator użytkownika do usunięcia
     * @return kod 204 No Content jeśli usunięto lub 404 Not Found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    /**
     * GET /api/users/count
     * Pobiera liczbę użytkowników.
     * 
     * @return liczba użytkowników
     */
    @GetMapping("/count")
    public ResponseEntity<Long> getUserCount() {
        return ResponseEntity.ok(userService.getUserCount());
    }
}

