package com.example.librarymanagement.repository;

import com.example.librarymanagement.entity.Author;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void findByEmailIgnoreCaseReturnsMatchingAuthor() {
        Author savedAuthor = authorRepository.save(
                new Author("Casey Nolan", "CASEY.NOLAN@example.com", "India", "Writes about engineering delivery.")
        );

        Optional<Author> result = authorRepository.findByEmailIgnoreCase("casey.nolan@example.com");

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(savedAuthor.getId());
        assertThat(result.get().getName()).isEqualTo("Casey Nolan");
    }
}
