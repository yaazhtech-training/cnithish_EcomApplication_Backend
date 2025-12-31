package com.ecom.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.model.AppUser;
import com.ecom.model.Cart;
import com.ecom.repo.AppUserRepo;

@Service
public class AppUserService {

	@Autowired
	private AppUserRepo userRepo;
	
	public AppUser saveUser(AppUser user) {
		
		AppUser appUser = userRepo.findByEmail(user.getEmail());
		
		if(appUser != null) {
			
			throw new RuntimeException("User already exists!");
		}
		
		Cart cart = new Cart();
		
		cart.setItems(new ArrayList<>());
		
		user.setCart(cart);
		
		cart.setUser(user);
		
		return userRepo.save(user);
	}
	
	public AppUser getUser(String email) {
		
		return userRepo.findByEmail(email);
	}
}
