package br.com.lucasherom.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import br.com.lucasherom.strategies.desconto.interfaces.DescontoStrategy;

public class Pedido {
	private final UUID id;
	private Cliente cliente;
	private TipoCliente tipoCliente;
	private List<Item> itens;
	private Moeda subtotal;
	private Moeda total;
	private Status status;
	private LocalDateTime dataDeEmissao;
	private TipoPagamento tipoPagamento;
	private Cupom cupom;

	public Pedido(UUID id, Cliente cliente, TipoCliente tipoCliente, List<Item> itens, Status status,
			LocalDateTime dataDeEmissao) {

		validarId(id);
		validarCliente(cliente);
		validarTipoCliente(tipoCliente);
		validarItens(itens);
		validarStatus(status);
		validarData(dataDeEmissao);

		this.id = id;
		this.cliente = cliente;
		this.tipoCliente = tipoCliente;
		this.itens = List.copyOf(itens); // imutabilidade
		this.status = status;
		this.dataDeEmissao = dataDeEmissao;
		
		calcularSubtotal();
		this.total = subtotal;
	}

	private void validarId(UUID id) {
		if (id == null) {
			throw new IllegalArgumentException("Id é obrigatório");
		}
	}

	private void validarCliente(Cliente cliente) {
		if (cliente == null) {
			throw new IllegalArgumentException("Cliente é obrigatório");
		}
	}

	private void validarTipoCliente(TipoCliente tipoCliente) {
		if (tipoCliente == null) {
			throw new IllegalArgumentException("TipoCliente é obrigatório");
		}
	}

	private void validarItens(List<Item> itens) {
		if (itens == null || itens.isEmpty()) {
			throw new IllegalArgumentException("Pedido deve ter pelo menos um item");
		}

		if (itens.stream().anyMatch(item -> item == null)) {
			throw new IllegalArgumentException("Itens inválidos");
		}
	}

	private void validarStatus(Status status) {
		if (status == null) {
			throw new IllegalArgumentException("Status é obrigatório");
		}
	}

	private void validarData(LocalDateTime data) {
		if (data == null) {
			throw new IllegalArgumentException("Data de emissão é obrigatória");
		}

		if (data.isAfter(LocalDateTime.now())) {
			throw new IllegalArgumentException("Data de emissão não pode ser futura");
		}
	}

	public UUID getId() {
		return id;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public TipoCliente getTipoCliente() {
		return tipoCliente;
	}

	public List<Item> getItens() {
		return itens;
	}

	public Moeda getSubtotal() {
		return subtotal;
	}

	public Moeda getTotal() {
		return total;
	}

	public Status getStatus() {
		return status;
	}

	public LocalDateTime getDataDeEmissao() {
		return dataDeEmissao;
	}
	
	public Cupom getCupom() {
		return cupom;
	}
	
	public TipoPagamento getTipoPagamento() {
		return tipoPagamento;
	}

	public void calcularSubtotal() {
	    BigDecimal subtotalCalculado = itens.stream()
	            .map(item -> item.getPreco()
	                    .getValor()
	                    .multiply(BigDecimal.valueOf(item.getQuantidade())))
	            .reduce(BigDecimal.ZERO, BigDecimal::add);

	    this.subtotal = new Moeda(subtotalCalculado);
	}

	public void aplicarDesconto(DescontoStrategy strategy) {
		this.total = strategy.aplicarDesconto(this);
	}

}
