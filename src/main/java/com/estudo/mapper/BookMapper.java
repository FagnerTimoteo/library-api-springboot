package com.estudo.mapper;

import com.estudo.DTO.AuthorDTO;
import com.estudo.DTO.BookDTO;
import com.estudo.entity.Author;
import com.estudo.entity.Book;

public class BookMapper {
	
	public static BookDTO toDTO(Book book) {
    	BookDTO dto = new BookDTO();
    	dto.setId(book.getId());
    	dto.setTitulo(book.getTitulo());
    	dto.setPreco(book.getPreco());
    	
    	Author author = book.getAuthor();
        dto.setAuthor(new AuthorDTO(author.getId(), author.getName()));

    	return dto;
    }
}
