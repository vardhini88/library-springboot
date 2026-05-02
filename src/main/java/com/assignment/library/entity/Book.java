package com.assignment.library.entity;
 
import jakarta.persistence.*;
 
@Entity
@Table(name = "books")
public class Book {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false)
    private String title;
 
    @Column(nullable = false)
    private String genre;
 
    @Column(nullable = false)
    private Double price;
 
    @Column(nullable = false)
    private Integer publicationYear;
 
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;
 
    // No-arg constructor
    public Book() {}
 
    // Constructor for seeding
    public Book(String title, String genre, Double price,
                Integer publicationYear, Author author) {
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.publicationYear = publicationYear;
        this.author = author;
    }
 
    // Getters
    public Long getId()               { return id; }
    public String getTitle()          { return title; }
    public String getGenre()          { return genre; }
    public Double getPrice()          { return price; }
    public Integer getPublicationYear(){ return publicationYear; }
    public Author getAuthor()         { return author; }
 
    // Setters
    public void setId(Long id)                     { this.id = id; }
    public void setTitle(String title)             { this.title = title; }
    public void setGenre(String genre)             { this.genre = genre; }
    public void setPrice(Double price)             { this.price = price; }
    public void setPublicationYear(Integer y)      { this.publicationYear = y; }
    public void setAuthor(Author author)           { this.author = author; }
}
