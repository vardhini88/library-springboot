package com.assignment.library.service;
 
import com.assignment.library.entity.Author;
import com.assignment.library.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
 
@Service
public class AuthorService {
 
    @Autowired
    private AuthorRepository authorRepository;
 
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }
 
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Author not found: " + id));
    }
 
    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }
 
    public Author updateAuthor(Long id, Author updated) {
        Author existing = getAuthorById(id);
        existing.setName(updated.getName());
        existing.setNationality(updated.getNationality());
        existing.setEmail(updated.getEmail());
        return authorRepository.save(existing);
    }
}
