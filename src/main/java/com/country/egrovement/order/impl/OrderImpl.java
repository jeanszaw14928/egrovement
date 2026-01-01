package com.country.egrovement.order.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.exceptions.OrderNotFoundException;
import com.country.egrovement.order.model.Order;
import com.country.egrovement.order.repo.OrderRepo;
import com.country.egrovement.order.service.OrderService;
import com.country.egrovement.orderItem.model.OrderItem;
import com.country.egrovement.orderItem.repo.OrderItemRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderImpl implements OrderService{
	
	private final OrderRepo orderRepo;
	// OrderItme
	private final OrderItemRepo orderItemRepo;
	@Override
	public void add(Order order) {
		orderRepo.save(order);
	}

	@Override
	public Order get(Long id) {
		return orderRepo.findById(id).orElseThrow(() -> new OrderNotFoundException("No Order with that id!"));
	}

	@Override
	public List<Order> all() {
		// To find all orders by requested user id
		return orderRepo.findAll();
	}

	@Override
	public OrderItem addItem(OrderItem item) {
		return orderItemRepo.save(item);
	}

}
