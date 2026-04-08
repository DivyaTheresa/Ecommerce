package com.ecommerce.service;

import com.ecommerce.dto.Order_Item.OrderItemCreateRequest;
import com.ecommerce.dto.Order_Item.OrderItemResponse;
import com.ecommerce.dto.Order_Item.OrderItemUpdateRequest;
import com.ecommerce.entities.OrderItem;
import com.ecommerce.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemResponse createItem(OrderItemCreateRequest req) {
        OrderItem item = new OrderItem();
        item.setOrderId(req.getOrderId());
        item.setProductId(req.getProductId());
        item.setQuantity(req.getQuantity());

        OrderItem saved = orderItemRepository.save(item);
        return toResponse(saved);
    }

    public OrderItemResponse getItem(Long id) {
        OrderItem item = orderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order item not found: " + id));

        return toResponse(item);
    }

    public List<OrderItemResponse> getItemsByOrder(Long orderId) {
        return orderItemRepository.findByOrderId(orderId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public OrderItemResponse updateQuantity(OrderItemUpdateRequest req) {
        OrderItem item = orderItemRepository.findById(req.getId())
                .orElseThrow(() -> new RuntimeException("Order item not found: " + req.getId()));

        item.setQuantity(req.getQuantity());

        OrderItem saved = orderItemRepository.save(item);
        return toResponse(saved);
    }

    public void deleteItem(Long id) {
        if (!orderItemRepository.existsById(id)) {
            throw new RuntimeException("Order item not found: " + id);
        }
        orderItemRepository.deleteById(id);
    }

    private OrderItemResponse toResponse(OrderItem item) {
        OrderItemResponse res = new OrderItemResponse();
        res.setId(item.getId());
        res.setOrderId(item.getOrderId());
        res.setProductId(item.getProductId());
        res.setQuantity(item.getQuantity());
        return res;
    }
}