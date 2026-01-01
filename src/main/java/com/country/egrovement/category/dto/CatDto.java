package com.country.egrovement.category.dto;

import org.springframework.web.multipart.MultipartFile;

import com.country.egrovement.image.ImageService;

import lombok.Data;

@Data
public class CatDto {

	private final ImageService imageService;
	private String name;
	private MultipartFile file;
	
	// image get file name
	public String saveAndGetFileName() {
		String fileName = imageService.saveFile(file);
		return fileName;
	}
}
