package com.country.egrovement.product.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.country.egrovement.category.dto.Msg;
import com.country.egrovement.category.service.CatService;
import com.country.egrovement.category.service.ChildcatService;
import com.country.egrovement.category.service.SubcatService;
import com.country.egrovement.image.ImageService;
import com.country.egrovement.product.dto.ProductDto;
import com.country.egrovement.product.model.Product;
import com.country.egrovement.product.service.ProductService;
import com.country.egrovement.tag.service.TagService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/product")
@RequiredArgsConstructor
public class ProductController {
  // product service
	private final ProductService productService;
 // category
	private final CatService catService;
 // subcat
	private final SubcatService subcatService;
 // childcat
	private final ChildcatService childcatService;
 // tag
	private final TagService tagService;
 // images
	private final ImageService imageService;
	
	
	// product all
	@GetMapping
	public ResponseEntity<List<Product>>all(){
		List<Product> products = productService.all();
		return ResponseEntity.ok(products);
	}
	// find by id
	@GetMapping("{id}")
	public ResponseEntity<Product>getSingle(@PathVariable Long id){
		Product product = productService.get(id);
		return ResponseEntity.ok(product); 
	}
	// product add
	@PostMapping
	public ResponseEntity<Msg> addProduct(@RequestBody ProductDto productDto) {
		Product product = new Product();
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		product.setCategory(catService.get(productDto.getCatId()));
		product.setSubcat(subcatService.get(productDto.getSubcatId()));
		product.setChildcat(childcatService.get(productDto.getCatId()));
		product.setTag(tagService.get(productDto.getTagId()));
		product.setImage(imageService.saveFiles(productDto.getFiles()));
		
		productService.add(product);
		return ResponseEntity.ok(new Msg("product add access",HttpStatus.OK.value()));
	}
	// product update
	@PutMapping("product/{id}")
	public ResponseEntity<Msg> updateProduct(@PathVariable Long id ,@RequestBody ProductDto productDto) {
		Product product = new Product();
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		product.setCategory(catService.get(productDto.getCatId()));
		product.setSubcat(subcatService.get(productDto.getSubcatId()));
		product.setChildcat(childcatService.get(productDto.getCatId()));
		product.setTag(tagService.get(productDto.getTagId()));
		product.setImage(imageService.saveFiles(productDto.getFiles()));
		
		productService.update(id, product);
		return ResponseEntity.ok(new Msg("product add access",HttpStatus.OK.value()));
	}
	// product delete
	@DeleteMapping("{id}")
	public ResponseEntity<Msg>delete(@PathVariable Long id){
		productService.drop(id);
		return ResponseEntity.ok(new Msg("product delete success",HttpStatus.OK.value()));
	}
	// change category
	@GetMapping("/category/{id}")
	public ResponseEntity<List<Product>> catProducts(@PathVariable int id){
		List<Product> products = productService.byCatId(id);
		return ResponseEntity.ok(products);
	}
	// change subcat
		@GetMapping("/subcat/{id}")
		public ResponseEntity<List<Product>> subcatProducts(@PathVariable int id){
			List<Product> products = productService.bySubcatId(id);
			return ResponseEntity.ok(products);
		}
	// change childcat
		@GetMapping("/childcat/{id}")
		public ResponseEntity<List<Product>> childcatProducts(@PathVariable int id){
			List<Product> products = productService.byChildcatId(id);
			return ResponseEntity.ok(products);
		}
		// change tag
		@GetMapping("/tag/{id}")
		public ResponseEntity<List<Product>> tagProducts(@PathVariable int id){
			List<Product> products = productService.byTag(id);
			return ResponseEntity.ok(products);
		} 
}
