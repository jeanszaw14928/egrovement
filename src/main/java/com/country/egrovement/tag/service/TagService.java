package com.country.egrovement.tag.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.tag.model.Tag;

@Service
public interface TagService {

	// tag all
	List<Tag>all();
	// tag add
	void add(Tag tag);
	// tag update
	void update(int id, Tag tag);
	// tag find by id
	Tag get(int id);
	// change name
	void changename(int id, String name);
	// change image
	void changeimage(int id, String image);
	// drop tag
	void drop(int id);
}
