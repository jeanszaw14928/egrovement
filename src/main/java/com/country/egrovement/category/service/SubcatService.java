package com.country.egrovement.category.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.category.model.Subcat;

@Service
public interface SubcatService {
	// list
	List<Subcat>all();
	
	// add
	void add(Subcat subcat);
	
	// find by id
	Subcat get(int id);
	
	// update
	void update(int id, Subcat subcat);
	
	// change name
	void changename(int id, String name);
	
	// change image
	void changeimage(int id, String image);
	
	// drop
	void drop(int id);

}
