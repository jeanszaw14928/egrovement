package com.country.egrovement.role.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.country.egrovement.category.dto.Msg;
import com.country.egrovement.role.model.Role;
import com.country.egrovement.role.service.RoleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/roles")
@RequiredArgsConstructor
public class RoleController {

	// role service
	private final RoleService roleService;
	
	// role all
	@GetMapping
	public ResponseEntity<List<Role>>allRoles(){
		List<Role> role = roleService.all();
		return ResponseEntity.ok(role);
	}
	
	// add
	@PostMapping
	public ResponseEntity<Msg>addRole(@RequestParam String name){
		Role role = new Role();
		role.setName(name);
		roleService.add(role);
		return ResponseEntity.ok(new Msg("Role Add Success", HttpStatus.OK.value()));
	}
	
	//update
	@PatchMapping("/{id}")
	public ResponseEntity<Msg>updateRole(@PathVariable int id, @RequestParam String name){
		Role role = new Role();
		role.setName(name);
		roleService.update(id, role);
		return ResponseEntity.ok(new Msg("role update success", HttpStatus.OK.value()));
	}
	
	// delete
	@DeleteMapping("/{id}")
	public ResponseEntity<Msg> dropRole(@PathVariable int id){
		roleService.drop(id);
		return ResponseEntity.ok(new Msg("delete success",HttpStatus.OK.value()));
	}
}
  