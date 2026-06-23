package com.harinitech.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harinitech.app.entity.Product;
import com.harinitech.app.repo.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;

//	 all internal logic of the application will be here... like business logic, validation logic, etc...

	public List<Product> getAllProducts() {

		return repo.findAll();
	}

	public Product getProductById(Long id) {
		return repo.findById(id).orElse(null);
	}

	public Product saveProduct(Product product) {

		System.out.println("New Product is saved into DB from Product Service layer");

		return repo.save(product);
	}

	public void deleteProduct(Long id) {

		System.out.println("Product is deleted from DB from Product Service layer");

		repo.deleteById(id);
	}

	public Product updateProduct(Product product) {

		System.out.println("Product is updated into DB from Product Service layer");

		return repo.save(product);
	}

}
