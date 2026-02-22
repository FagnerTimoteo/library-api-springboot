package com.estudo.mapper;

import com.estudo.DTO.AuthorDTO;
import com.estudo.entity.Author;

public class AuthorMapper {

	public static AuthorDTO toDTO(Author author) {
		AuthorDTO dto = new AuthorDTO();
		dto.setId(author.getId());
		dto.setName(author.getName());
		
		return dto;
	}
}
