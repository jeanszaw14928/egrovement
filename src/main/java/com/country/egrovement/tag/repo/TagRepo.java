package com.country.egrovement.tag.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.country.egrovement.tag.model.Tag;

@Repository
public interface TagRepo extends JpaRepository<Tag, Integer>{

}
