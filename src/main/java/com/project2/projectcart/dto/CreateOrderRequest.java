package com.project2.projectcart.dto;

import com.project2.projectcart.entity.OrderItem;

import java.util.List;

public class CreateOrderRequest
{
    private List<OrderItemDto> orderItems;

    public List<OrderItemDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemDto> orderItems) {
        this.orderItems = orderItems;
    }


}
