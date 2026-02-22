package com.estudo.exception;

public class AuthorNotFoundException extends RuntimeException  {

	private static final long serialVersionUID = 1L;
	
	public AuthorNotFoundException() {
		super("Autor não encontrado");
	}
	
	public AuthorNotFoundException(String msg) {
		super(msg);
	}

}
