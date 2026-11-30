package org.example;

public class Cartao implements FormaPagamento {

    public float calcular(float valor) {
        return valor + valor * 5.0f / 100;
    }

    public String getNome() {
        return "Cartão";
    }
}
