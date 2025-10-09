package com.mazlumabul.brokagefirmchallenge.repo;

import com.mazlumabul.brokagefirmchallenge.model.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    Optional<Customer> findByEmail(String email);

}
