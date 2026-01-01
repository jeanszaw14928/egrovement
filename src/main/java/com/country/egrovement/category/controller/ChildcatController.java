package com.country.egrovement.category.controller;

import org.apache.catalina.connector.Response;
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

import com.country.egrovement.category.dto.ChildcatDto;
import com.country.egrovement.category.dto.Msg;
import com.country.egrovement.category.model.Childcat;
import com.country.egrovement.category.service.ChildcatService;
import com.country.egrovement.image.ImageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/childcat")
@RequiredArgsConstructor
public class ChildcatController {
	
	// childcat service
	private final ChildcatService childcatService;
	// image service
	private final ImageService imageService;
	
	// childcat add
	@PostMapping
	public ResponseEntity<Msg> addChildcat(@RequestBody ChildcatDto childDto){
		Childcat childcat = new Childcat();
		childcat.setName(childDto.getName());
		childcat.setImage(childDto.saveGetAndFileName());
		
		childcatService.add(childcat);
		return ResponseEntity.ok(new Msg("add childcat success",HttpStatus.OK.value()));
	}
	
	// find by childcat id
	@GetMapping("{id}")
	public ResponseEntity<Childcat>getSingle(@PathVariable int id){
		Childcat childcat = childcatService.get(id);
		return ResponseEntity.ok(childcat);
	}
	
	// childcat update
	@PatchMapping("{id}")
	public ResponseEntity<Msg>putChildcat(@PathVariable int id,@RequestBody ChildcatDto childcatDto){
		Childcat child = new Childcat();
		child.setName(childcatDto.getName());
		child.setImage(childcatDto.saveGetAndFileName());
		
		childcatService.update(id, child);
		return ResponseEntity.ok(new Msg("childcat update success", HttpStatus.OK.value()));
	}
	
	// change name
	@PatchMapping("changename/{id}")
	public ResponseEntity<Msg>changeName(@PathVariable int id,@RequestParam String name){
		childcatService.changename(id, name);
		return ResponseEntity.ok(new Msg("change name success", HttpStatus.OK.value()));
	}
	
	// change image
		@PatchMapping("changeimage/{id}")
		public ResponseEntity<Msg>changeImage(@PathVariable int id,@RequestParam MultipartFile file){
			String image = imageService.saveFile(file);
			childcatService.changeimage(id, image);
			return ResponseEntity.ok(new Msg("change image success", HttpStatus.OK.value()));
		}
		
	// delete childcat
		@DeleteMapping("{id}")
		public ResponseEntity<Msg>dropChild(@PathVariable int id){
			return ResponseEntity.ok(new Msg("Chilcat delete success",HttpStatus.OK.value()));
		}
}
