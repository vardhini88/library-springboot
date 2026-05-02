package com.assignment.library.controller;
 
import com.assignment.library.entity.Author;
import com.assignment.library.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
 
@Controller
@RequestMapping("/authors")
public class AuthorController {
 
    @Autowired
    private AuthorService authorService;
 
    @GetMapping("/list")
    public String listAuthors(Model model) {
        model.addAttribute("authors", authorService.getAllAuthors());
        return "listAuthors";
    }
 
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        return "addAuthor";
    }
 
    @PostMapping("/save")
    public String saveAuthor(@ModelAttribute Author author,
                             RedirectAttributes ra) {
        try {
            authorService.saveAuthor(author);
            ra.addFlashAttribute("success", "Author added successfully!");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error",
                "Email already exists. Please use a different email.");
        }
        return "redirect:/authors/list";
    }
 
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("author", authorService.getAuthorById(id));
        return "updateAuthor";
    }
 
    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @ModelAttribute Author author,
                               RedirectAttributes ra) {
        authorService.updateAuthor(id, author);
        ra.addFlashAttribute("success", "Author updated successfully!");
        return "redirect:/authors/list";
    }
}
