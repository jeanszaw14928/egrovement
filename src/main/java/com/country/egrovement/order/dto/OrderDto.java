package com.country.egrovement.order.dto;

import java.util.ArrayList;
import java.util.List;

import com.country.egrovement.orderItem.dto.OrderItemDto;
import com.country.egrovement.orderItem.model.OrderItem;

import lombok.Data;

@Data
public class OrderDto {

	private List<OrderItemDto> items;
	private double total;
	
	public double getTotal() {
		double total = 0;
		for(OrderItemDto item : items) {
			total +=item.getCount() * item.getProduct().getPrice();
		}
		return total;
	}
	
	public List<OrderItem> getItems(){
		List<OrderItem> oItems = new ArrayList<OrderItem>();
		
		for(OrderItemDto item : items) {
			oItems.add(item.getOrderItem());
		}
		return oItems;
	}
}
