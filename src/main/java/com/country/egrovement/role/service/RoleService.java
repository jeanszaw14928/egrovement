package com.country.egrovement.role.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.role.model.Role;

@Service
public interface RoleService {
	
	// role all
	List<Role> all();
	// add
	void add(Role role);
	// find by id
	Role get(int id);
	// update
	void update(int id, Role role);
	//drop
	void drop(int id);

}
