package org.example;

public class Item implements Produto {

    private String nome;
    private float preco;

    public Item(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getDescricao() {
        return nome;
    }

    public float getPreco() {
        return preco;
    }
}
