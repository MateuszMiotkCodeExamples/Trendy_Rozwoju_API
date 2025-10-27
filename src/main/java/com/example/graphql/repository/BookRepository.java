package com.example.graphql.repository;

import com.example.graphql.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookRepository {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookRepository() {
        // Dodaj 3 przykładowe książki
        books.add(new Book(idGenerator.getAndIncrement(), "Clean Code", "Robert C. Martin", 2008));
        books.add(new Book(idGenerator.getAndIncrement(), "Design Patterns", "Gang of Four", 1994));
        books.add(new Book(idGenerator.getAndIncrement(), "Refactoring", "Martin Fowler", 1999));
    }

    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    public Optional<Book> findById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public Book save(Book book) {
        if (book.getId() == null) {
            book.setId(idGenerator.getAndIncrement());
        }
        books.add(book);
        return book;
    }

    public boolean deleteById(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }
}

