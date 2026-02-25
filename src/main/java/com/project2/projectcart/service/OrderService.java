package com.project2.projectcart.service;

import com.project2.projectcart.dto.CreateOrderRequest;
import com.project2.projectcart.dto.OrderItemDto;
import com.project2.projectcart.entity.Order;
import com.project2.projectcart.entity.OrderItem;
import com.project2.projectcart.entity.Product;
import com.project2.projectcart.repository.OrderRepository;
import com.project2.projectcart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {
    @Autowired
    private ProductRepository prodRepo;

    @Autowired
    private OrderRepository orderRepo;


    public  Order createOrder(CreateOrderRequest orderRequest){
        Order order = new Order();
        order.setStatus("PENDING");
        double totalItemsAmount = 0;
        for(OrderItemDto item: orderRequest.getOrderItems()){
            OrderItem orderItem = new OrderItem();
            orderItem.setName(item.getName());
            orderItem.setPrice(item.getPrice());
            orderItem.setImage(item.getImage());
            orderItem.setQuantity(item.getQuantity());
            Product product = prodRepo.findById(item.getProductId()).orElseThrow(()-> new RuntimeException("Product not found"));
            orderItem.setProduct(product);
            totalItemsAmount += item.getPrice() * item.getQuantity();

            order.getOrderItems().add(orderItem);

        }
        order.setTotalItemsAmount(totalItemsAmount);
        double totalAmount = 0;
        double taxAmount = 10;
        totalAmount = totalItemsAmount + taxAmount;
        order.setTotalAmount(totalAmount);
        order.setTaxAmount(taxAmount);
        order.setReferenceId(UUID.randomUUID().toString());
       return orderRepo.save(order);
    }

}
