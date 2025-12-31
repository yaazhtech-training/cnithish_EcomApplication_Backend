package com.ecom.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ecom.dto.AddToCart;
import com.ecom.dto.RemoveProduct;
import com.ecom.model.AppUser;
import com.ecom.model.Cart;
import com.ecom.model.CartItem;
import com.ecom.model.Product;
import com.ecom.repo.AppUserRepo;
import com.ecom.repo.CartRepo;
import com.ecom.repo.ProductRepo;

import jakarta.transaction.Transactional;

@Repository
@Transactional
public class CartService {
	
	@Autowired
	private CartRepo cartRepo;
	
	@Autowired
	private AppUserRepo userRepo;
	
	@Autowired
	private ProductRepo proRepo;
	
	public Cart viewCart(String email) {
		
		AppUser user = userRepo.findByEmail(email);
		
		return user.getCart();
	}
	
	public Cart removeProduct(RemoveProduct rp) {
		
		AppUser user = userRepo.findByEmail(rp.getEmail());
		
		Cart cart = cartRepo.findByUserId(user.getId());
		
		cart.getItems().removeIf(item -> item.getProduct().getId() == rp.getProductId());
		
		return cartRepo.save(cart);
	}
	
	public Cart addProductToCart(AddToCart atc) {
		
		AppUser user = userRepo.findByEmail(atc.getEmail());
		
		Cart cart = cartRepo.findByUserId(user.getId());
		
		Product pro = proRepo.findById(atc.getProductId()).orElseThrow(() -> new RuntimeException("Product not found!"));
		
		for(CartItem item : cart.getItems()) {
			
			if(item.getProduct().getId() == atc.getProductId()) {
				
				item.setQuantity(item.getQuantity() + atc.getQuantity());
				
				return cartRepo.save(cart);
			}
		}
		
		CartItem item = new CartItem();
		
		item.setCart(cart);
		item.setProduct(pro);
		item.setQuantity(atc.getQuantity());
		
		cart.getItems().add(item);
		
		return cartRepo.save(cart);
	}
}
