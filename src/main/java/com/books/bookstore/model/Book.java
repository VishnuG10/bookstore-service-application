package com.books.bookstore.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="Books")
public class Book {
    @Id
    @Column(name = "BookId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "BookTitle")
    @NotNull(message = "Book title cannot be null")
    private String title;
    @NotNull(message = "Book author cannot be null")
    @Column(name = "BookAuthor")
    private String author;
    @NotNull(message = "Book price cannot be null")
    @Min(value=1, message = "Book price should be greater than 0")
    @Positive(message = "Book price must be positive")
    @Column(name = "Price")
    private Double price;
    @NotNull(message = "Book stock cannot be null")
    @Min(value=1, message = "Book stock should be greater than 0")
    @Positive(message = "Book stock must be positive")
    @Column(name = "Stock")
    private int stock;
    @NotNull(message = "Book description cannot be null")
    @Column(name = "Description")
    private String description;

}
