package com.estudo.DTO.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookRequestDTO {

	@NotBlank(message="Título é obrigatório")
	private String title;
	
	@NotNull(message="Preço é obrigatório")
	@Positive(message="Preço tem que ser obrigatoriamente positivo.")
    private Double price;
	
	@NotNull(message="O id do autor é obrigatório")
    private Long authorId;
}
