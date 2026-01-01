package com.country.egrovement.category.dto;

import org.springframework.web.multipart.MultipartFile;

import com.country.egrovement.image.ImageService;

import lombok.Data;

@Data
public class ChildcatDto {

	private final ImageService imageService;
	private String name;
	private MultipartFile file;
	private int subcatId;
	
	public String saveGetAndFileName() {
		String image = imageService.saveFile(file);
		return image;
	}
}
