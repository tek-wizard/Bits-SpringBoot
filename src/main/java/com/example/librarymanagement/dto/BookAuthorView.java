package com.example.librarymanagement.dto;

public class BookAuthorView {

    private final Long bookId;
    private final String bookTitle;
    private final String isbn;
    private final String authorName;
    private final String authorEmail;

    public BookAuthorView(Long bookId, String bookTitle, String isbn, String authorName, String authorEmail) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.isbn = isbn;
        this.authorName = authorName;
        this.authorEmail = authorEmail;
    }

    public Long getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getAuthorEmail() {
        return authorEmail;
    }
}
