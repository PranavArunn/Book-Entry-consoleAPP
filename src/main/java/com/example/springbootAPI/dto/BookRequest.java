package com.example.springbootAPI.dto;

import com.example.springbootAPI.Book.Book;
import jakarta.validation.constraints.NotBlank;

public record BookRequest(@NotBlank String author,
                          @NotBlank String title) {
    public Book toEntity(){
        Book book = new Book();
        book.setAuthor(author);
        book.setTitle(title);
        return book;

    }


}
