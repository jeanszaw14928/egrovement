package com.country.egrovement.order.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.order.model.Order;
import com.country.egrovement.orderItem.model.OrderItem;

@Service
public interface OrderService {

	// order add
	void add(Order order);
	// order find by id
	Order get(Long id);
	// order all
	List<Order>all();
	// orderitem
	OrderItem addItem(OrderItem item);
}
