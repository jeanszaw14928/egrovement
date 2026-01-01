package com.country.egrovement.product.dto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;

import com.country.egrovement.category.model.Category;
import com.country.egrovement.category.model.Childcat;
import com.country.egrovement.category.model.Subcat;
import com.country.egrovement.category.service.CatService;
import com.country.egrovement.category.service.ChildcatService;
import com.country.egrovement.category.service.SubcatService;
import com.country.egrovement.image.ImageService;
import com.country.egrovement.tag.model.Tag;
import com.country.egrovement.tag.service.TagService;

import lombok.Data;

@Data
public class ProductDto {

	/*
	 * @Autowired private final CatService catService;
	 * 
	 * @Autowired private final SubcatService subcatService;
	 * 
	 * @Autowired private final ChildcatService childcatService;
	 * 
	 * @Autowired private final TagService tagService;
	 * 
	 * @Autowired private final ImageService imageService;
	 */


	private String name;
	private List<MultipartFile>files;
	private double price;
	private int catId;
	private int subcatId;
	private int childId;
	private int tagId;
	
	/*
	 * public Category getCat() { return catService.get(catId); }
	 * 
	 * public Subcat getSubcat() { return subcatService.get(subcatId); }
	 * 
	 * public Childcat getChildcat() { return childcatService.get(childId); }
	 * 
	 * public Tag getTag() { return tagService.get(tagId); }
	 */
}
