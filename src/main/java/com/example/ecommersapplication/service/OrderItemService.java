package com.example.ecommersapplication.service;

import com.example.ecommersapplication.entity.OrderItem;
import com.example.ecommersapplication.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    public OrderItem saveOrderItem(OrderItem orderItem) {
        return orderItemRepository.save(orderItem);
    }

    public OrderItem getOrderItemById(Long id) {
        return orderItemRepository.findById(id).orElse(null);
    }

    public List<OrderItem> getAllOrderItem() {
        return orderItemRepository.findAll();
    }

    public OrderItem updateOrderItem(Long id, OrderItem orderItem) {
        Optional<OrderItem> existingOrderItem = orderItemRepository.findById(id);
        if (existingOrderItem.isPresent()) {
            OrderItem updateOrderItem = existingOrderItem.get();
            updateOrderItem.setQuantity(orderItem.getQuantity());
            updateOrderItem.setUnitPrice(orderItem.getUnitPrice());
            return orderItemRepository.save(updateOrderItem);
        } else {
            return null;
        }
    }

    public void deleteOrderItem(Long id) {
        orderItemRepository.deleteById(id);
    }
}
