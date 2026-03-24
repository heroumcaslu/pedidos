package br.com.lucasherom.domain;
import java.util.Objects;

public final class Numero {

    private final String valor;

    public Numero(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Número é obrigatório");
        }

        String normalizado = valor.trim().toUpperCase();

        if (!isValido(normalizado)) {
            throw new IllegalArgumentException("Número inválido");
        }

        this.valor = normalizado;
    }

    private boolean isValido(String valor) {
        return valor.matches("^\\d+[A-Z]?$") || valor.equals("S/N");
    }

    public String getValor() {
        return valor;
    }

    public boolean isSemNumero() {
        return valor.equals("S/N");
    }

    @Override
    public String toString() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Numero)) return false;
        Numero numero = (Numero) o;
        return valor.equals(numero.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
}