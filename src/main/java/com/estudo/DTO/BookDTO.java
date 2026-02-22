package com.estudo.DTO;

public class BookDTO {
	
	private Long id;
    private String titulo;
    private Double preco;
    private AuthorDTO authorDTO;
    
    public AuthorDTO getAuthor() {
    	return authorDTO;
    }
    
    public void setAuthor(AuthorDTO authorDTO) {
    	this.authorDTO = authorDTO;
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

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
}
