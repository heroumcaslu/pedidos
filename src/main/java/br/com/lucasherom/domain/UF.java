package br.com.lucasherom.domain;

public class UF {

    private final String valor;

    public UF(String valor) {
        if (valor == null || !valor.matches("^[A-Z]{2}$")) {
            throw new IllegalArgumentException("UF inválida");
        }
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}