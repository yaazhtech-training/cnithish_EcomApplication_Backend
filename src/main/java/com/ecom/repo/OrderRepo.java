package com.ecom.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecom.enums.OrderStatus;
import com.ecom.model.AppUser;
import com.ecom.model.Order;

public interface OrderRepo extends JpaRepository<Order, Long>{

	Optional<Order> findByIdAndUser(long id, AppUser user);
	
	List<Order> findByUserAndStatus(AppUser user, OrderStatus status);
	
}
