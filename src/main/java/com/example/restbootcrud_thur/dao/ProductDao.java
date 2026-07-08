package com.example.restbootcrud_thur.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.restbootcrud_thur.entity.Product;
import com.example.restbootcrud_thur.repository.ProductRepository;
@Repository
public class ProductDao {
	@Autowired
		private ProductRepository productRepository;
		public String insertProduct(Product product) {
			productRepository.save(product);
			return "product inserted successfully";
			
		}

	}


