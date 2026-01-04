package com.example.ecommersapplication.Controller;

import com.example.ecommersapplication.entity.Address;
import com.example.ecommersapplication.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class    AddressController {

    @Autowired
    public AddressService addressService;

    @PostMapping
    public Address createAddress(@RequestBody Address address){
        return addressService.saveAddress(address);
    }

    @GetMapping("/{id}")
    public Address getAddressById(@PathVariable Long id){
        return addressService.getAddressById(id);
    }

    @GetMapping
    public List<Address>getAllAddress(){
        return addressService.getAllAddresses();
    }
    @PutMapping("/{id}")
    public Address updateAddress(@PathVariable Long id, @RequestBody Address address){
        return addressService.updateAddress(id, address);
    }
    @DeleteMapping("/{id}")
    public void deleteAddress(@PathVariable Long id){
        addressService.deleteAddress(id);
    }









}
