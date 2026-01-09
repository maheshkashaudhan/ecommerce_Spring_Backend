package com.example.ecommer_backend.controllers;

import com.example.ecommer_backend.models.Customers;
import com.example.ecommer_backend.repositories.CustomersRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api")
public class CustomersController {
    private CustomersRepository customersRepository;
    public CustomersController(CustomersRepository customersRepository)
    {
        this.customersRepository = customersRepository;
    }

    @PostMapping("/customers")
    public Customers save(@RequestBody Customers data)
    {
        return customersRepository.save(data);
    }

    @GetMapping("/customers")
    public List<Customers> getall()
    {
        return customersRepository.findAll();
    }

    @PutMapping("/customers")
    public  Customers update(@RequestBody Customers data)
    {
        return customersRepository.save(data);
    }

    @DeleteMapping("/customers/{id}")
    public String delete(@PathVariable Long id)
    {
        customersRepository.deleteById(id);
        return "Data Deleted";
    }
}
