package br.com.lucasherom.domain;

import java.math.BigDecimal;

public class Cupom {

	private String codigo;
	private TipoCupom tipo;
	private BigDecimal valor;
	
	public String getCodigo() {
		return codigo;
	}
	public TipoCupom getTipo() {
		return tipo;
	}
	public BigDecimal getValor() {
		return valor;
	}
	
	
	
}
