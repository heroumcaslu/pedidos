package br.com.lucasherom.domain;

public class Telefone {

	private final TipoDeContato tipoContato;
	private String numero;
	
	public Telefone(String numero) {
		
		if(numero == null || !numero.matches("^\\d{10,11}$")) {
			throw new IllegalArgumentException();
		}
		this.tipoContato = TipoDeContato.TELEFONE;
		
	}
	
	public String getNumero() {
		return numero;
	}
	
	public TipoDeContato getTipoContato() {
		return tipoContato;
	}
	
}
