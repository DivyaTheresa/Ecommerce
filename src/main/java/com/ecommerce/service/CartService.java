package com.ecommerce.service;

import com.ecommerce.dto.Cart.AddToCartRequest;
import com.ecommerce.dto.Cart.CartResponse;
import com.ecommerce.dto.Cart.UpdateCartItemRequest;
import com.ecommerce.entities.Cart;
import com.ecommerce.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;

    public CartResponse addToCart(AddToCartRequest req) {
        Cart cart = cartRepository.findByUserIdAndProductId(req.getUserId(), req.getProductId())
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + req.getQuantity());
                    return existing;
                })
                .orElseGet(() -> {
                    Cart c = new Cart();
                    c.setUserId(req.getUserId());
                    c.setProductId(req.getProductId());
                    c.setQuantity(req.getQuantity());
                    return c;
                });

        Cart saved = cartRepository.save(cart);
        return toResponse(saved);
    }

    public List<CartResponse> getCartByUser(Long userId) {
        return cartRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public CartResponse updateQuantity(UpdateCartItemRequest req) {
        Cart cart = cartRepository.findById(req.getCartItemId())
                .orElseThrow(() -> new RuntimeException("Cart item not found: " + req.getCartItemId()));
        cart.setQuantity(req.getQuantity());
        Cart saved = cartRepository.save(cart);
        return toResponse(saved);
    }

    public void removeItem(Long cartItemId) {
        if (!cartRepository.existsById(cartItemId)) {
            throw new RuntimeException("Cart item not found: " + cartItemId);
        }
        cartRepository.deleteById(cartItemId);
    }

    public void clearCart(Long userId) {
        List<Cart> items = cartRepository.findByUserId(userId);
        if (!items.isEmpty()) {
            cartRepository.deleteAll(items);
        }
    }

    private CartResponse toResponse(Cart c) {
        CartResponse res = new CartResponse();
        res.setId(c.getId());
        res.setUserId(c.getUserId());
        res.setProductId(c.getProductId());
        res.setQuantity(c.getQuantity());
        return res;
    }
}
