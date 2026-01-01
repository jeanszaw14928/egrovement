package com.country.egrovement.category.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.country.egrovement.category.model.Category;

@Repository
public interface CatRepo extends JpaRepository<Category,Integer>{

}
