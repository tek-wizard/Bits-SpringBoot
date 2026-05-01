package com.example.librarymanagement.dto;

import com.example.librarymanagement.entity.Book;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class BookForm {

    private Long id;

    @NotBlank(message = "Book title is required.")
    @Size(max = 150, message = "Book title cannot exceed 150 characters.")
    private String title;

    @NotBlank(message = "ISBN is required.")
    @Size(max = 20, message = "ISBN cannot exceed 20 characters.")
    private String isbn;

    @NotBlank(message = "Genre is required.")
    @Size(max = 60, message = "Genre cannot exceed 60 characters.")
    private String genre;

    @NotNull(message = "Price is required.")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero.")
    private BigDecimal price;

    @NotNull(message = "Publication year is required.")
    @Positive(message = "Publication year must be positive.")
    private Integer publicationYear;

    @NotNull(message = "Select an author.")
    private Long authorId;

    public static BookForm fromEntity(Book book) {
        BookForm form = new BookForm();
        form.setId(book.getId());
        form.setTitle(book.getTitle());
        form.setIsbn(book.getIsbn());
        form.setGenre(book.getGenre());
        form.setPrice(book.getPrice());
        form.setPublicationYear(book.getPublicationYear());
        form.setAuthorId(book.getAuthor().getId());
        return form;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
}
