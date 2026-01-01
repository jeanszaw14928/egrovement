package com.country.egrovement.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.country.egrovement.user.model.AppUser;

@Repository
public interface UserRepo extends JpaRepository<AppUser, Long>{

	public AppUser findByName(String name);
}
