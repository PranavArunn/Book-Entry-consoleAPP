package com.example.springbootAPI.controller;

import com.example.springbootAPI.Book.Book;
import com.example.springbootAPI.dto.BookRequest;
import com.example.springbootAPI.dto.BookResponse;
import com.example.springbootAPI.service.BookService;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @GetMapping
    public Page<BookResponse> getAll(Pageable pageable){
        return bookService.getAll(pageable).map(BookResponse::from);
    }

    @GetMapping("/{id}")
    public BookResponse getbyID(@PathVariable("id") long id){
         return BookResponse.from(bookService.getbyID(id));
    }

    @PostMapping
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest request){
        Book saved = bookService.create(new Book(request.title(), request.author()));
        return ResponseEntity.status(HttpStatus.CREATED).body(BookResponse.from(saved));
    }


    @PutMapping("/{id}")
    public BookResponse update(@PathVariable("id") long id, @Valid @RequestBody BookRequest request){
        Book changes = new Book(request.title(), request.author());
        return BookResponse.from(bookService.update(id, changes));
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable("id") long id){
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
