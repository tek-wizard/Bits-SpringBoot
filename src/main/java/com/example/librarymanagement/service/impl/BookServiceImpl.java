package com.example.librarymanagement.service.impl;

import com.example.librarymanagement.dto.BookAuthorView;
import com.example.librarymanagement.dto.BookForm;
import com.example.librarymanagement.entity.Author;
import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.exception.DuplicateResourceException;
import com.example.librarymanagement.exception.ResourceNotFoundException;
import com.example.librarymanagement.repository.AuthorRepository;
import com.example.librarymanagement.repository.BookRepository;
import com.example.librarymanagement.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> listAll() {
        return bookRepository.findAllWithAuthors();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookAuthorView> listBookAuthorDetails() {
        return bookRepository.findBookAuthorDetails();
    }

    @Override
    @Transactional(readOnly = true)
    public Book getById(Long id) {
        return bookRepository.findDetailedById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found for id " + id));
    }

    @Override
    public Book create(BookForm bookForm) {
        bookRepository.findByIsbnIgnoreCase(bookForm.getIsbn())
                .ifPresent(existing -> {
                    throw new DuplicateResourceException("Book ISBN already exists.");
                });

        Author author = authorRepository.findById(bookForm.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Selected author not found."));

        return bookRepository.save(mapToEntity(new Book(), bookForm, author));
    }

    @Override
    public Book update(Long id, BookForm bookForm) {
        Book existingBook = getById(id);
        bookRepository.findByIsbnIgnoreCase(bookForm.getIsbn())
                .filter(found -> !found.getId().equals(id))
                .ifPresent(found -> {
                    throw new DuplicateResourceException("Book ISBN already exists.");
                });

        Author author = authorRepository.findById(bookForm.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Selected author not found."));

        return bookRepository.save(mapToEntity(existingBook, bookForm, author));
    }

    private Book mapToEntity(Book book, BookForm bookForm, Author author) {
        book.setTitle(bookForm.getTitle());
        book.setIsbn(bookForm.getIsbn());
        book.setGenre(bookForm.getGenre());
        book.setPrice(bookForm.getPrice());
        book.setPublicationYear(bookForm.getPublicationYear());
        book.setAuthor(author);
        return book;
    }
}
