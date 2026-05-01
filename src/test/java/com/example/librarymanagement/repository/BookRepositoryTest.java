package com.example.librarymanagement.repository;

import com.example.librarymanagement.dto.BookAuthorView;
import com.example.librarymanagement.entity.Author;
import com.example.librarymanagement.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Test
    void findBookAuthorDetailsReturnsDtoProjectionFromInnerJoin() {
        Author author = authorRepository.save(
                new Author("Jordan Lee", "jordan.lee@example.com", "Canada", "Focuses on systems design.")
        );
        bookRepository.save(
                new Book("Practical Reliability", "TEST-ISBN-1", "Technology", new BigDecimal("19.99"), 2024, author)
        );

        List<BookAuthorView> results = bookRepository.findBookAuthorDetails();

        assertThat(results).hasSize(1);
        assertThat(results.getFirst().getBookTitle()).isEqualTo("Practical Reliability");
        assertThat(results.getFirst().getAuthorName()).isEqualTo("Jordan Lee");
        assertThat(results.getFirst().getAuthorEmail()).isEqualTo("jordan.lee@example.com");
    }

    @Test
    void findAllWithAuthorsLoadsAssociatedAuthorData() {
        Author author = authorRepository.save(
                new Author("Mira Fox", "mira.fox@example.com", "Australia", "Builds data products.")
        );
        bookRepository.save(
                new Book("Metrics that Matter", "TEST-ISBN-2", "Analytics", new BigDecimal("21.50"), 2023, author)
        );

        List<Book> books = bookRepository.findAllWithAuthors();

        assertThat(books).hasSize(1);
        assertThat(books.getFirst().getAuthor().getName()).isEqualTo("Mira Fox");
    }
}
