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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.estudo.DTO.BookDTO;
import com.estudo.DTO.request.BookRequestDTO;
import com.estudo.entities.Book;
import com.estudo.mapper.BookMapper;
import com.estudo.services.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BookController {
	
	private BookService service;
	
	public BookController (BookService bookService) {
		this.service = bookService;
	}
	
	@PostMapping
	public ResponseEntity<BookDTO> create(
			@Valid @RequestBody BookRequestDTO request) {
		
		Book book = service.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(BookMapper.toDTO(book));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<BookDTO> findById(@PathVariable Long id) {
		
		Book book = service.findById(id);
		return ResponseEntity.ok(BookMapper.toDTO(book));
	}
	
	@GetMapping
	public Page<BookDTO> findAll(
	        @RequestParam(required = false) String search,
	        Pageable pageable) {

	    if (search != null) {
	        return service.findByTitle(search, pageable)
	                .map(BookMapper::toDTO);
	    }

	    return service.findAll(pageable)
	            .map(BookMapper::toDTO);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateById(@PathVariable Long id,
			@Valid @RequestBody BookRequestDTO request) {
		
		return null;
	}
	
	@DeleteMapping
	private void deleteById(@PathVariable Long id) {
		service.deleteById(id);
	}
}