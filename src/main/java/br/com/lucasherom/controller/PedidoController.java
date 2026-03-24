package br.com.lucasherom.controller;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.lucasherom.domain.Email;
import br.com.lucasherom.domain.Pedido;
import br.com.lucasherom.domain.Telefone;
import br.com.lucasherom.factories.desconto.DescontoClienteFactory;
import br.com.lucasherom.factories.desconto.DescontoCupomFactory;
import br.com.lucasherom.factories.desconto.DescontoPagamentoFactory;
import br.com.lucasherom.factories.notificacao.NotificacaoFactory;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

	private final DescontoClienteFactory descontoCliente;
	private final DescontoCupomFactory descontoCupom;
	private final DescontoPagamentoFactory descontoPagamento;
	private final NotificacaoFactory notificavel;
	
	public PedidoController(DescontoClienteFactory descontoCliente, 
			DescontoCupomFactory descontoCupom, 
			DescontoPagamentoFactory descontoPagamento,
			NotificacaoFactory notificavel) {
		this.descontoCliente = descontoCliente;
		this.descontoCupom = descontoCupom;
		this.descontoPagamento = descontoPagamento;
		this.notificavel = notificavel;
	}
	
    @PostMapping
    public ResponseEntity<String> processarPedido(@RequestBody Pedido pedido) {

        pedido.aplicarDesconto(descontoCliente.criarDesconto(pedido.getTipoCliente()));
        pedido.aplicarDesconto(descontoCupom.criarDesconto(pedido.getCupom().getTipo()));
        pedido.aplicarDesconto(descontoPagamento.criarDesconto(pedido.getTipoPagamento()));

        Email email = pedido.getCliente().getContato().getEmail();
        notificavel.criarNotificacao(email.getTipoContato()).enviarNotificacao(email.getEndereco());
        
        Telefone telefone = pedido.getCliente().getContato().getTelefone();
        notificavel.criarNotificacao(telefone.getTipoContato()).enviarNotificacao(telefone.getNumero());
    
        return ResponseEntity.ok("Pedido processado com sucesso! Código: " + pedido.getId() + ", Total a pagar: " + pedido.getTotal());
    }
}
