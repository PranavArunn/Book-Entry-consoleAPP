package com.example.springbootAPI.dto;

import com.example.springbootAPI.Book.Book;

public record BookResponse(Long id, String author, String title) {
      public static BookResponse from(Book b){
            return new BookResponse(b.getId(), b.getAuthor(), b.getTitle());

      }
}
