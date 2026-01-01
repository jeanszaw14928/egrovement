package com.country.egrovement.category.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.category.model.Childcat;

@Service
public interface ChildcatService {

	// list
	List<Childcat>all();
	// add
	void add(Childcat childcat);
	// find by id
	Childcat get(int id);
	//update
	void update(int id, Childcat childcat);
	// change name
	void changename(int id, String name);
	// change image
	void changeimage(int id, String image);
	// delete
	void drop(int id);
}
