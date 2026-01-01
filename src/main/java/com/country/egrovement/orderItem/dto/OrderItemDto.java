package com.country.egrovement.orderItem.dto;

import org.springframework.beans.factory.annotation.Autowired;

import com.country.egrovement.order.service.OrderService;
import com.country.egrovement.orderItem.model.OrderItem;
import com.country.egrovement.product.model.Product;
import com.country.egrovement.product.service.ProductService;

import lombok.Data;

@Data
public class OrderItemDto {

	@Autowired
	private final ProductService productService;
	@Autowired
	private final OrderService orderService;
	
	private Long id;
	private int count;
	
	public Product getProduct() {
		return productService.get(id);
	}
	
	public OrderItem getOrderItem() {
		OrderItem orderItem = new OrderItem();
		orderItem.setCount(count);
		orderItem.setPrice(getProduct().getPrice());
		orderItem.setProduct(getProduct());
		
		return orderService.addItem(orderItem);
	}
	
}
