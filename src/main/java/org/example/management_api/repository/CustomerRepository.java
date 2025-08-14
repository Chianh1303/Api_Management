package org.example.management_api.repository;


import org.example.management_api.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByFullName(String fullName);
    List<Customer> findByEmail(String email);
}

