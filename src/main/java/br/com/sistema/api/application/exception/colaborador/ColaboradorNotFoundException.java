package br.com.sistema.api.application.exception.colaborador;

public class ColaboradorNotFoundException extends Exception {
	
	private static final long serialVersionUID = 7618810419769542670L;

	public ColaboradorNotFoundException(String message) {
		super(message);
	}
}
