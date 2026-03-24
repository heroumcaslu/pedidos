package br.com.lucasherom.domain;

import java.math.BigDecimal;

public class Item {
	
    private String nome;
    private Moeda preco;
    private int quantidade;
    
    public Item(String nome, Moeda preco, int quantidade) {
    	if(nome == null || nome.isBlank()) {
    		throw new IllegalArgumentException("Nome do item não pode ser nulo ou vazio.");
    	}
        this.nome = nome;
        
    	if(preco == null || preco.getValor().compareTo(BigDecimal.ZERO) > 0) {
    		throw new IllegalArgumentException("Preço do item inválido, adicione um valor maior que zero.");
    	}
        this.preco = preco;
        
    	if(quantidade <= 0) {
    		throw new IllegalArgumentException("Quantidade de itens inválida, adicione um valor maior que zero.");
    	}
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
    	if(nome == null || nome.isBlank()) {
    		throw new IllegalArgumentException("Nome do item não pode ser nulo ou vazio.");
    	}
        this.nome = nome;
    }

    public Moeda getPreco() {
        return preco;
    }

    public void setPreco(Moeda preco) {
    	if(preco == null || preco.getValor().compareTo(BigDecimal.ZERO) > 0) {
    		throw new IllegalArgumentException("Preço do item inválido, adicione um valor maior que zero.");
    	}
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
    	if(quantidade <= 0) {
    		throw new IllegalArgumentException("Quantidade de itens inválida, adicione um valor maior que zero.");
    	}
        this.quantidade = quantidade;
    }
    
}
