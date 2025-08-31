package com.yash.service;

import java.util.List;

import com.yash.exception.OrderException;
import com.yash.model.Address;
import com.yash.model.Order;
import com.yash.model.User;

public interface OrderService {

	public Order findOrderById(Long orderId) throws OrderException;
	
	public List<Order> usersOrderHistory(Long orderId);
	
	public Order placedOrder(Long orderId) throws OrderException;
	
	public Order confirmOrder(Long orderId) throws OrderException;
	
	public Order shippedOrder(Long orderId) throws OrderException;
	
	public Order deliveredOrder(Long orderId) throws OrderException;
	
	public Order canceledOrder(Long orderId) throws OrderException;
	
	public List<Order> getAllOrders();
	
	public void deleteOrder(Long orderId) throws OrderException;

	public Order createOrder(User user, Address shippingAddress) throws OrderException;
	
}