package com.country.egrovement.category.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.country.egrovement.category.dto.Msg;
import com.country.egrovement.category.model.Category;
import com.country.egrovement.category.model.Childcat;
import com.country.egrovement.category.model.Subcat;
import com.country.egrovement.category.service.CatService;
import com.country.egrovement.category.service.ChildcatService;
import com.country.egrovement.category.service.SubcatService;
import com.country.egrovement.order.dto.OrderDto;
import com.country.egrovement.order.model.Order;
import com.country.egrovement.order.service.OrderService;
import com.country.egrovement.product.model.Product;
import com.country.egrovement.product.service.ProductService;
import com.country.egrovement.tag.model.Tag;
import com.country.egrovement.tag.service.TagService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {
	// catservice
	private final CatService catService;
	// subcat service
	private final SubcatService subcatService;
	// child cat
	private final ChildcatService childcatService;
	// tag
	private final TagService tagService;
	// product
	private final ProductService productService;
	// order
	private final OrderService orderService;

	//category
	@GetMapping("/cats")
	public ResponseEntity<List<Category>> getCats(){
		List<Category> cats = catService.all();
		return ResponseEntity.ok(cats);
	}
	
	// subcat
	@GetMapping("/subcat")
	public ResponseEntity<List<Subcat>> getSubcat(){
		List<Subcat> subcat = subcatService.all();
		return ResponseEntity.ok(subcat);
	}
	
	// childcat
	@GetMapping("/childcat")
	public ResponseEntity<List<Childcat>>getChildcat(){
		List<Childcat> child = childcatService.all();
		return ResponseEntity.ok(child);
	}
	
	// tag
	@GetMapping("/tag")
	public ResponseEntity<List<Tag>>getAllTag(){
		List<Tag> tag = tagService.all();
		return ResponseEntity.ok(tag);
	}
	
	// product
	@GetMapping("/product")
	public ResponseEntity<List<Product>>getProducts(){
		List<Product>products = productService.all();
		return ResponseEntity.ok(products);
	}
	
	// order
	@PostMapping("/order")
	public ResponseEntity<Msg> addOrder(@RequestBody OrderDto orderDto){
		Order order = new Order();
		order.setTotal(orderDto.getTotal());
		order.setOrderItems(orderDto.getItems());
		
		orderService.add(order);
		return ResponseEntity.ok(new Msg("Order added Successfully", HttpStatus.OK.value()));
	}
}
