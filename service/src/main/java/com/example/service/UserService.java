package com.example.service;

import com.example.common.model.User;
import com.example.common.model.UserDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Serwis obsługujący logikę biznesową związaną z użytkownikami.
 * Adnotacja @Service sprawia, że Spring automatycznie wykryje i zarejestruje tę klasę jako komponent.
 * 
 * W rzeczywistym projekcie ten serwis korzystałby z repozytorium (bazy danych),
 * tutaj dla uproszczenia używamy prostej listy w pamięci.
 */
@Service
public class UserService {

    // Symulacja bazy danych - lista w pamięci
    private final List<User> users = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public UserService() {
        // Inicjalizacja z przykładowymi danymi
        users.add(new User(idCounter.getAndIncrement(), "Jan Kowalski", "jan.kowalski@example.com", "ADMIN"));
        users.add(new User(idCounter.getAndIncrement(), "Anna Nowak", "anna.nowak@example.com", "USER"));
        users.add(new User(idCounter.getAndIncrement(), "Piotr Wiśniewski", "piotr.wisniewski@example.com", "USER"));
    }

    /**
     * Pobiera wszystkich użytkowników.
     * 
     * @return lista wszystkich użytkowników
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Pobiera użytkownika po ID.
     * 
     * @param id identyfikator użytkownika
     * @return Optional z użytkownikiem jeśli został znaleziony
     */
    public Optional<User> getUserById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    /**
     * Tworzy nowego użytkownika.
     * 
     * @param userDto dane nowego użytkownika
     * @return utworzony użytkownik z przypisanym ID
     */
    public User createUser(UserDto userDto) {
        User user = new User(
                idCounter.getAndIncrement(),
                userDto.getName(),
                userDto.getEmail(),
                userDto.getRole() != null ? userDto.getRole() : "USER"
        );
        users.add(user);
        return user;
    }

    /**
     * Aktualizuje istniejącego użytkownika.
     * 
     * @param id identyfikator użytkownika do aktualizacji
     * @param userDto nowe dane użytkownika
     * @return Optional z zaktualizowanym użytkownikiem jeśli został znaleziony
     */
    public Optional<User> updateUser(Long id, UserDto userDto) {
        Optional<User> existingUser = getUserById(id);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            user.setName(userDto.getName());
            user.setEmail(userDto.getEmail());
            if (userDto.getRole() != null) {
                user.setRole(userDto.getRole());
            }
            return Optional.of(user);
        }
        return Optional.empty();
    }

    /**
     * Usuwa użytkownika.
     * 
     * @param id identyfikator użytkownika do usunięcia
     * @return true jeśli użytkownik został usunięty, false jeśli nie został znaleziony
     */
    public boolean deleteUser(Long id) {
        return users.removeIf(user -> user.getId().equals(id));
    }

    /**
     * Pobiera liczbę użytkowników.
     * 
     * @return liczba użytkowników
     */
    public long getUserCount() {
        return users.size();
    }
}

