package com.project2.projectcart.seed;
import com.project2.projectcart.entity.Product;
import com.project2.projectcart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception{
        if(productRepository.count() == 0){
            List<Product> demoProducts = List.of(
                    new Product(null, "Canon EOS 1500D", 549.99, "Camera", "Electronics", 4.4, "Amazon", 7, List.of("/products/Canon.png")),
                    new Product(null, "Nikon D5600", 699.99, "Camera", "Electronics", 4.5, "Flipkart", 6, List.of("/products/Nikon.jpg")),
                    new Product(null, "Sony Alpha A6400", 899.00, "Camera", "Electronics", 4.6, "Amazon", 5, List.of("/products/Sony.jpg")),
                    new Product(null, "GoPro HERO12 Black", 399.99, "Action Camera", "Electronics", 4.4, "BestBuy", 10, List.of("/products/Gopro.jpg")),
                    new Product(null, "Fujifilm X-T4", 1199.50, "Mirrorless Camera", "Electronics", 4.7, "Amazon", 4, List.of("/products/Nikon.jpg")),
                    new Product(null, "Panasonic Lumix GH5", 1099.99, "Mirrorless Camera", "Electronics", 4.5, "B&H", 3, List.of("/products/Nikon.jpg")),
                    new Product(null, "Samsung", 30199.99, "Smart Phone", "Phone", 4.1, "B&H", 10, List.of("/products/Sony.jpg"))
            );
            productRepository.saveAll(demoProducts);
            System.out.println("Seeded Demo Project");
        }else{
            System.out.println("Product already exsist skipping Seed");
        }


    }
}
