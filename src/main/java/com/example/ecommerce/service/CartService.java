package com.example.ecommerce.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce.dto.CartResponse;
import com.example.ecommerce.entity.CartItem;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.CartitemRepository;
import com.example.ecommerce.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {

    private final CartitemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(
            CartitemRepository cartItemRepository,
            ProductRepository productRepository) {

        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public CartItem addToCart(Long userId, Long productId) {

        var existingItem =
                cartItemRepository.findByUserIdAndProductId(userId, productId);

        if (existingItem.isPresent()) {

            CartItem item = existingItem.get();

            item.setQuantity(item.getQuantity() + 1);

            return cartItemRepository.save(item);

        } else {

            CartItem item = new CartItem();

            item.setUserId(userId);
            item.setProductId(productId);
            item.setQuantity(1);

            return cartItemRepository.save(item);
        }
    }


    public List<CartResponse> getCart(Long userId) {

        List<CartItem> cartItems =
                cartItemRepository.findByUserId(userId);

        List<CartResponse> response = new ArrayList<>();

        for (CartItem item : cartItems) {

            Product product =
                    productRepository.findById(item.getProductId())
                    .orElse(null);

            if (product != null) {

                CartResponse cartResponse = new CartResponse();

                cartResponse.setCartItemId(item.getId());
                cartResponse.setProductId(product.getId());
                cartResponse.setTitle(product.getTitle());
                cartResponse.setDescription(product.getDescription());
                cartResponse.setPrice(product.getPrice());
                cartResponse.setCategory(product.getCategory());
                cartResponse.setImage(product.getImage());
                cartResponse.setQuantity(item.getQuantity());

                response.add(cartResponse);
            }
        }

        return response;
    }


    public CartItem updateQuantity(Long id, int quantity) {

        CartItem item = cartItemRepository.findById(id)
                .orElse(null);

        if (item != null) {

            item.setQuantity(quantity);

            return cartItemRepository.save(item);
        }

        return null;
    }


    public void removeFromCart(Long id) {

        cartItemRepository.deleteById(id);
    }
    
    
    @Transactional
    public void clearCart(Long userId) {

        cartItemRepository.deleteByUserId(userId);
    }
}