package br.com.lucasherom.strategies.desconto.interfaces;

import br.com.lucasherom.domain.Moeda;
import br.com.lucasherom.domain.Pedido;

public interface DescontoFixo extends DescontoStrategy {

	Moeda aplicarDescontoFixo(Pedido pedido);
	
}
