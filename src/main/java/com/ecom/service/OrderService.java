package com.ecom.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.dto.CancelOrder;
import com.ecom.enums.OrderStatus;
import com.ecom.model.AppUser;
import com.ecom.model.Cart;
import com.ecom.model.CartItem;
import com.ecom.model.Order;
import com.ecom.model.OrderItems;
import com.ecom.repo.AppUserRepo;
import com.ecom.repo.CartRepo;
import com.ecom.repo.OrderRepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class OrderService {

	@Autowired
	private OrderRepo orderRepo;

	@Autowired
	private AppUserRepo userRepo;

	@Autowired
	private CartRepo cartRepo;

	public List<Order> viewActive(String email) {

		AppUser user = userRepo.findByEmail(email);

		return orderRepo.findByUserAndStatus(user, OrderStatus.ORDERED);
	}

	public List<Order> viewCancelled(String email) {

		AppUser user = userRepo.findByEmail(email);

		return orderRepo.findByUserAndStatus(user, OrderStatus.CANCELLED);
	}

	public List<Order> viewOrders(String email) {

		AppUser user = userRepo.findByEmail(email);

		return user.getOrders();
	}

	public Order cancelOrder(CancelOrder co) {

		AppUser user = userRepo.findByEmail(co.getEmail());

		Order order = orderRepo.findByIdAndUser(co.getOrderId(), user)
				.orElseThrow(() -> new RuntimeException("Order not found"));

		if (order.getStatus() == OrderStatus.SHIPPED || order.getStatus() == OrderStatus.DELIVERED) {

			throw new RuntimeException("Order cannot be cancelled now!");

		}

		order.setStatus(OrderStatus.CANCELLED);

		return order;
	}

	public Order placeOrder(String email) {

		AppUser user = userRepo.findByEmail(email);

		Cart cart = cartRepo.findByUserId(user.getId());

		if (cart.getItems().isEmpty()) {

			throw new RuntimeException("Cart is empty!");
		}

		Order order = new Order();

		order.setUser(user);

		order.setStatus(OrderStatus.ORDERED);

		order.setOrderDate(LocalDateTime.now());

		double total = 0;

		List<OrderItems> orderItems = new ArrayList<>();

		for (CartItem item : cart.getItems()) {

			OrderItems orderItem = new OrderItems();
			orderItem.setOrder(order);
			orderItem.setProductId(item.getProduct().getId());
			orderItem.setProductName(item.getProduct().getName());
			orderItem.setPrice(item.getProduct().getPrice());
			orderItem.setQuantity(item.getQuantity());

			total += item.getProduct().getPrice() * item.getQuantity();

			orderItems.add(orderItem);
		}

		order.setItems(orderItems);

		order.setTotalAmount(total);

		cart.getItems().clear();

		return orderRepo.save(order);
	}
}
