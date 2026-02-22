package com.estudo.exception;

public class UserNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public UserNotFoundException() {
		super("Usuário não encontrado");
	}
	
	public UserNotFoundException(String msg) {
		super(msg);
	}
}
