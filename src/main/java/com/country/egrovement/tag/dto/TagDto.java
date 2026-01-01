package com.country.egrovement.tag.dto;

import org.springframework.web.multipart.MultipartFile;

import com.country.egrovement.image.ImageService;

import lombok.Data;

@Data
public class TagDto {

	private final ImageService imageService;
	private String name;
	private MultipartFile file;
	
	// save get file name
	public String saveAndGetFileName() {
		String image = imageService.saveFile(file);
		return image;
	}
}
