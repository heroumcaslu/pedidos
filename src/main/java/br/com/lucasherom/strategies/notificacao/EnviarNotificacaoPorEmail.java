package br.com.lucasherom.strategies.notificacao;

import br.com.lucasherom.strategies.notificacao.interfaces.Notificavel;

public class EnviarNotificacaoPorEmail implements Notificavel {

	@Override
	public void enviarNotificacao(String destino) {
		
		System.out.println("Enviando notificação para o email "+destino);
		
	}

}
