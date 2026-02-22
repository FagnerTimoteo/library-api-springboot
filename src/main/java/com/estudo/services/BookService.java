package com.estudo.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.estudo.DTO.request.BookRequestDTO;
import com.estudo.entity.Author;
import com.estudo.entity.Book;
import com.estudo.exception.AuthorNotFoundException;
import com.estudo.exception.BookNotFoundException;
import com.estudo.repository.AuthorRepository;
import com.estudo.repository.BookRepository;

@Service
public class BookService {
	
	private BookRepository repository;
	private AuthorRepository authorRepository;
	
	public BookService(BookRepository repository, AuthorRepository authorRepository) {
		this.repository = repository;
		this.authorRepository = authorRepository;
	}
	
	public Book create(BookRequestDTO dto) {
		
		Author author = authorRepository.findById(dto.getAutorId())
				.orElseThrow(() -> new AuthorNotFoundException());

		Book book = new Book();
		book.setPreco(dto.getPreco());
		book.setTitulo(dto.getTitulo());
		book.setAuthor(author);
		
		return repository.save(book);
	}
	
	public String listAll() {
		return "Harry Potter, Senhor dos Anéis";
	}
	
	public Book findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new BookNotFoundException());
	}
	
	public String find(String search) {
		return SearchLivroByName(search)
			.map(book -> "Book: " + book.getTitulo())
			.orElseThrow(() -> new BookNotFoundException());
	}
	
	private Optional<Book> SearchLivroByName(String search) {
		return Optional.empty();
	}
	
	public void deleteById(Long id) {
		if (!repository.existsById(id)) {
			throw new BookNotFoundException();
		}
		repository.deleteById(id);
	}

	
}
