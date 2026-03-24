package br.com.lucasherom.factories.desconto;

import br.com.lucasherom.domain.TipoPagamento;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoStrategy;

public interface DescontoPagamentoFactory {
	
	DescontoStrategy criarDesconto(TipoPagamento tipoPagamento);

}
