package com.assignment.library.service;
 
import com.assignment.library.entity.Book;
import com.assignment.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
 
@Service
public class BookService {
 
    @Autowired
    private BookRepository bookRepository;
 
    public List<Book> getAllBooks() {
        return bookRepository.findAllBooksWithAuthors();
    }
 
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Book not found: " + id));
    }
 
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }
 
    public Book updateBook(Long id, Book updated) {
        Book existing = getBookById(id);
        existing.setTitle(updated.getTitle());
        existing.setGenre(updated.getGenre());
        existing.setPrice(updated.getPrice());
        existing.setPublicationYear(updated.getPublicationYear());
        existing.setAuthor(updated.getAuthor());
        return bookRepository.save(existing);
    }
}
