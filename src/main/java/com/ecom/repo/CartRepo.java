package com.ecom.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.model.Cart;

@Repository
public interface CartRepo extends JpaRepository<Cart, Long> {

	Cart findByUserId(long id);
}
