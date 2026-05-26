package com.btvn.bai2.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {

    private Long userId;
    private Double totalAmount;
}