package org.example;

public class QueijoExtra extends Adicional {

    public QueijoExtra(Produto produto) {
        super(produto);
    }

    public String getNome() {
        return "Queijo Extra";
    }

    public float getValor() {
        return 3.0f;
    }
}
