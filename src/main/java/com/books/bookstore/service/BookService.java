package com.books.bookstore.service;

import com.books.bookstore.exception.BookExistsException;
import com.books.bookstore.exception.BookNotFoundException;
import com.books.bookstore.exception.OrderNotFoundException;
import com.books.bookstore.model.Book;
import com.books.bookstore.model.Order;
import com.books.bookstore.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public Book addBook(Book book) {
        if(bookRepository.findById(book.getId()).isPresent()){
            throw new BookExistsException("Book exists");
        }
        else {
            return bookRepository.save(book);
        }
    }

    public List<Book> getAllBooks() {
        if(bookRepository.findAll().isEmpty())
            throw new BookNotFoundException("Books not found.");
        return bookRepository.findAll();
    }

    public Book getOrder(Long bookId) {
        if(bookRepository.findById(bookId).isEmpty())
            throw new BookNotFoundException("Book not found.");
        return bookRepository.findById(bookId).orElse(null);
    }

    public void removeBook(Long bookId) {
        Book book=bookRepository.findById(bookId).orElse(null);
        if(book==null){
            throw new BookNotFoundException("Book not found.");
        }
        bookRepository.delete(book);
    }
}
