package com.country.egrovement.category.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.category.model.Category;
import com.country.egrovement.category.repo.CatRepo;
import com.country.egrovement.category.service.CatService;
import com.country.egrovement.exceptions.CatNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryImpl implements CatService{
	
	private final CatRepo catRepo;	
	
	// category list
	@Override
	public List<Category> all() {
		return  catRepo.findAll();
	}

	// category add
	@Override
	public void add(Category category) {
		catRepo.save(category);
	}

	// find by id
	@Override
	public Category get(int id) {
		return catRepo.findById(id).orElseThrow(() -> new CatNotFoundException("No category with that id!"));
	}

	@Override
	public void update(int id, Category category) {
		Category dbCat = get(id);
		if(dbCat != null) {
			dbCat.setName(category.getName());
			dbCat.setImage(category.getImage());
			catRepo.save(dbCat);
		}
	}

	// change name
	@Override
	public void changeName(int id, String name) {
		Category dbCat = get(id);
		if(dbCat != null) {
			dbCat.setName(name);
			catRepo.save(dbCat);
		}
		
	}

	// change image
	@Override
	public void changeimage(int id, String image) {
		Category dbCat = get(id);
		if(dbCat != null) {
			dbCat.setImage(image);
			catRepo.save(dbCat);
		}
		
	}

	// category delete
	@Override
	public void drop(int id) {
		Category dbCat = get(id);
		if(dbCat != null) {
			catRepo.deleteById(id);
		}
		
	}

}
