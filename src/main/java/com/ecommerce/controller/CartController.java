package com.ecommerce.controller;

import com.ecommerce.dto.Cart.AddToCartRequest;
import com.ecommerce.dto.Cart.CartResponse;
import com.ecommerce.dto.Cart.UpdateCartItemRequest;
import com.ecommerce.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartResponse> addToCart(@Valid @RequestBody AddToCartRequest request) {
        CartResponse response = cartService.addToCart(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartResponse>> getCartByUser(@PathVariable Long userId) {
        List<CartResponse> items = cartService.getCartByUser(userId);
        return ResponseEntity.ok(items);
    }

    @PutMapping("/quantity")
    public ResponseEntity<CartResponse> updateQuantity(@Valid @RequestBody UpdateCartItemRequest request) {
        CartResponse updated = cartService.updateQuantity(request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<Void> removeItem(@PathVariable Long cartItemId) {
        cartService.removeItem(cartItemId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}