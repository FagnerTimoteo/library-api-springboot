package com.estudo.DTO.request;

import jakarta.validation.constraints.NotBlank;

public class AuthorRequestDTO {

	@NotBlank(message = "Nome é obrigatório")
	private String name;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
