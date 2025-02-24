package com.books.bookstore.exception;

public class BookExistsException extends RuntimeException {
    public BookExistsException(String s) {
        super(s);
    }
}
