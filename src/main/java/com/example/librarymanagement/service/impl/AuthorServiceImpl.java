package com.example.librarymanagement.service.impl;

import com.example.librarymanagement.entity.Author;
import com.example.librarymanagement.exception.DuplicateResourceException;
import com.example.librarymanagement.exception.ResourceNotFoundException;
import com.example.librarymanagement.repository.AuthorRepository;
import com.example.librarymanagement.service.AuthorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> listAll() {
        return authorRepository.findAllByOrderByNameAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public Author getById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found for id " + id));
    }

    @Override
    public Author create(Author author) {
        authorRepository.findByEmailIgnoreCase(author.getEmail())
                .ifPresent(existing -> {
                    throw new DuplicateResourceException("Author email already exists.");
                });
        return authorRepository.save(author);
    }

    @Override
    public Author update(Long id, Author author) {
        Author existingAuthor = getById(id);
        authorRepository.findByEmailIgnoreCase(author.getEmail())
                .filter(found -> !found.getId().equals(id))
                .ifPresent(found -> {
                    throw new DuplicateResourceException("Author email already exists.");
                });

        existingAuthor.setName(author.getName());
        existingAuthor.setEmail(author.getEmail());
        existingAuthor.setCountry(author.getCountry());
        existingAuthor.setBiography(author.getBiography());
        return authorRepository.save(existingAuthor);
    }
}
