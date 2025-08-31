package com.yash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yash.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}