package com.example.booksecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.booksecurity.entity.Book;

public interface BookRepository extends 
                   JpaRepository<Book, Long> {
}
