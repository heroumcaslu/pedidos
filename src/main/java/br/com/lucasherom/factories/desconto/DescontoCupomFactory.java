package br.com.lucasherom.factories.desconto;

import br.com.lucasherom.domain.TipoCupom;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoStrategy;

public interface DescontoCupomFactory {
	
	DescontoStrategy criarDesconto(TipoCupom tipoCupom);

}
