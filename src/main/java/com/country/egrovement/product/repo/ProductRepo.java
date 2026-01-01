package com.country.egrovement.product.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.country.egrovement.product.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long>{

	 List<Product>findByCategory_Id(int id);
	 List<Product>findBySubcat_Id(int id);
	 List<Product>findByChildcat_Id(int id);
	 List<Product>findByTag_Id(int id);
}
