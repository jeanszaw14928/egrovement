package com.country.egrovement.category.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.country.egrovement.category.dto.CatDto;
import com.country.egrovement.category.dto.Msg;
import com.country.egrovement.category.model.Category;
import com.country.egrovement.category.service.CatService;
import com.country.egrovement.image.ImageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/cats")
@RequiredArgsConstructor
public class CategoryController {
	// category service
	private final CatService catService;
	// image service
	private final ImageService imageService;
	
	// find by id
	@GetMapping("{id}")
	public ResponseEntity<Category>getSingle(@PathVariable("id") int id){
		Category category = catService.get(id);
		return ResponseEntity.ok(category);
	}
	
	// category add
	@PostMapping
	public ResponseEntity<Msg> add(@RequestBody CatDto catDto) {
		Category category = new Category();
		category.setName(catDto.getName());
		category.setImage(catDto.saveAndGetFileName());
		catService.add(category);
		return ResponseEntity.ok(new Msg("Category Save Success", HttpStatus.OK.value()));
	}
	
	// category update
	@PatchMapping("{id}")
	public ResponseEntity<Msg> putCat(@PathVariable("id") int id,@RequestBody CatDto catDto){
		Category category = new Category();
		category.setName(catDto.getName());
		category.setImage(catDto.saveAndGetFileName());
		
		catService.update(id, category);
		return ResponseEntity.ok(new Msg("Category Update",HttpStatus.OK.value()));
	}
	
	// change name
	@PatchMapping("name/{id}")
	public ResponseEntity<Msg>patchName(@PathVariable int id, @RequestParam String name){
		catService.changeName(id, name);
		return ResponseEntity.ok(new Msg("change name",HttpStatus.OK.value()));
	}
	
	// change image
	@PatchMapping("image/{id}")
	public ResponseEntity<Msg> patchImage(@PathVariable int id, @RequestParam MultipartFile file){
		String image = imageService.saveFile(file);
		catService.changeimage(id, image);
		return ResponseEntity.ok(new Msg("change image success",HttpStatus.OK.value()));
	}
	
	// delete cat
	@DeleteMapping("{id}")
	public ResponseEntity<Msg> dropCat(@PathVariable int id){
		catService.drop(id);
		return ResponseEntity.ok(new Msg("Delete Category",HttpStatus.OK.value()));
	}

}
