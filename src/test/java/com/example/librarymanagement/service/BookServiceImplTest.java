package com.example.librarymanagement.service;

import com.example.librarymanagement.dto.BookAuthorView;
import com.example.librarymanagement.dto.BookForm;
import com.example.librarymanagement.entity.Author;
import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.exception.DuplicateResourceException;
import com.example.librarymanagement.exception.ResourceNotFoundException;
import com.example.librarymanagement.repository.AuthorRepository;
import com.example.librarymanagement.repository.BookRepository;
import com.example.librarymanagement.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private BookForm bookForm;
    private Author author;
    private Book existingBook;

    @BeforeEach
    void setUp() {
        author = new Author("Noah Bennett", "noah@example.com", "Canada", "Architect and writer.");
        author.setId(7L);

        bookForm = new BookForm();
        bookForm.setTitle("Reliable Service Design");
        bookForm.setIsbn("ISBN-2001");
        bookForm.setGenre("Technology");
        bookForm.setPrice(new BigDecimal("34.50"));
        bookForm.setPublicationYear(2024);
        bookForm.setAuthorId(7L);

        existingBook = new Book("Old Title", "ISBN-1111", "Technology", new BigDecimal("20.00"), 2021, author);
        existingBook.setId(3L);
    }

    @Test
    void createThrowsWhenIsbnAlreadyExists() {
        when(bookRepository.findByIsbnIgnoreCase("ISBN-2001")).thenReturn(Optional.of(existingBook));

        assertThatThrownBy(() -> bookService.create(bookForm))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessage("Book ISBN already exists.");
    }

    @Test
    void updateThrowsWhenAuthorDoesNotExist() {
        when(bookRepository.findDetailedById(3L)).thenReturn(Optional.of(existingBook));
        when(bookRepository.findByIsbnIgnoreCase("ISBN-2001")).thenReturn(Optional.empty());
        when(authorRepository.findById(7L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.update(3L, bookForm))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Selected author not found.");
    }

    @Test
    void createSavesBookWithResolvedAuthor() {
        when(bookRepository.findByIsbnIgnoreCase("ISBN-2001")).thenReturn(Optional.empty());
        when(authorRepository.findById(7L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> {
            Book savedBook = invocation.getArgument(0);
            savedBook.setId(10L);
            return savedBook;
        });

        Book saved = bookService.create(bookForm);

        assertThat(saved.getId()).isEqualTo(10L);
        assertThat(saved.getAuthor().getName()).isEqualTo("Noah Bennett");
        assertThat(saved.getTitle()).isEqualTo("Reliable Service Design");
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void listBookAuthorDetailsDelegatesToRepository() {
        List<BookAuthorView> expected = List.of(
                new BookAuthorView(1L, "Reliable Service Design", "ISBN-2001", "Noah Bennett", "noah@example.com")
        );
        when(bookRepository.findBookAuthorDetails()).thenReturn(expected);

        List<BookAuthorView> result = bookService.listBookAuthorDetails();

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().getAuthorName()).isEqualTo("Noah Bennett");
    }
}
