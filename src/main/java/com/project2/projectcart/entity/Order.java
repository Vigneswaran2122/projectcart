package com.project2.projectcart.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<OrderItem> orderItems = new ArrayList<OrderItem>();

    private Double totalItemsAmount;
    private Double taxAmount;
    private Double totalAmount;
    private String status;
    private String referenceId;

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;

        if (orderItems != null) {
            for (OrderItem item : orderItems) {
                item.setOrder(this);
            }
        }
    }



    public Double getTaxAmount() { return taxAmount; }

    public void setTaxAmount(Double taxAmount) { this.taxAmount = taxAmount; }

    public Double getTotalAmount() { return totalAmount; }

    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
    public String getReferenceId() { return referenceId; }
    public void setReferenceId(String orderNo) { this.referenceId = orderNo; }

    public List<OrderItem> getOrderItems() { return orderItems; }
   // public void setOrderItems(List<OrderItem> orderItems) { this.orderItems = orderItems; }
    public Double getTotalItemsAmount() { return totalItemsAmount; }
    public void setTotalItemsAmount(Double totalItemsAmount) { this.totalItemsAmount = totalItemsAmount; }
}