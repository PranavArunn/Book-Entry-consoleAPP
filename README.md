# Book Library API

A CRUD REST API for managing books, built with Spring Boot, Spring Data JPA and H2.

## Features
- Create, read, update and delete books
- Paginated book list
- Input validation and clear error responses
- Integration tests with MockMvc

## Run

Windows:

    mvnw.cmd spring-boot:run

macOS / Linux:

    ./mvnw spring-boot:run

The API runs at `http://localhost:8080/books`.

## Endpoints

| Method | URL | Action |
|---|---|---|
| GET | /books | List books, e.g. `?page=0&size=5&sort=title` |
| GET | /books/{id} | Get one book |
| POST | /books | Add a book |
| PUT | /books/{id} | Update a book |
| DELETE | /books/{id} | Delete a book |

## Sample request body

```json
{"title": "The Hobbit", "author": "J.R.R. Tolkien"}
```

## Test

    mvnw.cmd test

On macOS / Linux, use `./mvnw test`.

---
Made by Pranav Arun
