package br.com.lucasherom.domain;

public class Contato {
	
	private Email email;
	private Telefone telefone;
	
	public Contato(Email email, Telefone telefone) {
		if(email == null) {
			throw new IllegalArgumentException("Email do cliente não pode ser nulo.");
		}
		this.email = email;
		
		if(telefone == null) {
			throw new IllegalArgumentException("Telefone do cliente não pode ser nulo.");
		}
		this.telefone = telefone;
	}
	
	public Email getEmail() {
		return email;
	}
	public Telefone getTelefone() {
		return telefone;
	}

}
