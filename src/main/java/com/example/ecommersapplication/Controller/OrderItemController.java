package com.example.ecommersapplication.Controller;


import com.example.ecommersapplication.entity.OrderItem;
import com.example.ecommersapplication.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("orderItem")
public class OrderItemController {

    @Autowired
    public OrderItemService orderItemService;

    @PostMapping
    public OrderItem createOrderItem(@RequestBody OrderItem orderItem){
        return orderItemService.saveOrderItem(orderItem);
    }
    @GetMapping("/{id}")
    public OrderItem getCreateOrderById(@PathVariable Long id) {
        return orderItemService.getOrderItemById(id);
    }

    @GetMapping
    public List<OrderItem>getAllOrderItem(){
        return orderItemService.getAllOrderItem();
    }

    @PutMapping("/{id}")
    public OrderItem updateOrderItemById(@PathVariable Long id, @RequestBody OrderItem orderItem){
        return orderItemService.updateOrderItem(id, orderItem);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        orderItemService.deleteOrderItem(id);
    }







}
