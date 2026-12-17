package com.example.springbootAPI.service;

import com.example.springbootAPI.Book.Book;
import com.example.springbootAPI.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository){
        this.repository = repository;
    }

    public Book create(Book book){
        return repository.save(book);
    }

    public Book getbyID(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));

    }

    public Book update(Long id, Book changes){
        Book existing = getbyID(id);
        existing.setTitle(changes.getTitle());
        existing.setAuthor(changes.getAuthor());
        return repository.save(existing);

    }

    public Page<Book> getAll(Pageable pageable){
        return repository.findAll(pageable);
    }

    public void delete(Long id){
        repository.delete(getbyID(id));
    }




}
