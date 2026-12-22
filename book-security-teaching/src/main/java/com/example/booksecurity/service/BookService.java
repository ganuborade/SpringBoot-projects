package com.example.booksecurity.service;

import java.util.List;
import com.example.booksecurity.entity.Book;

public interface BookService {
    Book addBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(Long bookId);
}
