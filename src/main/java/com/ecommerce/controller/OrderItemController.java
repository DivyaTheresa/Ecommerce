package com.ecommerce.controller;

import com.ecommerce.dto.Order_Item.OrderItemCreateRequest;
import com.ecommerce.dto.Order_Item.OrderItemResponse;
import com.ecommerce.dto.Order_Item.OrderItemUpdateRequest;
import com.ecommerce.service.OrderItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/order-items")
public class OrderItemController {

    private final OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<OrderItemResponse> createItem(@Valid @RequestBody OrderItemCreateRequest request) {
        OrderItemResponse response = orderItemService.createItem(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItemResponse> getItem(@PathVariable Long id) {
        OrderItemResponse response = orderItemService.getItem(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItemResponse>> getItemsByOrder(@PathVariable Long orderId) {
        List<OrderItemResponse> items = orderItemService.getItemsByOrder(orderId);
        return ResponseEntity.ok(items);
    }

    @PutMapping
    public ResponseEntity<OrderItemResponse> updateQuantity(@Valid @RequestBody OrderItemUpdateRequest request) {
        OrderItemResponse updated = orderItemService.updateQuantity(request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        orderItemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}
