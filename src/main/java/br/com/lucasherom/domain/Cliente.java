package br.com.lucasherom.domain;

public class Cliente {

	private String nome;
	private Contato contato;
	private Endereco endereco;
	
	public Cliente(String nome, Contato contato, Endereco endereco) {
		
		if(nome == null) {
			throw new IllegalArgumentException("Nome do cliente não pode ser nulo.");
		}
		this.nome = nome;
		
		if(contato == null) {
			throw new IllegalArgumentException("Contato do cliente não pode ser nulo.");
		}
		this.contato = contato;
		
		if(endereco == null) {
			throw new IllegalArgumentException("Endereço do cliente não pode ser nulo.");
		}
		this.endereco = endereco;
	}
	
	public String getNome() {
		return nome;
	}
	
	public Contato getContato() {
		return contato;
	}
	
	public Endereco getEndereco() {
		return endereco;
	}
	
}

