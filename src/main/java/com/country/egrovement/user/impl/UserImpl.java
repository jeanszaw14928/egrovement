package com.country.egrovement.user.impl;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.country.egrovement.exceptions.RoleNotFoundException;
import com.country.egrovement.exceptions.UserNotFoundException;
import com.country.egrovement.role.model.Role;
import com.country.egrovement.role.repo.RoleRepo;
import com.country.egrovement.user.model.AppUser;
import com.country.egrovement.user.repo.UserRepo;
import com.country.egrovement.user.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserImpl implements UserService{
	// user repo
	private final UserRepo userRepo;
	// role repo
	private final RoleRepo roleRepo;
	
	// Register
	@Override
	public void register(AppUser user) {
		userRepo.save(user);   
	}
	// find by id
	@Override
	public AppUser get(Long id) {
		return userRepo.findById(id).orElseThrow(() -> new UserNotFoundException("No User with that id!"));
	}
	
	// role not found exception
	private Role getRole(int roleId) {
		return roleRepo.findById(roleId).orElseThrow(() -> new RoleNotFoundException("No Role with that id!"));
	}

	// add role
	@Override
	public void addRole(Long userId, int roleId) {
		AppUser user = get(userId);
		Role role = getRole(roleId);
		user.getRoles().add(role);
		userRepo.save(user);
		
	}
	// all
	@Override
	public List<AppUser> all() {
		return userRepo.findAll();
	}
	
	// remove role
	@Override
	public void removeRole(Long userId, int roleId) {
		AppUser user = get(userId);
		Role role = getRole(roleId);
		user.getRoles().remove(role);
		userRepo.save(user);
	}
	
	// one user all roles
	@Override
	public Set<Role> getUserRoles(Long userId) {
		AppUser user = get(userId);
		return user.getRoles();
	}

}
