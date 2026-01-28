package com.example.LibraryManagment.Service;
import java.io.IOException;
import java.util.*;

import com.example.LibraryManagment.Model.Book;
import com.example.LibraryManagment.Repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class BookService {

    @Autowired
    private BookRepo repo;

    public List<Book> getAllProducts() {
        return repo.findAll();
    }
    
    public Book getBookById(int id) {
        return repo.findById(id).orElse(new Book());
    }

    public Book addBook(Book book, MultipartFile imageFile) {
        return null;
    }

    public Book updateBook(int id,
                           Book book,
                           MultipartFile imageFile)
            throws IOException {
        book.setImageName(imageFile.getOriginalFilename());
        book.setImageType(imageFile.getContentType());
        book.setImageData(imageFile.getBytes());
        return repo.save(book);
    }

    public void deleteBook(int id) {
        repo.deleteById(id);
    }

    public List<Book> getBookByAuthorName(String authorName) {
        return repo.findByAuthorNameContainingIgnoreCase(authorName);
    }

    public List<Book> getBookByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    public List<Book> getBookByGenre(String genre) {
        return repo.findByGenreContainingIgnoreCase(genre);
    }
}
