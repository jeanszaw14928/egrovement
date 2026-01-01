package com.country.egrovement.product.model;

import java.util.List;

import com.country.egrovement.category.model.Category;
import com.country.egrovement.category.model.Childcat;
import com.country.egrovement.category.model.Subcat;
import com.country.egrovement.tag.model.Tag;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="products")
@Data
public class Product {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	private double price;
	private List<String>image;
	
	// all products have a category so this is manytoone
	@ManyToOne
	Category category;
	@ManyToOne
	Subcat subcat;
	@ManyToOne
	Childcat childcat;
	@ManyToOne
	Tag tag;
}
