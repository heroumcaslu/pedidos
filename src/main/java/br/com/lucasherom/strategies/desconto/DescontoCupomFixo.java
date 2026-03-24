package br.com.lucasherom.strategies.desconto;

import java.math.BigDecimal;

import br.com.lucasherom.domain.Moeda;
import br.com.lucasherom.domain.Pedido;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoFixo;

public class DescontoCupomFixo implements DescontoFixo {

	@Override
	public Moeda aplicarDesconto(Pedido pedido) {
		return this.aplicarDescontoFixo(pedido);
		
	}

	@Override
	public Moeda aplicarDescontoFixo(Pedido pedido) {
		BigDecimal valor = pedido.getCupom().getValor();
		return new Moeda(pedido.getTotal().getValor().subtract(valor));
	}

}
