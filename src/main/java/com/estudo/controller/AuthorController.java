package com.estudo.controller;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

import com.estudo.DTO.AuthorDTO;
import com.estudo.DTO.request.AuthorRequestDTO;
import com.estudo.entities.Author;
import com.estudo.mapper.AuthorMapper;
import com.estudo.services.AuthorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/authors")
public class AuthorController {
	
	private AuthorService authorService;

	public AuthorController(AuthorService authorService) {
		this.authorService = authorService;
	}
	
	@PostMapping
	public ResponseEntity<AuthorDTO> create(
			@Valid @RequestBody AuthorRequestDTO request){
		
		Author author = authorService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(AuthorMapper.toDTO(author));
	}

	@GetMapping("/{id}")
	private ResponseEntity<AuthorDTO> findById(@PathVariable Long id){
		Author author = authorService.findById(id);
		return ResponseEntity.ok(AuthorMapper.toDTO(author));		
	}

	@GetMapping
	public Page<AuthorDTO> list(Pageable pageable) {
	    return authorService.findAll(pageable)
	    		.map(author -> AuthorMapper.toDTO(author));
	}

	@PutMapping("/{id}")
	public ResponseEntity<AuthorDTO> updateById(@PathVariable Long id,
			@Valid @RequestBody AuthorRequestDTO request) {
		
		Author author = authorService.updateById(id, request);		
		return ResponseEntity.ok(AuthorMapper.toDTO(author));
	}
	
	@DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
		authorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
