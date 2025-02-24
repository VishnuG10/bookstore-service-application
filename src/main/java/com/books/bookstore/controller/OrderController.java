package com.books.bookstore.controller;

import com.books.bookstore.dto.ResponseWrapper;
import com.books.bookstore.exception.BookNotFoundException;
import com.books.bookstore.exception.OrderNotFoundException;
import com.books.bookstore.model.Order;
import com.books.bookstore.service.OrderService;
import jakarta.persistence.Access;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Orders")
@CrossOrigin(origins = "https://editor.swagger.io")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/order")
    public ResponseEntity<ResponseWrapper<?>> placeOrder(@Valid @RequestBody Order order){
        try {
            Order placedOrder=orderService.placeOrder(order);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(placedOrder));
        }
        catch (BookNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @GetMapping("/getAllOrders")
    public ResponseEntity<ResponseWrapper<?>> getAllOrders(){
        try {
            List<Order> orders=orderService.getAllOrders();
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(orders));
        }
        catch (OrderNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @GetMapping("/getOrder")
    public ResponseEntity<ResponseWrapper<?>> getOrder(@RequestParam Long orderId ){
        try {
            Order order=orderService.getOrder(orderId);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(order));
        }
        catch (OrderNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @DeleteMapping("/cancelOrder")
    public ResponseEntity<ResponseWrapper<?>> cancelOrder(@RequestParam Long orderId ){
        try {
            orderService.cancelOrder(orderId);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>("Order canceled."));
        }
        catch (OrderNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }
}
