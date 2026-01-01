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

import com.country.egrovement.category.dto.Msg;
import com.country.egrovement.category.dto.SubcatDto;
import com.country.egrovement.category.model.Subcat;
import com.country.egrovement.category.service.SubcatService;
import com.country.egrovement.image.ImageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/subcat")
@RequiredArgsConstructor
public class SubCatController {

	//subcat service
	private final SubcatService subcatService;
	// image service
	private final ImageService imageService;
	
	// find by id
	@GetMapping("{id}")
	public ResponseEntity<Subcat> getSingle(@PathVariable int id){
		Subcat subcat = subcatService.get(id);
		return ResponseEntity.ok(subcat);
	}
	
	// subcat add
	@PostMapping
	public ResponseEntity<Msg> putSubcat(@RequestBody SubcatDto subcatDto){
		Subcat subcat = new Subcat();
		subcat.setName(subcat.getName());
		subcat.setImage(subcatDto.saveAndGetFileName());
		return ResponseEntity.ok(new Msg("subcat save success",HttpStatus.OK.value()));
	}
	
	//subcat update
	@PatchMapping("{id}")
	public ResponseEntity<Msg>patchSubcat(@PathVariable int id, @RequestBody SubcatDto subcatDto){
		Subcat subCat = new Subcat();
		subCat.setName(subcatDto.getName());
		subCat.setImage(subcatDto.saveAndGetFileName());
		subcatService.update(id, subCat);
		
		return ResponseEntity.ok(new Msg("update success", HttpStatus.OK.value()));
	}
	
	// change name
	@PatchMapping("subcat/name/{id}")
	public ResponseEntity<Msg>changeName(@PathVariable int id,@RequestParam String name){
		subcatService.changename(id, name);
		return ResponseEntity.ok(new Msg("change name success",HttpStatus.OK.value()));
	}
	
	// change image
	@PatchMapping("subcat/image/{id}")
	public ResponseEntity<Msg>changeImage(@PathVariable int id,@RequestParam MultipartFile file){
		String image = imageService.saveFile(file);
		subcatService.changeimage(id, image);
		
		return ResponseEntity.ok(new Msg("change image success",HttpStatus.OK.value()));
	}
	
	// delete subcat
	@DeleteMapping("{id}")
	public ResponseEntity<Msg> dropSubcat(@PathVariable int id){
		subcatService.drop(id);
		return ResponseEntity.ok(new Msg("delete subcat success", HttpStatus.OK.value()));
	}
}
