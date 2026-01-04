package com.example.ecommersapplication.service;

import com.example.ecommersapplication.entity.CustomerOrder;
import com.example.ecommersapplication.repository.CustomerOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerOrderService {

    @Autowired
    private CustomerOrderRepository customerOrderRepository;

    public CustomerOrder saveCustomerOrder(CustomerOrder customerOrder){
        return customerOrderRepository.save(customerOrder);
    }

    public List<CustomerOrder>  getAllCustomerOrder(){
        return customerOrderRepository.findAll();
    }

    public CustomerOrder getCustomerOrderById(Long Id){
        return customerOrderRepository.findById(Id).orElse(null);
    }
    public CustomerOrder updateCustomer(Long id, CustomerOrder customerOrder){
        Optional<CustomerOrder> existingCustomerOrder = customerOrderRepository.findById(id);
        if (existingCustomerOrder.isPresent()){
            CustomerOrder updateCustomerOrder = existingCustomerOrder.get();
            updateCustomerOrder.setOrderDate(customerOrder.getOrderDate());
            updateCustomerOrder.setStatus(customerOrder.getStatus());
            return customerOrderRepository.save(updateCustomerOrder);
        }
        else{
            return null;
        }
    }
    public void deleteCustomerOrder(Long id){
        customerOrderRepository.deleteById(id);
    }



}
