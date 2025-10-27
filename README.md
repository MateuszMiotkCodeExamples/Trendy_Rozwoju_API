# GraphQL Basic Example

## 🚀 Szybki start

```bash
mvn spring-boot:run
```

Aplikacja: http://localhost:8080/graphiql

## 📚 Przykładowe zapytania

### Pobierz wszystkie książki
```graphql
query {
  allBooks {
    id
    title
    author
    year
  }
}
```

### Dodaj książkę
```graphql
mutation {
  addBook(title: "1984", author: "George Orwell", year: 1949) {
    id
    title
  }
}
```

