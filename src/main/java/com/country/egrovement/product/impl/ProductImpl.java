package com.country.egrovement.product.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.exceptions.ProductNotFoundException;
import com.country.egrovement.product.model.Product;
import com.country.egrovement.product.repo.ProductRepo;
import com.country.egrovement.product.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductImpl implements ProductService{
	private final ProductRepo productRepo;
	
	// add
	@Override
	public void add(Product product) {
		productRepo.save(product);
	}

	// list
	@Override
	public List<Product> all() {
		return productRepo.findAll();
	}

	// find by id
	@Override
	public Product get(Long id) {
		return productRepo.findById(id).orElseThrow(() -> new ProductNotFoundException("No Product with that id!"));
	}

	// find by category
	@Override
	public List<Product> byCatId(int id) {
		return productRepo.findByCategory_Id(id);
	}

	//find by subcat
	@Override
	public List<Product> bySubcatId(int id) {
		return productRepo.findBySubcat_Id(id);
	}

	// find by child
	@Override
	public List<Product> byChildcatId(int id) {
		return productRepo.findByChildcat_Id(id);
	}
	// find by tag
	@Override
	public List<Product> byTag(int id) {
		return productRepo.findByTag_Id(id);
	}

	// update
	@Override
	public void update(Long id, Product product) {
		Product dbProduct = get(id);
		if(dbProduct != null) {
			dbProduct.setName(product.getName());
			dbProduct.setPrice(product.getPrice());
			dbProduct.setImage(product.getImage());
			dbProduct.setCategory(product.getCategory());
			dbProduct.setSubcat(product.getSubcat());
			dbProduct.setChildcat(product.getChildcat());
			dbProduct.setTag(product.getTag());
			productRepo.save(dbProduct);
		}
	}

	// delete
	@Override
	public void drop(long id) {
		Product product = get(id);
		if(product != null) {
			productRepo.deleteById(id);
		}
	}


}
