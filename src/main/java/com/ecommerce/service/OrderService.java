package com.ecommerce.service;

import com.ecommerce.dto.Order.OrderCreateRequest;
import com.ecommerce.dto.Order.OrderResponse;
import com.ecommerce.dto.Order.OrderUpdateStatusRequest;
import com.ecommerce.entities.Orders;
import com.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderResponse createOrder(OrderCreateRequest req) {
        Orders order = new Orders();
        order.setUserId(req.getUserId());
        order.setProductId(req.getProductId());
        order.setStatus(req.getStatus());

        Orders saved = orderRepository.save(order);
        return toResponse(saved);
    }

    public OrderResponse getOrder(Long id) {
        Orders order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found: " + id));

        return toResponse(order);
    }

    public List<OrderResponse> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse updateStatus(Long id, OrderUpdateStatusRequest req) {
        Orders order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found: " + id));

        order.setStatus(req.getStatus());

        return toResponse(orderRepository.save(order));
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found: " + id);
        }
        orderRepository.deleteById(id);
    }

    private OrderResponse toResponse(Orders order) {
        OrderResponse res = new OrderResponse();
        res.setId(order.getId());
        res.setUserId(order.getUserId());
        res.setProductId(order.getProductId());
        res.setStatus(order.getStatus());
        return res;
    }
}