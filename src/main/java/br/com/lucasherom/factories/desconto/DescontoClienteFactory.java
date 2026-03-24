package br.com.lucasherom.factories.desconto;

import br.com.lucasherom.domain.TipoCliente;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoStrategy;

public interface DescontoClienteFactory {
	
	DescontoStrategy criarDesconto(TipoCliente tipoCliente);

}
