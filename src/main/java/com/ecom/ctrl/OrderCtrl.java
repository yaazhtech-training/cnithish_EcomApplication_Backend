package com.ecom.ctrl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.dto.CancelOrder;
import com.ecom.model.Order;
import com.ecom.service.OrderService;

@RestController
@CrossOrigin
public class OrderCtrl {

	@Autowired
	private OrderService orderService;
	
	@GetMapping("/cancelled/{email}")
	public List<Order> cancelledOrders(@PathVariable String email) {
		
		return orderService.viewCancelled(email);
	}
	
	@GetMapping("/active/{email}")
	public List<Order> activeOrders(@PathVariable String email) {
		
		return orderService.viewActive(email);
	}
	
	@GetMapping("/get-orders/{email}")
	public List<Order> getOrders(@PathVariable String email) {
		
		return orderService.viewOrders(email);
	}
	
	@PutMapping("/cancel-order")
	public Order cancelOrder(@RequestBody CancelOrder rp) {
		
		return orderService.cancelOrder(rp);
	}
	
	@PutMapping("/place-order")
	public Order placeOrder(@RequestBody Map<String, String> body) {
		
		return orderService.placeOrder(body.get("email"));
	}
}
