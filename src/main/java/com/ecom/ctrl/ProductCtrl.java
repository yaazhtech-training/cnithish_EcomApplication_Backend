package com.ecom.ctrl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.model.Product;
import com.ecom.service.ProductService;

@RestController
@CrossOrigin
public class ProductCtrl {

	@Autowired
	private ProductService proService;
	
	@PostMapping("/save-product")
	public Product saveProduct(@RequestBody Product pro) {
		
		return proService.saveProduct(pro);
	}
	
	@GetMapping("/view-products")
	public List<Product> getProducts() {
		
		return proService.getProducts();
	} 
}
