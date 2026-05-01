package com.example.librarymanagement.config;

import com.example.librarymanagement.entity.Author;
import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.repository.AuthorRepository;
import com.example.librarymanagement.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadSampleData(AuthorRepository authorRepository, BookRepository bookRepository) {
        return args -> {
            if (authorRepository.count() > 0 || bookRepository.count() > 0) {
                return;
            }

            List<Author> authors = authorRepository.saveAll(List.of(
                    new Author("Riya Sharma", "riya.sharma@example.com", "India", "Writes introductory programming books."),
                    new Author("Arjun Mehta", "arjun.mehta@example.com", "India", "Focuses on database and SQL topics."),
                    new Author("Neha Kapoor", "neha.kapoor@example.com", "India", "Covers web development basics."),
                    new Author("Daniel Ross", "daniel.ross@example.com", "United States", "Teaches software testing."),
                    new Author("Sara Lee", "sara.lee@example.com", "Canada", "Writes on operating systems."),
                    new Author("Michael Grant", "michael.grant@example.com", "United Kingdom", "Works in network security."),
                    new Author("Priya Nair", "priya.nair@example.com", "India", "Writes about data structures."),
                    new Author("Ethan Clark", "ethan.clark@example.com", "Australia", "Focuses on cloud computing."),
                    new Author("Aisha Khan", "aisha.khan@example.com", "Pakistan", "Covers software engineering."),
                    new Author("Rahul Sen", "rahul.sen@example.com", "India", "Writes on Java and Spring.")
            ));

            bookRepository.saveAll(List.of(
                    new Book("Java Fundamentals", "ISBN-1001", "Programming", new BigDecimal("29.99"), 2019, authors.get(0)),
                    new Book("Database Concepts", "ISBN-1002", "Database", new BigDecimal("34.50"), 2020, authors.get(1)),
                    new Book("Web Development Basics", "ISBN-1003", "Web", new BigDecimal("24.75"), 2018, authors.get(2)),
                    new Book("Software Testing Guide", "ISBN-1004", "Testing", new BigDecimal("31.20"), 2021, authors.get(3)),
                    new Book("Operating Systems Notes", "ISBN-1005", "Systems", new BigDecimal("27.80"), 2022, authors.get(4)),
                    new Book("Network Security Essentials", "ISBN-1006", "Security", new BigDecimal("38.10"), 2023, authors.get(5)),
                    new Book("Data Structures in Practice", "ISBN-1007", "Programming", new BigDecimal("22.40"), 2021, authors.get(6)),
                    new Book("Cloud Computing Basics", "ISBN-1008", "Cloud", new BigDecimal("35.00"), 2020, authors.get(7)),
                    new Book("Software Engineering Principles", "ISBN-1009", "Engineering", new BigDecimal("26.95"), 2024, authors.get(8)),
                    new Book("Spring Boot for Beginners", "ISBN-1010", "Programming", new BigDecimal("30.60"), 2023, authors.get(9))
            ));
        };
    }
}
