package com.example.ecommersapplication.repository;

import com.example.ecommersapplication.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
