package com.ecom.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.model.Product;
import com.ecom.repo.ProductRepo;

@Service
public class ProductService {

	@Autowired
	private ProductRepo productRepo;
	
	public Product saveProduct(Product pro) {
		
		return productRepo.save(pro);
	}
	
	public List<Product> getProducts() {
		
		return productRepo.findAll();
	}
}
