package org.example;

public class Dinheiro implements FormaPagamento {

    public float calcular(float valor) {
        return valor;
    }

    public String getNome() {
        return "Dinheiro";
    }
}
