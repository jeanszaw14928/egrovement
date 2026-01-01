package com.country.egrovement.order.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.country.egrovement.order.model.Order;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long>{

}
