package com.country.egrovement.product.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.product.model.Product;

@Service
public interface ProductService {

	// product add
	void add(Product product);
	// product list
	List<Product>all();
	// find by product id
	Product get(Long id);
	// find by cat id
	List<Product> byCatId(int id);
	// find by subcat id
	List<Product> bySubcatId(int id);
	// find by child id
	List<Product> byChildcatId(int id);
	// find by tag
	List<Product> byTag(int id);
	//update
	void update(Long id, Product product);
	//delete
	void drop(long id);
}
