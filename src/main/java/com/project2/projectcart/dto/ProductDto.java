//package com.project2.projectcart.dto;
//
//import com.project2.projectcart.entity.ProductImage;
//import com.project2.projectcart.entity.ProductReview;
//import jakarta.persistence.*;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import jakarta.validation.constraints.PositiveOrZero;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//public class ProductDto {
//
//
//    private Long id;
//
//
//    private String name;
//
//    private Double price;
//
//
//    private String description;
//
//    public String getCategory() {
//        return category;
//    }
//
//    public void setCategory(String category) {
//        this.category = category;
//    }
//
//    private  String category;
//
//    private Double ratings = 0.0;
//
//
//    private String seller;
//
//
//    private Integer stock;
//
//    private Integer numOfReviews = 0;
//    private Integer Reviews = 0;
//
//
//    private List<ProductImage> images;
//
//
//    private List<ProductReview> reviews;
//
//
//
//
//    public ProductDto() {
//        super();
//    }
//
//    public ProductDto(Long id, String name, Double price, String description, String category,
//                   Double ratings, String seller, Integer stock) {
//        this.id = id;
//        this.name = name;
//        this.price = price;
//        this.description = description;
//        this.category = category;
//        this.ratings = ratings;
//        this.seller = seller;
//        this.stock = stock;
//
//
//
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public double getPrice() {
//        return price;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public Double getRatings() {
//        return ratings;
//    }
//
//    public String getSeller() {
//        return seller;
//    }
//
//    public Integer getStock() {
//        return stock;
//    }
//
//    public Integer getNumOfReviews() {
//        return numOfReviews;
//    }
//
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setPrice(double price) {
//        this.price = price;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public void setRatings(Double ratings) {
//        this.ratings = ratings;
//    }
//
//    public void setSeller(String seller) {
//        this.seller = seller;
//    }
//
//    public void setStock(Integer stock) {
//        this.stock = stock;
//    }
//
//    public void setNumOfReviews(Integer numOfReviews) {
//        this.numOfReviews = numOfReviews;
//    }
//
//
//}
//
