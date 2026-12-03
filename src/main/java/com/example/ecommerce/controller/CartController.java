package com.example.ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.dto.CartResponse;
import com.example.ecommerce.entity.CartItem;
import com.example.ecommerce.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Add product to cart
    @PostMapping
    public CartItem addToCart(@RequestBody CartItem cartItem) {

        return cartService.addToCart(
                cartItem.getUserId(),
                cartItem.getProductId()
        );
    }

    // Get user's cart
    @GetMapping("/user/{userId}")
 
    public List<CartResponse> getCart(@PathVariable Long userId) {
        return cartService.getCart(userId);
    }

    // Update quantity
    @PutMapping("/{id}")
    public CartItem updateQuantity(
            @PathVariable Long id,
            @RequestBody CartItem cartItem) {

        return cartService.updateQuantity(
                id,
                cartItem.getQuantity()
        );
    }

    // Remove item
    @DeleteMapping("/{id}")
    public String removeFromCart(@PathVariable Long id) {

        cartService.removeFromCart(id);

        return "Item removed from cart";
    }
    
    
    @DeleteMapping("/user/{userId}")
    public String clearCart(@PathVariable Long userId) {

        cartService.clearCart(userId);

        return "Cart cleared";
    }
    
}