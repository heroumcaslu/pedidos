package br.com.lucasherom.domain;

public class Endereco {
	
	private CEP cep;
    private final String logradouro;
    private final Numero numero;
    private final String bairro;
    private final String cidade;
    private final UF uf;
    private final String complemento;
    
    public Endereco(CEP cep,
            String logradouro,
            Numero numero,
            String bairro,
            String cidade,
            UF uf,
            String complemento) {

    	if(cep == null) {
    		throw new IllegalArgumentException("CEP não pode ser nulo.");
    	}
		this.cep = cep;
		if(logradouro == null || logradouro.isBlank()) {
    		throw new IllegalArgumentException("Logradouro não pode ser nulo ou vazio.");
    	}
		this.logradouro = logradouro;
		if(numero == null) {
    		throw new IllegalArgumentException("Numero não pode ser nulo.");
    	}
		this.numero = numero;
		if(bairro == null || bairro.isBlank()) {
    		throw new IllegalArgumentException("Bairro não pode ser nulo ou vazio.");
    	}
		this.bairro = bairro;
		if(cidade == null || cidade.isBlank()) {
    		throw new IllegalArgumentException("Cidade não pode ser nulo ou vazio.");
    	}
		this.cidade = cidade;
		if(uf == null) {
    		throw new IllegalArgumentException("UF não pode ser nulo.");
    	}
		this.uf = uf;
		this.complemento = complemento;
		
	}

	public CEP getCep() {
		return cep;
	}

	public String getLogradouro() {
		return logradouro;
	}

	public Numero getNumero() {
		return numero;
	}

	public String getBairro() {
		return bairro;
	}

	public String getCidade() {
		return cidade;
	}

	public UF getUf() {
		return uf;
	}

	public String getComplemento() {
		return complemento;
	}
    
    

}
