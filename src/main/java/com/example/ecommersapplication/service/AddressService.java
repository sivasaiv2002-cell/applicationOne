package com.example.ecommersapplication.service;

import com.example.ecommersapplication.entity.Address;
import com.example.ecommersapplication.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    public Address saveAddress(Address address) {
        return addressRepository.save(address);
    }

    public Address getAddressById(Long id) {
        return addressRepository.findById(id).orElse(null);
    }

    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    public Address updateAddress(Long id, Address address) {
        Optional<Address> existingAddress = addressRepository.findById(id);
        if (existingAddress.isPresent()) {
            Address updateAddress = existingAddress.get();
            updateAddress.setStreet(address.getStreet());
            updateAddress.setCity(address.getCity());
            updateAddress.setState(address.getState());
            updateAddress.setZip(address.getZip());
            return addressRepository.save(updateAddress);
        } else {
            return null;
        }
    }

    public void deleteAddress(Long id) {
        addressRepository.deleteById(id);
    }
}
