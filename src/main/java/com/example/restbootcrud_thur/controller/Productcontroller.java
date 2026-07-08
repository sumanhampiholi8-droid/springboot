package com.example.restbootcrud_thur.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.restbootcrud_thur.dao.ProductDao;
import com.example.restbootcrud_thur.entity.Product;

@RestController
//@Controller,@ResponseBody

@RequestMapping("/products")
public class Productcontroller {
	@Autowired
	private ProductDao productDao;

//localhost:8081/products,methodtype=Post
//	@PostMapping
//	public Product insertProduct(@RequestBody Product product) {
//		System.out.println(product);
//		return product;
	@PostMapping
	public String insertProduct(@RequestBody Product product) {
		productDao.insertProduct(product);
		return "data inserted successfully";
		
	

	
		
	}
	//localhost:8081/products/id,methodtype=Delete
	@DeleteMapping("/id")
	public void removeProductById() {
		
	}
	//localhost:8081/products,methodtype=Delete
	@DeleteMapping
	public void removeAllProduct() {
		
	}
//localhost:8081/products/id,methodtype=Get
	@GetMapping("/id")
	public void viewProductById() {
		
	}
	@PutMapping
	public void editProduct() {
		
	}
	

	
}
