package com.country.egrovement.tag.controller;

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
import com.country.egrovement.image.ImageService;
import com.country.egrovement.tag.dto.TagDto;
import com.country.egrovement.tag.model.Tag;
import com.country.egrovement.tag.service.TagService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/tag")
@RequiredArgsConstructor
public class TagController {

	// Tag Service
	private final TagService tagService;
	// Image Service
	private final ImageService imageService;
	
	// find by id
	@GetMapping("{id}")
	public ResponseEntity<Tag>singleTag(@PathVariable int id){
		Tag tag = tagService.get(id);
		return ResponseEntity.ok(tag);
	}
	
	// add tag
	@PostMapping
	public ResponseEntity<Msg>addTag(@RequestBody TagDto tagDto){
		Tag tag = new Tag();
		tag.setName(tagDto.getName());
		tag.setImage(tagDto.saveAndGetFileName());
		
		tagService.add(tag);
		return ResponseEntity.ok(new Msg("Tag Add Success",HttpStatus.OK.value()));
	}
	
	// update
	@PatchMapping("{id}")
	public ResponseEntity<Msg>update(@PathVariable int id,@RequestBody TagDto tagDto){
		Tag tag = new Tag();
		tag.setName(tagDto.getName());
		tag.setImage(tagDto.saveAndGetFileName());
		
		tagService.update(id, tag);
		return ResponseEntity.ok(new Msg("update success",HttpStatus.OK.value()));
	}
	
	// change name
	@PatchMapping("tag/name/{id}")
	public ResponseEntity<Msg>changeName(@PathVariable int id,@RequestParam String name){
		tagService.changename(id, name);
		return ResponseEntity.ok(new Msg("change name success",HttpStatus.OK.value()));
	}
	
	// change image
		@PatchMapping("tag/image/{id}")
		public ResponseEntity<Msg>changeImage(@PathVariable int id,@RequestParam MultipartFile file){
			String image = imageService.saveFile(file);
			tagService.changeimage(id, image);
			return ResponseEntity.ok(new Msg("change name success",HttpStatus.OK.value()));
		}
		
	// drop tag
		@DeleteMapping("{id}")
		public ResponseEntity<Msg>dropTag(@PathVariable int id){
			tagService.drop(id);
			return ResponseEntity.ok(new Msg("delete tag success", HttpStatus.OK.value()));
		}
	
}
