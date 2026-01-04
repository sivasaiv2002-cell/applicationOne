package com.example.ecommersapplication.Controller;


import com.example.ecommersapplication.entity.CustomerOrder;
import com.example.ecommersapplication.service.CustomerOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("customerOrder")
public class CustomerOrderController {

    @Autowired
    public CustomerOrderService customerOrderService;

    @PostMapping
    public CustomerOrder customerOrder(@RequestBody CustomerOrder customerOrder){
        return customerOrderService.saveCustomerOrder(customerOrder);
    }
    @GetMapping("/{id}")
    public CustomerOrder customerOrderById(@PathVariable Long id){
        return customerOrderService.getCustomerOrderById(id);
    }
    @GetMapping
    public List<CustomerOrder> getCustomerOrder(){
        return customerOrderService.getAllCustomerOrder();
    }

    @PutMapping("/{id}")
    public CustomerOrder updateCustomerOrderById(@PathVariable Long id, @RequestBody CustomerOrder customerOrder){
        return customerOrderService.updateCustomer(id,customerOrder);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomerOrderById(@PathVariable Long id){
        customerOrderService.deleteCustomerOrder(id);
    }



}
