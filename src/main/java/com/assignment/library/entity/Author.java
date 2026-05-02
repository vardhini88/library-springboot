package com.assignment.library.entity;
 
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
 
@Entity
@Table(name = "authors")
public class Author {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false)
    private String name;
 
    @Column(nullable = false)
    private String nationality;
 
    @Column(unique = true, nullable = false)
    private String email;
 
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Book> books = new ArrayList<>();
 
    // No-arg constructor (required by JPA)
    public Author() {}
 
    // Constructor for seeding
    public Author(String name, String nationality, String email) {
        this.name = name;
        this.nationality = nationality;
        this.email = email;
    }
 
    // Getters
    public Long getId()          { return id; }
    public String getName()      { return name; }
    public String getNationality(){ return nationality; }
    public String getEmail()     { return email; }
    public List<Book> getBooks() { return books; }
 
    // Setters
    public void setId(Long id)               { this.id = id; }
    public void setName(String name)         { this.name = name; }
    public void setNationality(String n)     { this.nationality = n; }
    public void setEmail(String email)       { this.email = email; }
    public void setBooks(List<Book> books)   { this.books = books; }
}