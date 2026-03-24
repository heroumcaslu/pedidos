package br.com.lucasherom.strategies.desconto;

import java.math.BigDecimal;

import br.com.lucasherom.domain.Moeda;
import br.com.lucasherom.domain.Pedido;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoPercentual;

public class DescontoCupomPercentual implements DescontoPercentual {
	
	private final BigDecimal VALOR_CEM_POR_CENTO = new BigDecimal("1.0");

	@Override
	public Moeda aplicarDesconto(Pedido pedido) {
		return this.aplicarPercentualDesconto(pedido);
	}

	@Override
	public Moeda aplicarPercentualDesconto(Pedido pedido) {
		
		BigDecimal valor = VALOR_CEM_POR_CENTO.subtract(pedido.getCupom().getValor());
		
		return new Moeda(pedido.getTotal().getValor().multiply(valor));
		
	}

}
