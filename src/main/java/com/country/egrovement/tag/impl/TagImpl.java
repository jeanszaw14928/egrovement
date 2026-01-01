package com.country.egrovement.tag.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.exceptions.TagNotFoundException;
import com.country.egrovement.tag.model.Tag;
import com.country.egrovement.tag.repo.TagRepo;
import com.country.egrovement.tag.service.TagService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TagImpl implements TagService{
	private final TagRepo tagRepo;
	
	// tag all
	@Override
	public List<Tag> all() {
		return tagRepo.findAll();
	}

	// tag add
	@Override
	public void add(Tag tag) {
		tagRepo.save(tag);
	}

	// tag update
	@Override
	public void update(int id, Tag tag) {
		Tag dbTag = get(id);
		if(dbTag != null) {
			dbTag.setName(tag.getName());
			dbTag.setImage(tag.getImage());
			tagRepo.save(dbTag);
		}
	}

	// find by tag id
	@Override
	public Tag get(int id) {
		return tagRepo.findById(id).orElseThrow(() -> new TagNotFoundException("No Tag with that id!"));
	}

	// change tag name
	@Override
	public void changename(int id, String name) {
		Tag tag = get(id);
		if(tag != null) {
			tag.setName(name);
			tagRepo.save(tag);
		}
	}

	// change tag image
	@Override
	public void changeimage(int id, String image) {
		Tag tag = get(id);
		if(tag != null) {
			tag.setImage(image);
			tagRepo.save(tag);
		}
	}

	// tag delete
	@Override
	public void drop(int id) {
		Tag tag = get(id);
		if(tag != null) {
			tagRepo.deleteById(id);
		}
	}

}
