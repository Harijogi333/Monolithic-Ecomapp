package com.app.ecomApp.dto;

import lombok.Data;

@Data
public class cartItemRequest {
    private Long productId;
    private Integer quantity;
}
