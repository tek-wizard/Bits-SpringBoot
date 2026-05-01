package com.example.librarymanagement.repository;

import com.example.librarymanagement.dto.BookAuthorView;
import com.example.librarymanagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("""
            select b
            from Book b
            join fetch b.author a
            order by b.title asc
            """)
    List<Book> findAllWithAuthors();

    Optional<Book> findByIsbnIgnoreCase(String isbn);

    @Query("""
            select b
            from Book b
            join fetch b.author a
            where b.id = :id
            """)
    Optional<Book> findDetailedById(@Param("id") Long id);

    @Query("""
            select new com.example.librarymanagement.dto.BookAuthorView(
                b.id,
                b.title,
                b.isbn,
                a.name,
                a.email
            )
            from Book b
            inner join b.author a
            order by b.title asc
            """)
    List<BookAuthorView> findBookAuthorDetails();
}
