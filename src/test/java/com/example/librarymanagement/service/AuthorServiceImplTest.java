package com.example.librarymanagement.service;

import com.example.librarymanagement.entity.Author;
import com.example.librarymanagement.exception.DuplicateResourceException;
import com.example.librarymanagement.exception.ResourceNotFoundException;
import com.example.librarymanagement.repository.AuthorRepository;
import com.example.librarymanagement.service.impl.AuthorServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorServiceImplTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("Ava Mitchell", "ava@example.com", "United States", "Writes practical guides.");
        author.setId(1L);
    }

    @Test
    void createThrowsWhenEmailAlreadyExists() {
        when(authorRepository.findByEmailIgnoreCase("ava@example.com")).thenReturn(Optional.of(author));

        assertThatThrownBy(() -> authorService.create(author))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessage("Author email already exists.");
    }

    @Test
    void updatePersistsModifiedAuthor() {
        Author updatedAuthor = new Author("Ava Mitchell", "ava.updated@example.com", "India", "Updated bio");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.findByEmailIgnoreCase("ava.updated@example.com")).thenReturn(Optional.empty());
        when(authorRepository.save(any(Author.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Author saved = authorService.update(1L, updatedAuthor);

        assertThat(saved.getEmail()).isEqualTo("ava.updated@example.com");
        assertThat(saved.getCountry()).isEqualTo("India");
        verify(authorRepository).save(author);
    }

    @Test
    void getByIdThrowsWhenAuthorIsMissing() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Author not found for id 99");
    }
}
