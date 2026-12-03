package com.example.ecommerce.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.repository.ProductRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public DataLoader(ProductRepository productRepository,
                      UserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {

        // Users
        if (userRepository.count() == 0) {

            User user1 = new User();
            user1.setName("divya");
            user1.setEmail("divs@gmail.com");
            user1.setPassword("123456");

            userRepository.save(user1);

            User user2 = new User();
            user2.setName("John");
            user2.setEmail("john@gmail.com");
            user2.setPassword("123123");

            userRepository.save(user2);

            System.out.println("Users inserted successfully!");
        }

        // Products
        if (productRepository.count() == 0) {

            // Keep your existing 12 product insertion code here.

        }
    }
}