package com.books.bookstore.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Orders")
public class Order {
    @Id
    @Column(name = "OrderId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    @NotNull(message = "Customer Id cannot be null")
    @Column(name = "CustomerId")
    private Long customerId;
    @Column(name = "Books", columnDefinition = "BLOB")
    @Valid
    private List<OrderDetail> books;
}
