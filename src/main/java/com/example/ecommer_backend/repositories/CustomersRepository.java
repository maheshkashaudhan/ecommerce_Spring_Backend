package com.example.ecommer_backend.repositories;

import com.example.ecommer_backend.models.Customers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomersRepository extends JpaRepository<Customers , Long> {
}
