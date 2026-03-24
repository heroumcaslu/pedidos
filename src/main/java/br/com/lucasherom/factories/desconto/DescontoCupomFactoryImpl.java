package br.com.lucasherom.factories.desconto;

import java.util.Map;

import br.com.lucasherom.domain.TipoCupom;
import br.com.lucasherom.strategies.desconto.DescontoCupomFixo;
import br.com.lucasherom.strategies.desconto.DescontoCupomPercentual;
import br.com.lucasherom.strategies.desconto.interfaces.DescontoStrategy;

public class DescontoCupomFactoryImpl implements DescontoCupomFactory {
	
	private final Map<TipoCupom, DescontoStrategy> descontos = Map.of(
				TipoCupom.FIXO, new DescontoCupomFixo(),
				TipoCupom.PERCENTUAL, new DescontoCupomPercentual()
			);

	@Override
	public DescontoStrategy criarDesconto(TipoCupom tipoCupom) {
		// TODO Auto-generated method stub
		return descontos.get(tipoCupom);
	}

}
