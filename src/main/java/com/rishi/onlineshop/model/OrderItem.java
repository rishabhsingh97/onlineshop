package com.rishi.onlineshop.model;

import lombok.Data;

@Data
public class OrderItem {

    private Product product;
    private Integer quantity;
}
