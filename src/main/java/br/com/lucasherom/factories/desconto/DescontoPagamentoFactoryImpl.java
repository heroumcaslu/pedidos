package br.com.lucasherom.factories.desconto;

import java.util.Map;

import br.com.lucasherom.domain.TipoPagamento;
import br.com.lucasherom.strategies.desconto.DescontoBoleto;
import br.com.lucasherom.strategies.desconto.DescontoPix;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoStrategy;

public class DescontoPagamentoFactoryImpl implements DescontoPagamentoFactory {
	
	private final Map<TipoPagamento, DescontoStrategy> descontos = Map.of(
				TipoPagamento.PIX, new DescontoPix(),
				TipoPagamento.BOLETO, new DescontoBoleto()
			);

	@Override
	public DescontoStrategy criarDesconto(TipoPagamento tipoPagamento) {
		// TODO Auto-generated method stub
		return descontos.get(tipoPagamento);
	}

}
