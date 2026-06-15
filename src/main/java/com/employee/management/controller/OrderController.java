package com.employee.management.controller;

import com.employee.management.dto.OrderResponse;
import com.employee.management.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/order")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestHeader("X-Student-ID") String studentId) {

        return orderService.createOrder(studentId)
                .map( orderResponse -> ResponseEntity < > (orderResponse, HttpStatus.))
                .orElseGet(()-> ResponseEntity.badRequest().build());
    }
}
