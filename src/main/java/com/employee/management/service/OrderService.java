package com.employee.management.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartService cartService;
    private final StudentService studentService;
    public OrderService(CartService cartService) {
        this.cartService = cartService;
    }

    public Optional<Object> createOrder(String student){
        //Validate the cart
        List<CartItem>cartItem=cartService.getCart(studentId);
        //Validate the user
        //Calculate totalPrice
        //Create Order
        //Clear the cart

    }
}
