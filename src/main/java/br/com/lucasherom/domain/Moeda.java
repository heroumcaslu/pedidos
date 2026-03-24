package br.com.lucasherom.domain;

import java.math.BigDecimal;

public class Moeda {
	
	private BigDecimal valor;
	
	public Moeda(BigDecimal valor) {
		if(valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Valores monetários não podem ser NULOS nem menor que ZERO");
		}
		this.valor = valor;
	}
	
	public BigDecimal getValor() {
		return valor;
	}

}
