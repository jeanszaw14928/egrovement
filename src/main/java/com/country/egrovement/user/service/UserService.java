package com.country.egrovement.user.service;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.country.egrovement.role.model.Role;
import com.country.egrovement.user.model.AppUser;

@Service
public interface UserService {

	// all
	List<AppUser>all();
	// register
	void register(AppUser user);
	// find by id
	AppUser get(Long id);
	// addRole
	void addRole(Long userId, int roleId);
	// remove role
	void removeRole(Long userId, int roleId);
	// one user's role(user တစ် ေယာက်မှာ ရှိေရ role အားလံုး)
	public Set<Role> getUserRoles(Long userId);
}
