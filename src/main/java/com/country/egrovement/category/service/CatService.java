package com.country.egrovement.category.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.category.model.Category;

@Service
public interface CatService {
	
	// list
	List<Category>all();
	//add
	void add(Category category);
	//find by id
	Category get(int id);
	// update
	void update(int id, Category category);
	// change name
	void changeName(int id, String name);
	// change image
	void changeimage(int id, String image);
	// drop
	void drop(int id);

}
