package com.country.egrovement.user.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.country.egrovement.category.dto.Msg;
import com.country.egrovement.user.model.AppUser;
import com.country.egrovement.user.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	
	// all
	@GetMapping
	public ResponseEntity<List<AppUser>>all(){
		List<AppUser> user = userService.all();
		return ResponseEntity.ok(user);
	}
	
	// add role and user
	@PatchMapping("add/role/{userId}/{roleId}")
	public ResponseEntity<Msg> addRole(Long userId, int roleId){
		userService.addRole(userId, roleId);
		return ResponseEntity.ok(new Msg("add role and user success",HttpStatus.OK.value()));
	}
}
