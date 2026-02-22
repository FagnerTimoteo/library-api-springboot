package com.estudo.DTO.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookRequestDTO {

	@NotBlank(message="Título é obrigatório")
	private String titulo;
	
	@NotNull(message="Preço é obrigatório")
	@Positive(message="Preço tem que ser obrigatoriamente positivo.")
    private Double preco;
	
	@NotNull(message="O id do autor é obrigatório")
    private Long autorId;
	
	public Long getAutorId() {
    	return autorId;
    }
    
    public void setAutorId(Long autorId) {
    	this.autorId = autorId;
    }

	public Double getPreco() {
		return preco;
	}

	public void setPreco(Double preco) {
		this.preco = preco;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
}
