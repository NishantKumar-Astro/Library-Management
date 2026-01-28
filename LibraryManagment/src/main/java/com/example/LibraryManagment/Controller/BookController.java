package com.example.LibraryManagment.Controller;

import com.example.LibraryManagment.Model.Book;
import com.example.LibraryManagment.Repo.BookRepo;
import com.example.LibraryManagment.Service.BookService;
import com.sun.net.httpserver.HttpsServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.DelegatingServerHttpResponse;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.font.MultipleMaster;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class BookController {
    @Autowired
    private BookService service;

    @RequestMapping("/")  //for Testing
    public String
    greet() {
        return "Hello world";
    }

    @GetMapping("/Book")
    public ResponseEntity<List<Book>>
    getAllBooks() {
        return new ResponseEntity<>
                (service.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/Book/{id}")
    public ResponseEntity<Book>
    getBookById(@PathVariable int id) {

        Book book = service.getBookById(id);

        if (book != null)
            return new ResponseEntity<>
                    (book, HttpStatus.OK);
        else
            return new ResponseEntity<>
                    (HttpStatus.NOT_FOUND);
    }

    @GetMapping("/Book/{AuthorName}")
    public ResponseEntity<List<Book>>
    getBookbyAuthorName(@PathVariable String AuthorName) {

        List<Book> books = service.getBookByAuthorName(AuthorName);

        if (books != null)
            return new ResponseEntity<>
                    (books, HttpStatus.OK);
        else
            return new ResponseEntity<>
                    (HttpStatus.NOT_FOUND);

    }

    @GetMapping("/Book/{Name}")
    public ResponseEntity<List<Book>>
    getBookbyName(@PathVariable String Name) {

        List<Book> books = service.getBookByName(Name);

        if (books != null)
            return new ResponseEntity<>
                    (books, HttpStatus.OK);
        else
            return new ResponseEntity<>
                    (HttpStatus.NOT_FOUND);
    }

    @GetMapping("/Book/{genre}")
    public ResponseEntity<List<Book>>
    getBookbyGenre(@PathVariable String genre){

        List<Book> books = service.getBookByGenre(genre);

        if (books != null)
            return new ResponseEntity<>
                    (books, HttpStatus.OK);
        else
            return new ResponseEntity<>
                    (HttpStatus.NOT_FOUND);
    }

    @PostMapping("/Book")
    public ResponseEntity<?>
    addBook(@RequestPart Book book,
            @RequestPart MultipartFile imageFile) {

        try {
            Book book1 =
                    service.addBook(book,imageFile);
            return new ResponseEntity<>
                    (book1 , HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>
                    (e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/book/{bookid}/image")
    public ResponseEntity<byte[]>
    getImageBookId (@PathVariable int bookId) {
        Book book = service.getBookById(bookId);
        byte[] imagefile = book.getImageData();

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(book.getImageType()))
                .body(imagefile);

    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String>
    updateBook (@PathVariable int id,
                   @RequestPart Book book,
                   @RequestPart MultipartFile imageFile) {

        try {
            Book book1 =
                    service.updateBook(id, book , imageFile);
        } catch ( IOException e) {
            throw new RuntimeException(e);
        }

        if( book != null)
            return new ResponseEntity<>
                    ("Update", HttpStatus.OK);
        else
            return new ResponseEntity<>
                    ("Failed to update",
                            HttpStatus.BAD_REQUEST);

    }

    @DeleteMapping("/book/{id}")
    public ResponseEntity<String>
    deleteBook(@PathVariable int id) {
        Book book = service.getBookById(id);
        if (book != null){
            service.deleteBook(id);
            return new ResponseEntity<>
                    ("Deleted", HttpStatus.OK);
        }
        else
            return new ResponseEntity<>
                    ("Book not found",
                            HttpStatus.NOT_FOUND);
    }
}















