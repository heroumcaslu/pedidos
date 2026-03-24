package br.com.lucasherom.domain;

public class CEP {

    private final String valor;

    public CEP(String valor) {
        if (valor == null || !valor.matches("^\\d{8}$")) {
            throw new IllegalArgumentException("CEP inválido");
        }
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}