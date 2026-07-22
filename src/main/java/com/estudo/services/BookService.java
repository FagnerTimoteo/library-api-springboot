package com.estudo.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.estudo.DTO.request.BookRequestDTO;
import com.estudo.entities.Author;
import com.estudo.entities.Book;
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
		
		Author author = authorRepository.findById(dto.getAuthorId())
				.orElseThrow(() -> new AuthorNotFoundException());

		Book book = new Book();
		book.setPrice(dto.getPrice());
		book.setTitle(dto.getTitle());
		book.setAuthor(author);
		
		return repository.save(book);
	}
	
	
	public Book findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new BookNotFoundException());
	}
	
	public Page<Book> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Page<Book> findByTitle(String title, Pageable pageable) {

        Page<Book> books = repository
                .findByTitleContainingIgnoreCase(title, pageable);

        if (books.isEmpty()) {
            throw new RuntimeException("No books found with title: " + title);
        }

        return books;
    }
	
	public void deleteById(Long id) {
		if (!repository.existsById(id)) {
			throw new BookNotFoundException();
		}
		repository.deleteById(id);
	}

	
}
