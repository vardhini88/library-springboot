package com.assignment.library.repository;
 
import com.assignment.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
 
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
 
    // Custom JPQL inner join query
    @Query("SELECT b FROM Book b INNER JOIN b.author a")
    List<Book> findAllBooksWithAuthors();
}
