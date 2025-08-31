package com.yash.service;


import com.yash.exception.ProductException;
import com.yash.model.Cart;
import com.yash.model.User;
import com.yash.request.AddItemRequest;

public interface CartService {

	public Cart createCart(User user);
	
	public String addCartItem(Long userId, AddItemRequest req) throws ProductException;

	public Cart findUserCart(Long userId);
}