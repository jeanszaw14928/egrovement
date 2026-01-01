package com.country.egrovement.category.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.category.model.Childcat;
import com.country.egrovement.category.repo.ChildcatRepo;
import com.country.egrovement.category.service.ChildcatService;
import com.country.egrovement.exceptions.CatNotFoundException;
import com.country.egrovement.exceptions.ChildcatNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChildcatImpl implements ChildcatService{
	private final ChildcatRepo childcatRepo;
	
	// list
	@Override
	public List<Childcat> all() {
		return childcatRepo.findAll();
	}

	// childcat add
	@Override
	public void add(Childcat childcat) {
		childcatRepo.save(childcat);
	}

	// find by childcat id
	@Override
	public Childcat get(int id) {
		return childcatRepo.findById(id).orElseThrow(() -> new ChildcatNotFoundException
				("Childcat not with that id!"));
	}

	// update
	@Override
	public void update(int id, Childcat childcat) {
		Childcat childcatDb = get(id);
		if(childcatDb != null) {
			childcatDb.setName(childcat.getName());
			childcatDb.setImage(childcat.getImage());
			childcatRepo.save(childcatDb);
		}
		
	}

	// change name
	@Override
	public void changename(int id, String name) {
		Childcat childcat = get(id);
		if(childcat != null) {
			childcat.setName(name);
			childcatRepo.save(childcat);
		}
		
	}

	// change image
	@Override
	public void changeimage(int id, String image) {
		Childcat childcat = get(id);
		if(childcat != null) {
			childcat.setImage(image);
			childcatRepo.save(childcat);
		}
		
	}

	// delete
	@Override
	public void drop(int id) {
		Childcat childcat = get(id);
		if(childcat != null) {
			childcatRepo.deleteById(id);
		}
	}

}
