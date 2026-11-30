package org.example;

public class Pix implements FormaPagamento {

    public float calcular(float valor) {
        return valor - valor * 10.0f / 100;
    }

    public String getNome() {
        return "Pix";
    }
}
