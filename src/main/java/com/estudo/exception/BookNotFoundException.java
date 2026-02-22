package com.estudo.exception;

public class BookNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public BookNotFoundException() {
		super("Livro não encontrado");
	}

	public BookNotFoundException(String msg) {
		super(msg);
	}
}
