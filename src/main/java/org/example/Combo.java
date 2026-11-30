package org.example;

import java.util.ArrayList;
import java.util.List;

public class Combo implements Produto {

    private String descricao;
    private List<Produto> produtos = new ArrayList<Produto>();

    public Combo(String descricao) {
        this.descricao = descricao;
    }

    public void addProduto(Produto produto) {
        this.produtos.add(produto);
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public String getDescricao() {
        return descricao;
    }

    public float getPreco() {
        float total = 0.0f;
        for (Produto produto : produtos) {
            total += produto.getPreco();
        }
        return total;
    }
}
