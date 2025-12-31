package com.ecom.ctrl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.model.AppUser;
import com.ecom.service.AppUserService;

@RestController
@CrossOrigin
public class AppUserCtrl {

	@Autowired
	private AppUserService userService;
	
	@PostMapping("/save-user")
	public AppUser saveUser(@RequestBody AppUser user) {
		
		return userService.saveUser(user);
	}
	
	@PostMapping("/get-user/{email}")
	public AppUser getUser(@PathVariable String email) {
		
		return userService.getUser(email);
	}
}
