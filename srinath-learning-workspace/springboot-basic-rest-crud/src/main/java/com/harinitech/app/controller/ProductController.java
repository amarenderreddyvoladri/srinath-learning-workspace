package com.harinitech.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.harinitech.app.entity.Product;
import com.harinitech.app.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductService service;

	@GetMapping
	ResponseEntity<List<Product>> getAllProducts() {

		List<Product> list = service.getAllProducts();

		return new ResponseEntity<List<Product>>(list, HttpStatus.OK);
	}

	@PostMapping
	ResponseEntity<Product> addProduct(@RequestBody Product product) {

		Product p = service.saveProduct(product);
		
		System.out.println("New Product is saved into DB from Product Controller layer");

		return new ResponseEntity<Product>(p, HttpStatus.CREATED);
	}

}
