package com.estudo.mapper;

import com.estudo.DTO.AuthorDTO;
import com.estudo.DTO.BookDTO;
import com.estudo.entities.Author;
import com.estudo.entities.Book;

public class BookMapper {
	
	public static BookDTO toDTO(Book book) {
    	BookDTO dto = new BookDTO();
    	dto.setId(book.getId());
    	dto.setTitle(book.getTitle());
    	dto.setPrice(book.getPrice());
    	
    	Author author = book.getAuthor();
        dto.setAuthorDTO(new AuthorDTO(author.getId(), author.getName()));

    	return dto;
    }
}
