package br.com.lucasherom.factories.notificacao;

import br.com.lucasherom.domain.TipoDeContato;
import br.com.lucasherom.strategies.notificacao.interfaces.Notificavel;

public interface NotificacaoFactory {

	Notificavel criarNotificacao(TipoDeContato tipoDeContato);
	
}
