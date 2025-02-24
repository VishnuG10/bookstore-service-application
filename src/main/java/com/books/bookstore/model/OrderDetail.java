package com.books.bookstore.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetail implements Serializable {
    @NotNull(message = "Book Id cannot be null")
    private Long bookId;

    @NotNull(message = "Book title cannot be null")
    @Min(value=1, message = "Book quantity should be greater than 0")
    @Positive(message = "Book quantity must be positive")
    private int quantity;
}
