package com.employee.management.dto;

import com.employee.management.model.OrderStatus;
import com.employee.management.model.Orderitem;
import com.employee.management.orderitemdto.OrderItemDTO;
import com.employee.management.orderitemdto.OrderItemDTO;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {
    private Long id;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private List<OrderItemDTO> Item;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
