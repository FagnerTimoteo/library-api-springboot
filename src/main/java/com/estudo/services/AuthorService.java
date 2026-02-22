package com.estudo.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.estudo.DTO.request.AuthorRequestDTO;
import com.estudo.entity.Author;
import com.estudo.exception.AuthorNotFoundException;
import com.estudo.repository.AuthorRepository;

@Service
public class AuthorService {
	
	private AuthorRepository repository;
	
	public AuthorService (AuthorRepository repository) {
		this.repository = repository;
	}
	
	public Author findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new AuthorNotFoundException());
	}
	

	public Author create(AuthorRequestDTO dto) {
		
		Author author = new Author();
		author.setName(dto.getName());
		
		return repository.save(author);
	}

	public Page<Author> findAll(Pageable pageable) {
		return repository.findAll(pageable);
	}

}
