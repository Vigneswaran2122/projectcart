package com.project2.projectcart.service;

//import com.project2.projectcart.dto.ProductDto;
//import com.project2.projectcart.dto.ProductDto;
import com.project2.projectcart.entity.Product;
import com.project2.projectcart.repository.ProductRepository;
import com.project2.projectcart.spec.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Map<String, Object> getAllProducts(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepository.findAll(pageable);
///       List<ProductDto> products.stream().map(this::convertToDto).collect(Collectors.toList());
        Map<String, Object> response = new HashMap<>();
        response.put("products", products.getContent());
        response.put("totalProducts", products.getTotalElements());
        response.put("totalPages", products.getTotalPages());
        response.put("currentPage", products.getNumber());

        return response;
    }
//    public ProductDto convertToDto(Product product){
//        ProductDto dto = new ProductDto();
//        dto.setId(product.getId());
//        dto.setName(product.getName());
//        dto.setDescription(product.getDescription());
//        dto.setRatings(product.getRatings());
//        dto.setCategory(product.getCategory());
//        dto.setSeller(product.getSeller());
//        dto.setStock(product.getStock());
//        dto.setNumOfReviews(product.getNumOfReviews());
//
//        dto.setReviews(product.getNumOfReviews());
//        return dto;

    //}
    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not fount with the id "+id));
    }
    public  List<Product> searchProducts(String category, Double minPrice, Double maxPrice, String Keyword){
        Specification<Product> spec = Specification.where(ProductSpecification.hasCategory(category)).and(ProductSpecification.PriceBetween(minPrice, maxPrice))
                .and(ProductSpecification.hasNameorDescriptionLike(Keyword));


        return productRepository.findAll(spec);
    }
}