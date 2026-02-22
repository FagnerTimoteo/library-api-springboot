package com.estudo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.estudo.DTO.BookDTO;
import com.estudo.DTO.request.BookRequestDTO;
import com.estudo.entity.Book;
import com.estudo.mapper.BookMapper;
import com.estudo.services.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Books")
public class BookController {
	
	private BookService bookService;
	
	public BookController (BookService bookService) {
		this.bookService = bookService;
	}
	
	@PostMapping
	public ResponseEntity<BookDTO> create(
			@Valid @RequestBody BookRequestDTO request) {
		
		Book book = bookService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(BookMapper.toDTO(book));
	}
	
	@GetMapping()
	public ResponseEntity<String> find(@RequestParam(value = "Search") String title) {
		String book = bookService.find(title);
		return ResponseEntity.ok(book);
	}
	
	@GetMapping("/All")
	public String listAll() {
		return bookService.listAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<BookDTO> findById(@PathVariable Long id) {
		
		Book book = bookService.findById(id);
		return ResponseEntity.ok(BookMapper.toDTO(book));
	}
	
	@DeleteMapping
	private void deleteById(@PathVariable Long id) {
		bookService.deleteById(id);
	}
}