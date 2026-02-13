package com.app.ecomApp.dto;

import com.app.ecomApp.model.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {

    private Long id;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private List<OrderItemDto> orderItem;
    private LocalDateTime createdAt;

}
