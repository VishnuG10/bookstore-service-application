package com.books.bookstore.service;

import com.books.bookstore.exception.BookNotFoundException;
import com.books.bookstore.exception.OrderNotFoundException;
import com.books.bookstore.model.Order;
import com.books.bookstore.model.OrderDetail;
import com.books.bookstore.repository.BookRepository;
import com.books.bookstore.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private BookRepository bookRepository;

    public Order placeOrder(Order order) {
        List<OrderDetail> orderDetails=order.getBooks();
        for(OrderDetail o:orderDetails){
            if(bookRepository.findById(o.getBookId()).isEmpty()){
                throw new BookNotFoundException("Book not found.");
            }
        }
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders(){
        if(!orderRepository.findAll().isEmpty()) {
            return orderRepository.findAll();
        }
        else{
            throw new OrderNotFoundException("Orders not found.");
        }
    }

    public Order getOrder(Long orderId) {
        Order order=orderRepository.findById(orderId).orElse(null);
        if(order==null){
            throw new OrderNotFoundException("Order not found.");
        }
        return order;
    }

    public void cancelOrder(Long orderId) {
        Order order=orderRepository.findById(orderId).orElse(null);
        if(order==null){
            throw new OrderNotFoundException("Order not found.");
        }
        orderRepository.delete(order);
    }
}
