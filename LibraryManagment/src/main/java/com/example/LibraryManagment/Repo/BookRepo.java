package com.example.LibraryManagment.Repo;

import com.example.LibraryManagment.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepo extends JpaRepository<Book,Integer> {
    List<Book> findByNameContainingIgnoreCase(String namePart);
    List<Book> findByAuthorNameContainingIgnoreCase(String authornamePart);
    List<Book> findByGenreContainingIgnoreCase(String genrePart);
}
