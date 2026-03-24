package br.com.lucasherom.factories.desconto;

import java.util.Map;

import br.com.lucasherom.domain.TipoCliente;
import br.com.lucasherom.strategies.desconto.DescontoClienteBronze;
import br.com.lucasherom.strategies.desconto.DescontoClienteDiamond;
import br.com.lucasherom.strategies.desconto.DescontoClienteOuro;
import br.com.lucasherom.strategies.desconto.DescontoClientePlatinum;
import br.com.lucasherom.strategies.desconto.DescontoClientePrata;
import br.com.lucasherom.strategies.desconto.DescontoFuncionario;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoPercentual;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoStrategy;

public class DescontoClienteFactoryImpl implements DescontoClienteFactory {
	
	private final Map<TipoCliente, DescontoPercentual> descontos = Map.of(
				TipoCliente.BRONZE, new DescontoClienteBronze(),
				TipoCliente.PRATA, new DescontoClientePrata(),
				TipoCliente.OURO, new DescontoClienteOuro(),
				TipoCliente.PLATINUM, new DescontoClientePlatinum(),
				TipoCliente.DIAMOND, new DescontoClienteDiamond(),
				TipoCliente.FUNCIONARIO, new DescontoFuncionario()
			);

	@Override
	public DescontoStrategy criarDesconto(TipoCliente tipoCliente) {
		return descontos.get(tipoCliente);
	}

}
