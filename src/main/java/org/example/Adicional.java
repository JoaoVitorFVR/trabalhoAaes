package org.example;

public abstract class Adicional implements Produto {

    protected Produto produto;

    public Adicional(Produto produto) {
        this.produto = produto;
    }

    public abstract String getNome();

    public abstract float getValor();

    public String getDescricao() {
        return produto.getDescricao() + " + " + getNome();
    }

    public float getPreco() {
        return produto.getPreco() + getValor();
    }
}
