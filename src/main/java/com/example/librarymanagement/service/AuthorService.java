package com.example.librarymanagement.service;

import com.example.librarymanagement.entity.Author;

import java.util.List;

public interface AuthorService {

    List<Author> listAll();

    Author getById(Long id);

    Author create(Author author);

    Author update(Long id, Author author);
}
