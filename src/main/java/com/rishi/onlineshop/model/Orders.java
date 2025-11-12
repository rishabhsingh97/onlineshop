package com.rishi.onlineshop.model;

import lombok.Data;

import java.util.List;

@Data
public class Orders {

    List<OrderItem> orderItems;
    Customer customer;
}
