package br.com.lucasherom.strategies.desconto.interfaces;

import br.com.lucasherom.domain.Moeda;
import br.com.lucasherom.domain.Pedido;

public interface DescontoStrategy {
	
	Moeda aplicarDesconto(Pedido pedido);

}
