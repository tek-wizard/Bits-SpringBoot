package com.example.librarymanagement.service;

import com.example.librarymanagement.dto.BookAuthorView;
import com.example.librarymanagement.dto.BookForm;
import com.example.librarymanagement.entity.Book;

import java.util.List;

public interface BookService {

    List<Book> listAll();

    List<BookAuthorView> listBookAuthorDetails();

    Book getById(Long id);

    Book create(BookForm bookForm);

    Book update(Long id, BookForm bookForm);
}
