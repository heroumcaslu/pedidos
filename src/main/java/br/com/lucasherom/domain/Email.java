package br.com.lucasherom.domain;

public class Email {

	private final TipoDeContato tipoContato;
	private String endereco;
	
	public Email(String endereco) {
		if(endereco == null || !endereco.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
			throw new IllegalArgumentException("Endereço de email está nulo ou inválido.");
		}
		this.endereco = endereco;
		this.tipoContato = TipoDeContato.EMAIL;
	}
	
	public String getEndereco() {
		return endereco;
	}
	
	public TipoDeContato getTipoContato() {
		return tipoContato;
	}
	
}
