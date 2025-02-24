package com.books.bookstore.controller;

import com.books.bookstore.dto.ResponseWrapper;
import com.books.bookstore.exception.BookExistsException;
import com.books.bookstore.exception.BookNotFoundException;
import com.books.bookstore.exception.OrderNotFoundException;
import com.books.bookstore.model.Book;
import com.books.bookstore.model.Order;
import com.books.bookstore.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Books")
@CrossOrigin(origins = "https://editor.swagger.io")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/book")
    public ResponseEntity<ResponseWrapper<?>> addBook(@Valid @RequestBody Book book){
        try {
            Book placedOrder=bookService.addBook(book);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(placedOrder));
        }
        catch (BookExistsException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @GetMapping("/getAllBooks")
    public ResponseEntity<ResponseWrapper<?>> getAllBooks(){
        try {
            List<Book> books=bookService.getAllBooks();
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(books));
        }
        catch (BookNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @GetMapping("/getBook")
    public ResponseEntity<ResponseWrapper<?>> getOrder(@RequestParam Long bookId ){
        try {
            Book book=bookService.getOrder(bookId);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(book));
        }
        catch (BookNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @DeleteMapping("/removeBook")
    public ResponseEntity<ResponseWrapper<?>> removeBook(@RequestParam Long bookId ){
        try {
            bookService.removeBook(bookId);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>("Book removed."));
        }
        catch (BookNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }
}
