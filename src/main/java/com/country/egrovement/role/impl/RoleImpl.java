package com.country.egrovement.role.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.country.egrovement.exceptions.RoleNotFoundException;
import com.country.egrovement.role.model.Role;
import com.country.egrovement.role.repo.RoleRepo;
import com.country.egrovement.role.service.RoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleImpl implements RoleService{
	
	private final RoleRepo roleRepo;
	
	@Override
	public List<Role> all() {
		return roleRepo.findAll();
	}

	@Override
	public void add(Role role) {
		roleRepo.save(role);
	}

	@Override
	public Role get(int id) {
		return roleRepo.findById(id).orElseThrow(() -> new RoleNotFoundException("No Role with that id!"));
	}

	@Override
	public void update(int id, Role role) {
		Role roles = get(id);
		if(roles != null) {
			roles.setName(role.getName());
			roleRepo.save(roles);
		}
	}

	@Override
	public void drop(int id) {
		Role roles = get(id);
		if(roles != null) {
			roleRepo.deleteById(id);
		}
	}

}
