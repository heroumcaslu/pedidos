package br.com.lucasherom.strategies.desconto;

import java.math.BigDecimal;

import br.com.lucasherom.domain.Moeda;
import br.com.lucasherom.domain.Pedido;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoPercentual;

public class DescontoClientePlatinum implements DescontoPercentual {
	
	private final BigDecimal VALOR_DESCONTO_PERCENTUAL = new BigDecimal("1.0").subtract(new BigDecimal("0.1"));

	@Override
	public Moeda aplicarDesconto(Pedido pedido) {
		// TODO Auto-generated method stub
		return this.aplicarPercentualDesconto(pedido);
		
	}

	@Override
	public Moeda aplicarPercentualDesconto(Pedido pedido) {
		// TODO Auto-generated method stub
		return null;
	}

}
