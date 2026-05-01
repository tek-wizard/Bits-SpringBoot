package com.example.librarymanagement.repository;

import com.example.librarymanagement.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    List<Author> findAllByOrderByNameAsc();

    Optional<Author> findByEmailIgnoreCase(String email);
}
