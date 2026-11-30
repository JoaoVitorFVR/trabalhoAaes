package org.example;

public class Bacon extends Adicional {

    public Bacon(Produto produto) {
        super(produto);
    }

    public String getNome() {
        return "Bacon";
    }

    public float getValor() {
        return 5.0f;
    }
}
