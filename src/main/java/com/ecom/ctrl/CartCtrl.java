package com.ecom.ctrl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.dto.AddToCart;
import com.ecom.dto.RemoveProduct;
import com.ecom.model.Cart;
import com.ecom.service.CartService;

@RestController
@CrossOrigin
public class CartCtrl {

	@Autowired
	private CartService cartService;
	
	@GetMapping("/get-cart/{email}")
	public Cart viewCart(@PathVariable String email) {
		
		return cartService.viewCart(email);
	}
	
	@PutMapping("/add-product")
	public Cart addProduct(@RequestBody AddToCart atc) {
		
		return cartService.addProductToCart(atc);
	}
	
	@PutMapping("/remove-product")
	public Cart removeProduct(@RequestBody RemoveProduct rp) {
		
		return cartService.removeProduct(rp);
	}
}
