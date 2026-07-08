package com.example.restbootcrud_thur.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restbootcrud_thur.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
