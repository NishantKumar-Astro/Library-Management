package com.example.LibraryManagment.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.web.WebProperties;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int BookId;
    private String Name;
    private String Description;
    private int PageCount;
    private String Authorname;
    private String Genre;
    private int Volume;

    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;
}
