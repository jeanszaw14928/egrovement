package com.country.egrovement.category.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.category.model.Subcat;
import com.country.egrovement.category.repo.SubcatRepo;
import com.country.egrovement.category.service.SubcatService;
import com.country.egrovement.exceptions.SubcatNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubcatImpl implements SubcatService{
	
	private final SubcatRepo subCatRepo;
	
	// list
	@Override
	public List<Subcat> all() {
		return subCatRepo.findAll();
	}

	//add
	@Override
	public void add(Subcat subcat) {
		subCatRepo.save(subcat);
		
	}

	// find by id
	@Override
	public Subcat get(int id) {
		return subCatRepo.findById(id).orElseThrow(() -> new SubcatNotFoundException("No Subcat with that id!"));
	}

	//update
	@Override
	public void update(int id, Subcat subcat) {
		Subcat subcatDb = get(id);
		if(subcatDb != null) {
			subcatDb.setName(subcat.getName());
			subcatDb.setImage(subcat.getImage());
			subCatRepo.save(subcatDb);
		}
	}

	// change name
	@Override
	public void changename(int id, String name) {
		Subcat dbsubCat = get(id);
		if(dbsubCat != null) {
			dbsubCat.setName(name);
			subCatRepo.save(dbsubCat);
		}
	}

	// change image
	@Override
	public void changeimage(int id, String image) {
		Subcat dbsubCat = get(id);
		if(dbsubCat != null) {
			dbsubCat.setImage(image);
			subCatRepo.save(dbsubCat);
		}
	}

	// delete
	@Override
	public void drop(int id) {
		Subcat dbsubCat = get(id);
		if(dbsubCat != null) {
			subCatRepo.deleteById(id);
		}
	}

}
