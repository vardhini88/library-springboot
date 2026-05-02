package com.assignment.library;
 
import com.assignment.library.entity.Author;
import com.assignment.library.entity.Book;
import com.assignment.library.repository.AuthorRepository;
import com.assignment.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import java.util.Arrays;
import java.util.List;
 
@SpringBootApplication
public class LibraryApplication extends SpringBootServletInitializer {
 
    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }
 
    @Bean
    CommandLineRunner seedData(AuthorRepository authorRepo,
                               BookRepository bookRepo) {
        return args -> {
            List<Author> authors = Arrays.asList(
                new Author("J.K. Rowling",       "British",  "jkr@books.com"),
                new Author("George Orwell",       "British",  "orwell@books.com"),
                new Author("Leo Tolstoy",         "Russian",  "tolstoy@books.com"),
                new Author("Mark Twain",          "American", "twain@books.com"),
                new Author("Jane Austen",         "British",  "austen@books.com"),
                new Author("F. Scott Fitzgerald", "American", "scott@books.com"),
                new Author("Ernest Hemingway",    "American", "ernest@books.com"),
                new Author("Charles Dickens",     "British",  "dickens@books.com"),
                new Author("Victor Hugo",         "French",   "hugo@books.com"),
                new Author("Fyodor Dostoevsky",   "Russian",  "fyodor@books.com")
            );
            authorRepo.saveAll(authors);
 
            List<Book> books = Arrays.asList(
                new Book("Harry Potter",          "Fantasy",       499.0, 1997, authors.get(0)),
                new Book("1984",                  "Dystopian",     299.0, 1949, authors.get(1)),
                new Book("War and Peace",         "Historical",    599.0, 1869, authors.get(2)),
                new Book("Tom Sawyer",            "Adventure",     249.0, 1876, authors.get(3)),
                new Book("Pride and Prejudice",   "Romance",       349.0, 1813, authors.get(4)),
                new Book("The Great Gatsby",      "Novel",         299.0, 1925, authors.get(5)),
                new Book("The Old Man and Sea",   "Fiction",       279.0, 1952, authors.get(6)),
                new Book("Oliver Twist",          "Classic",       319.0, 1837, authors.get(7)),
                new Book("Les Miserables",        "Historical",    549.0, 1862, authors.get(8)),
                new Book("Crime and Punishment",  "Psychological", 399.0, 1866, authors.get(9))
            );
            bookRepo.saveAll(books);
        };
    }
}
