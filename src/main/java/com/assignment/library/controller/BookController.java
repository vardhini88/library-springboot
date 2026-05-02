package com.assignment.library.controller;
 
import com.assignment.library.entity.Author;
import com.assignment.library.entity.Book;
import com.assignment.library.repository.AuthorRepository;
import com.assignment.library.service.AuthorService;
import com.assignment.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
 
@Controller
@RequestMapping("/books")
public class BookController {
 
    @Autowired private BookService bookService;
    @Autowired private AuthorService authorService;
    @Autowired private AuthorRepository authorRepository;
 
    // READ: list all books (uses inner join query)
    @GetMapping("/list")
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "listBooks";
    }
 
    // CREATE: show form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        return "addBook";
    }
 
    // CREATE: handle submission
    @PostMapping("/save")
    public String saveBook(@RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double price,
                           @RequestParam Integer publicationYear,
                           @RequestParam Long authorId,
                           RedirectAttributes ra) {
        try {
            Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));
            Book book = new Book(title, genre, price, publicationYear, author);
            bookService.saveBook(book);
            ra.addFlashAttribute("success", "Book added successfully!");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "Integrity violation: " + e.getMessage());
        }
        return "redirect:/books/list";
    }
 
    // UPDATE: show pre-filled form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        model.addAttribute("authors", authorService.getAllAuthors());
        return "updateBook";
    }
 
    // UPDATE: handle update
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id,
                             @RequestParam String title,
                             @RequestParam String genre,
                             @RequestParam Double price,
                             @RequestParam Integer publicationYear,
                             @RequestParam Long authorId,
                             RedirectAttributes ra) {
        Author author = authorRepository.findById(authorId)
            .orElseThrow(() -> new RuntimeException("Author not found"));
        Book updated = new Book(title, genre, price, publicationYear, author);
        bookService.updateBook(id, updated);
        ra.addFlashAttribute("success", "Book updated successfully!");
        return "redirect:/books/list";
    }
}
