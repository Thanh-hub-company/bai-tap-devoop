package com.bookstore.book;

import com.bookstore.book.model.Book;
import com.bookstore.book.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(BookServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner initBooks(BookRepository bookRepository) {
        return args -> {
            if (bookRepository.count() == 0) {
                bookRepository.save(new Book(null, "Clean Code", "Robert C. Martin", 350000.0));
                bookRepository.save(new Book(null, "Designing Data-Intensive Applications", "Martin Kleppmann", 520000.0));
                bookRepository.save(new Book(null, "Spring Microservices in Action", "John Carnell", 420000.0));
            }
        };
    }
}
