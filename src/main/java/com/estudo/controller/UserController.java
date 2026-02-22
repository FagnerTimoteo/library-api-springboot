package com.estudo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estudo.DTO.UserDTO;
import com.estudo.DTO.request.UserRequestDTO;
import com.estudo.entity.User;
import com.estudo.mapper.UserMapper;
import com.estudo.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Users")
public class UserController {
	
	private UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/{id}")
	private ResponseEntity<UserDTO> findById(@PathVariable Long id) {
		User user = userService.findById(id);
		return ResponseEntity.ok(UserMapper.toDTO(user));
	}
	
	@PostMapping
	private  ResponseEntity<UserDTO> create(
			@Valid @RequestBody UserRequestDTO request) {
		
		User user = userService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toDTO(user));
	}
	
	@DeleteMapping("/{id}")
	private void deleteById(@PathVariable Long id) {
		userService.deleteById(id);
	}
}