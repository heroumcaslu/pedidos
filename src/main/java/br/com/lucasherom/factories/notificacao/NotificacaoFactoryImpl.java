package br.com.lucasherom.factories.notificacao;

import java.util.Map;

import br.com.lucasherom.domain.TipoDeContato;
import br.com.lucasherom.strategies.notificacao.EnviarNotificacaoPorEmail;
import br.com.lucasherom.strategies.notificacao.EnviarNotificacaoPorSMS;
import br.com.lucasherom.strategies.notificacao.interfaces.Notificavel;

public class NotificacaoFactoryImpl implements NotificacaoFactory {
	
	private final Map<TipoDeContato, Notificavel> notificacoes = Map.of(
				TipoDeContato.TELEFONE, new EnviarNotificacaoPorSMS(),
				TipoDeContato.EMAIL, new EnviarNotificacaoPorEmail()
			);

	@Override
	public Notificavel criarNotificacao(TipoDeContato tipoDeContato) {
		// TODO Auto-generated method stub
		return notificacoes.get(tipoDeContato);
	}

}
